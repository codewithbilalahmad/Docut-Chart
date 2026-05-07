package com.muhammad.donutchart

import android.graphics.Paint
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.Dp
import androidx.core.content.res.ResourcesCompat
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun DonutChart(
    modifier: Modifier = Modifier,
    chartData: List<ChartData>,
    isRotationEnabled: Boolean = DonutChartDefaults.IsRotationEnabled,
    isInfiniteRotationEnabled: Boolean = DonutChartDefaults.IsInfiniteRotationEnabled,
    style: DonutChartStyle = DonutChartDefaults.style,
    infiniteRotationDuration: Int = DonutChartDefaults.InfiniteRotationDuration,
    startAngle: Float = DonutChartDefaults.StartAngle,
    strokeWidth: Dp = DonutChartDefaults.StrokeWidth,
    labelBoxShape: Dp = DonutChartDefaults.labelBoxShape,
    strokeCap: StrokeCap = DonutChartDefaults.Cap,
    labelPaddingX: Dp = DonutChartDefaults.LabelPaddingX,
    labelPaddingY: Dp = DonutChartDefaults.LabelPaddingY,
    labelFontSize: Dp = DonutChartDefaults.LabelFontSize,
    colors: DonutChartColors = DonutChartDefaults.colors(),
    labelFontId: Int? = null,
    content: @Composable () -> Unit = {},
) {
    val context = LocalContext.current
    val infiniteTransition = rememberInfiniteTransition()
    val typeface = if (labelFontId != null) ResourcesCompat.getFont(context, labelFontId) else null
    val total = chartData.sumOf { it.percentage.toDouble() }.toFloat()
    var progress by remember { mutableFloatStateOf(0f) }
    var rotationAngle by remember {
        mutableFloatStateOf(0f)
    }
    val animatedProgress by animateFloatAsState(
        targetValue = progress, animationSpec = MaterialTheme.motionScheme.slowEffectsSpec(), label = "progress"
    )
    LaunchedEffect(Unit) {
        progress = 1f
    }
    val infiniteRotationAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f, animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = infiniteRotationDuration, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ), label = "infiniteRotationAngle"
    )
    val animatedRotation by animateFloatAsState(
        targetValue = rotationAngle,
        label = "animatedRotation"
    )
    val rotation = when {
        isInfiniteRotationEnabled -> infiniteRotationAngle
        else -> animatedRotation
    }
    Box(modifier = modifier.pointerInput(isRotationEnabled, isInfiniteRotationEnabled) {
        if (!isRotationEnabled || isInfiniteRotationEnabled) return@pointerInput
        detectHorizontalDragGestures { change, dragAmount ->
            change.consume()
            rotationAngle += dragAmount * 0.5f
        }
    }, contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokeWidthPx = strokeWidth.toPx()
            val labelFontSizePx = labelFontSize.toPx()
            val labelPaddingXPx = labelPaddingX.toPx()
            val labelPaddingYPx = labelPaddingY.toPx()
            val labelBoxShapePx = labelBoxShape.toPx()
            val radius = size.minDimension / 2.2f
            val arcRect = Rect(
                offset = Offset(
                    x = (size.width - radius * 2) / 2,
                    y = (size.height - radius * 2) / 2
                ), size = Size(width = radius * 2, height = radius * 2)
            )
            var currentStartAngle = startAngle + rotation
            chartData.forEach { data ->
                val sweepAngle = (data.percentage / total) * (360f * if(isInfiniteRotationEnabled) 1f else animatedProgress)
                drawArc(
                    color = data.color,
                    startAngle = currentStartAngle,
                    sweepAngle = sweepAngle,
                    useCenter = style == DonutChartStyle.FILL,
                    style = when (style) {
                        DonutChartStyle.STROKE -> {
                            Stroke(width = strokeWidthPx, cap = strokeCap)
                        }

                        DonutChartStyle.FILL -> Fill
                    },
                    topLeft = arcRect.topLeft,
                    size = arcRect.size
                )
                val angleInRad = Math.toRadians((currentStartAngle + sweepAngle / 2).toDouble())
                val labelRadius = radius + 50f
                val x = center.x + (labelRadius * cos(angleInRad)).toFloat()
                val y = center.y + (labelRadius * sin(angleInRad)).toFloat()
                val text = "${data.percentage}%"
                val textPaint = Paint().apply {
                    textSize = labelFontSizePx
                    this.typeface = typeface
                    textAlign = Paint.Align.CENTER
                    isFakeBoldText = true
                    color = colors.labelContentColor.toArgb()
                    isAntiAlias = true
                }
                val textWidth = textPaint.measureText(text)
                val textHeight = textPaint.descent() - textPaint.ascent()
                val rectLeft = x - textWidth / 2 - labelPaddingXPx
                val rectTop = y - textHeight / 2 - labelPaddingYPx
                val rectRight = x + textWidth / 2 + labelPaddingXPx
                val rectBottom = y + textHeight / 2 + labelPaddingYPx
                drawRoundRect(
                    color = colors.labelContainerColor,
                    topLeft = Offset(x = rectLeft, y = rectTop),
                    size = Size(width = rectRight - rectLeft, height = rectBottom - rectTop),
                    cornerRadius = CornerRadius(labelBoxShapePx, labelBoxShapePx)
                )
                drawContext.canvas.nativeCanvas.drawText(
                    text, x, y - (textPaint.ascent() + textPaint.descent()) / 2, textPaint
                )
                currentStartAngle += sweepAngle
            }
        }
        content()
    }
}
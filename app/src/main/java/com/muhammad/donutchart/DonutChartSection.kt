package com.muhammad.donutchart

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun DonutChartSection(
    modifier: Modifier = Modifier,
    chartData: List<ChartData>,
    style: DonutChartStyle = DonutChartDefaults.style,
    startAngle: Float = DonutChartDefaults.StartAngle,
    strokeWidth: Dp = DonutChartDefaults.StrokeWidth,
    labelBoxShape: Dp = DonutChartDefaults.labelBoxShape,
    strokeCap: StrokeCap = DonutChartDefaults.Cap,
    labelPaddingX: Dp = DonutChartDefaults.LabelPaddingX,
    isRotationEnabled : Boolean = DonutChartDefaults.IsRotationEnabled,
    isInfiniteRotationEnabled : Boolean = DonutChartDefaults.IsInfiniteRotationEnabled,
    labelPaddingY: Dp = DonutChartDefaults.LabelPaddingY,
    labelFontSize: Dp = DonutChartDefaults.LabelFontSize,
    colors: DonutChartColors = DonutChartDefaults.colors(),
    labelFontId: Int = R.font.lato,
    content: @Composable () -> Unit = {},
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(50.dp)
    ) {
        DonutChart(
            modifier = Modifier.size(250.dp),
            chartData = chartData,
            strokeWidth = strokeWidth,
            strokeCap = strokeCap,
            startAngle = startAngle,
            labelFontId = labelFontId,
            isRotationEnabled = isRotationEnabled,
            isInfiniteRotationEnabled = isInfiniteRotationEnabled,
            labelBoxShape = labelBoxShape,
            labelFontSize = labelFontSize,
            labelPaddingX = labelPaddingX,
            labelPaddingY = labelPaddingY, content = content, colors = colors, style = style
        )
        DonutChartData(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            data = chartData
        )
    }
}

@Composable
private fun DonutChartData(modifier: Modifier = Modifier, data: List<ChartData>) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceBetween,
        maxItemsInEachRow = 3, verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        data.forEach { d ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .clip(CircleShape)
                        .background(d.color)
                )
                Text(text = d.label, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
package com.muhammad.donutchart

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Stable
object DonutChartDefaults {
    val StrokeWidth: Dp = 24.dp
    val StartAngle: Float = -90f
    val LabelPaddingX : Dp = 10.dp
    val LabelPaddingY : Dp = 8.dp
    val labelBoxShape : Dp = 100.dp
    val InfiniteRotationDuration : Int = 8000
    val IsRotationEnabled : Boolean = false
    val IsInfiniteRotationEnabled : Boolean = false
    val style : DonutChartStyle = DonutChartStyle.STROKE
    val LabelFontSize: Dp
        @Composable get() = MaterialTheme.typography.bodyLarge.fontSize.value.dp
    val Cap : StrokeCap
        @Composable get() = StrokeCap.Butt

    @Stable
    @Composable
    fun colors(
        labelContainerColor: Color = MaterialTheme.colorScheme.surfaceVariant,
        labelContentColor: Color = MaterialTheme.colorScheme.onSurface,
    ): DonutChartColors {
        return DonutChartColors(
            labelContainerColor = labelContainerColor,
            labelContentColor = labelContentColor
        )
    }
}
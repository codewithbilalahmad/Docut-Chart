package com.muhammad.donutchart

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
data class ChartData(
    val percentage: Int,
    val label: String,
    val color: Color
)
package com.muhammad.donutchart

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

@Composable
fun DonutChartScreen() {
    val layoutDirection = LocalLayoutDirection.current
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
    Scaffold(modifier = Modifier.fillMaxSize(), topBar = {
        CenterAlignedTopAppBar(
            title = {
                Text(text = stringResource(R.string.app_name))
            }, scrollBehavior = scrollBehavior,
            colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
        )
    }) { paddingValues ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().nestedScroll(scrollBehavior.nestedScrollConnection),
            contentPadding = PaddingValues(
                start = paddingValues.calculateStartPadding(layoutDirection) + 16.dp,
                end = paddingValues.calculateEndPadding(layoutDirection) + 16.dp,
                top = paddingValues.calculateTopPadding() + 36.dp,
                bottom = paddingValues.calculateBottomPadding() + 32.dp
            ), verticalArrangement = Arrangement.spacedBy(50.dp)
        ) {
            item("DonutSection1") {
                DonutChartSection(
                    chartData = listOf(
                        ChartData(
                            percentage = 40,
                            label = "Protein",
                            color = Color(0xFFFFC107)
                        ),
                        ChartData(
                            percentage = 25,
                            label = "Fat",
                            color = Color(0xFFF44336)
                        ),
                        ChartData(
                            percentage = 35,
                            label = "Carbs",
                            color = Color(0xFF00BCD4)
                        ),
                    ), isInfiniteRotationEnabled = true,
                    colors = DonutChartDefaults.colors(
                        labelContainerColor = MaterialTheme.colorScheme.onBackground,
                        labelContentColor = MaterialTheme.colorScheme.background
                    )
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "2,140",
                            style = MaterialTheme.typography.headlineMedium
                        )
                        Text(
                            text = "Calories",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
            item("DonutSection2") {
                DonutChartSection(
                    chartData = listOf(
                        ChartData(
                            percentage = 18,
                            label = "UI Design",
                            color = Color(0xFFE91E63)
                        ),
                        ChartData(
                            percentage = 22,
                            label = "Frontend",
                            color = Color(0xFF3F51B5)
                        ),
                        ChartData(
                            percentage = 15,
                            label = "Backend",
                            color = Color(0xFF009688)
                        ),
                        ChartData(
                            percentage = 12,
                            label = "Database",
                            color = Color(0xFFFF9800)
                        ),
                        ChartData(
                            percentage = 10,
                            label = "Testing",
                            color = Color(0xFF795548)
                        ),
                        ChartData(
                            percentage = 8,
                            label = "DevOps",
                            color = Color(0xFF9C27B0)
                        ),
                        ChartData(
                            percentage = 15,
                            label = "Deployment",
                            color = Color(0xFF4CAF50)
                        ),
                    ),
                    isRotationEnabled = true,
                    style = DonutChartStyle.FILL,
                    startAngle = -90f,
                    labelFontSize = 14.dp,
                    labelPaddingX = 12.dp,
                    labelPaddingY = 6.dp,
                    labelBoxShape = 20.dp
                )
            }
            item("DonutSection3") {
                DonutChartSection(
                    chartData = listOf(
                        ChartData(
                            percentage = 70,
                            label = "Completed",
                            color = Color(0xFF3F51B5)
                        ),
                        ChartData(
                            percentage = 30,
                            label = "Remaining",
                            color = Color(0xFFE0E0E0)
                        )
                    ),
                    strokeWidth = 40.dp,
                    strokeCap = StrokeCap.Round,
                    labelFontSize = 14.dp
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "70%",
                            style = MaterialTheme.typography.headlineLarge
                        )
                        Text(
                            text = "Progress"
                        )
                    }
                }
            }
            item("DonutSection4") {
                DonutChartSection(
                    chartData = listOf(
                        ChartData(
                            percentage = 20,
                            label = "Design",
                            color = Color(0xFFE91E63)
                        ),
                        ChartData(
                            percentage = 35,
                            label = "Coding",
                            color = Color(0xFF673AB7)
                        ),
                        ChartData(
                            percentage = 45,
                            label = "Testing",
                            color = Color(0xFF009688)
                        ),
                    ),
                    strokeWidth = 12.dp,
                    strokeCap = StrokeCap.Butt,
                    startAngle = 90f
                )
            }
            item("DonutSection5") {
                DonutChartSection(
                    chartData = listOf(
                        ChartData(
                            percentage = 10,
                            label = "Breakfast",
                            color = Color(0xFFFF5722)
                        ),
                        ChartData(
                            percentage = 40,
                            label = "Lunch",
                            color = Color(0xFF8BC34A)
                        ),
                        ChartData(
                            percentage = 50,
                            label = "Dinner",
                            color = Color(0xFF03A9F4)
                        ),
                    ),
                    labelBoxShape = 50.dp,
                    labelPaddingX = 16.dp,
                    labelPaddingY = 8.dp,
                    strokeWidth = 28.dp
                )
            }
            item("DonutSection6") {
                DonutChartSection(
                    chartData = listOf(
                        ChartData(
                            percentage = 15,
                            label = "Music",
                            color = Color(0xFF9C27B0)
                        ),
                        ChartData(
                            percentage = 25,
                            label = "Travel",
                            color = Color(0xFFFFEB3B)
                        ),
                        ChartData(
                            percentage = 60,
                            label = "Work",
                            color = Color(0xFF795548)
                        ),
                    ),
                    labelFontSize = 18.dp,
                    strokeWidth = 32.dp,
                    startAngle = -90f
                )
            }
            item("DonutSection7") {
                DonutChartSection(
                    chartData = listOf(
                        ChartData(
                            percentage = 10,
                            label = "A",
                            color = Color(0xFFF44336)
                        ),
                        ChartData(
                            percentage = 15,
                            label = "B",
                            color = Color(0xFFFF9800)
                        ),
                        ChartData(
                            percentage = 20,
                            label = "C",
                            color = Color(0xFFFFEB3B)
                        ),
                        ChartData(
                            percentage = 25,
                            label = "D",
                            color = Color(0xFF4CAF50)
                        ),
                        ChartData(
                            percentage = 30,
                            label = "E",
                            color = Color(0xFF2196F3)
                        ),
                    ),
                    strokeWidth = 26.dp,
                    strokeCap = StrokeCap.Round
                )
            }
            item("DonutSection8") {
                DonutChartSection(
                    chartData = listOf(
                        ChartData(
                            percentage = 80,
                            label = "Steps",
                            color = Color(0xFF00C853)
                        ),
                        ChartData(
                            percentage = 20,
                            label = "Remaining",
                            color = Color(0x3300C853)
                        )
                    ),
                    strokeWidth = 45.dp,
                    strokeCap = StrokeCap.Round,
                    labelFontSize = 16.dp
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "8,000",
                            style = MaterialTheme.typography.headlineMedium
                        )
                        Text(
                            text = "Steps"
                        )
                    }
                }
            }
            item("DonutSection9") {
                DonutChartSection(
                    chartData = listOf(
                        ChartData(
                            percentage = 55,
                            label = "Savings",
                            color = Color(0xFF4CAF50)
                        ),
                        ChartData(
                            percentage = 25,
                            label = "Bills",
                            color = Color(0xFFF44336)
                        ),
                        ChartData(
                            percentage = 20,
                            label = "Shopping",
                            color = Color(0xFF03A9F4)
                        ),
                    ),
                    strokeWidth = 35.dp,
                    labelBoxShape = 12.dp,
                    strokeCap = StrokeCap.Round
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "$12K",
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Text(
                            text = "Budget"
                        )
                    }
                }
            }
            item("DonutSection10") {
                DonutChartSection(
                    chartData = listOf(
                        ChartData(
                            percentage = 12,
                            label = "Breakfast",
                            color = Color(0xFFFF7043)
                        ),
                        ChartData(
                            percentage = 18,
                            label = "Lunch",
                            color = Color(0xFF66BB6A)
                        ),
                        ChartData(
                            percentage = 25,
                            label = "Dinner",
                            color = Color(0xFF42A5F5)
                        ),
                        ChartData(
                            percentage = 10,
                            label = "Snacks",
                            color = Color(0xFFAB47BC)
                        ),
                        ChartData(
                            percentage = 15,
                            label = "Protein",
                            color = Color(0xFFFFCA28)
                        ),
                        ChartData(
                            percentage = 8,
                            label = "Fiber",
                            color = Color(0xFF26A69A)
                        ),
                        ChartData(
                            percentage = 12,
                            label = "Water",
                            color = Color(0xFF29B6F6)
                        ),
                    ),
                    strokeWidth = 38.dp,
                    strokeCap = StrokeCap.Round,
                    startAngle = -90f,
                    labelFontSize = 13.dp,
                    labelPaddingX = 10.dp,
                    labelPaddingY = 5.dp,
                    labelBoxShape = 50.dp,
                    style = DonutChartStyle.STROKE
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "2,480",
                            style = MaterialTheme.typography.headlineMedium
                        )

                        Text(
                            text = "Daily Calories",
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Text(
                            text = "Nutrition Report",
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                }
            }
        }
    }
}
package com.sellerxai.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.github.aachartmodel.aainfographics.aachartcreator.AAChartModel
import com.github.aachartmodel.aainfographics.aachartcreator.AAChartType
import com.github.aachartmodel.aainfographics.aachartcreator.AAChartView
import com.github.aachartmodel.aainfographics.aachartcreator.AASeriesElement

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChartScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("图表视图") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "返回")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("柱状图示例 (Bar Chart)", style = MaterialTheme.typography.titleLarge)
            BarChartView()

            Text("饼图示例 (Pie Chart)", style = MaterialTheme.typography.titleLarge)
            PieChartView()
        }
    }
}

@Composable
fun BarChartView() {
    // 示例配置：替换为您的 Highcharts bar options
    val chartModel = AAChartModel()
        .chartType(AAChartType.Bar)
        .title("销售数据")
        .subtitle("2023年")
        .backgroundColor("#FFFFFF")
        .series(arrayOf(
            AASeriesElement()
                .name("产品A")
                .data(arrayOf(7.0, 6.9, 9.5, 14.5, 18.2))
                .color("#2196F3"),
            AASeriesElement()
                .name("产品B")
                .data(arrayOf(0.2, 0.8, 5.7, 11.3, 17.0))
                .color("#4CAF50")
        ))

    AAChartView(modifier = Modifier
        .fillMaxWidth()
        .height(300.dp)) {
        it.aa_drawChartWithChartModel(chartModel)
    }
}

@Composable
fun PieChartView() {
    // 示例配置：替换为您的 Highcharts pie options
    val chartModel = AAChartModel()
        .chartType(AAChartType.Pie)
        .title("市场份额")
        .dataLabelsEnabled(true)
        .series(arrayOf(
            AASeriesElement()
                .name("份额")
                .data(arrayOf(
                    arrayOf("苹果", 45.0),
                    arrayOf("三星", 26.8),
                    arrayOf("华为", 12.8),
                    arrayOf("其他", 15.4)
                ))
        ))

    AAChartView(modifier = Modifier
        .fillMaxWidth()
        .height(300.dp)) {
        it.aa_drawChartWithChartModel(chartModel)
    }
}
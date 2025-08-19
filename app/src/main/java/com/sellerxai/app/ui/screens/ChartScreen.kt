package com.sellerxai.app.ui.screens

import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Shader
import android.graphics.drawable.PaintDrawable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavController
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.components.Description
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import kotlin.math.cos
import kotlin.math.sin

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

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun BarChartView() {
    val context = LocalContext.current
    // Integrate MPAndroidChart for bar chart
    val barChart = BarChart(context).apply {
        description = Description().apply { text = "Sales Data 2023" }
        setDrawBarShadow(false)
        setDrawValueAboveBar(true)
        setPinchZoom(false)
        setMaxVisibleValueCount(60)
        setDrawGridBackground(false)

        val entries = listOf(
            BarEntry(0f, floatArrayOf(7f, 6.9f, 9.5f, 14.5f, 18.2f)),  // Product A
            BarEntry(1f, floatArrayOf(0.2f, 0.8f, 5.7f, 11.3f, 17.0f))   // Product B
        )
        // ... existing code ...
        val dataSet = BarDataSet(entries, "Sales")
        dataSet.colors = listOf(
            Color.parseColor("#5468ff"),
            Color.parseColor("#ff5c5c"),
            Color.parseColor("#002a69"),
            Color.parseColor("#5468ff"),
            Color.parseColor("#ff5c5c")  // Cycle for 5 stacks
        )  // Restricted to specified colors
        data = BarData(dataSet)
// ... existing code ...
    }

    // ... existing code ...
    AndroidView(
        factory = {
            val backgroundColorInt = Color.WHITE
            val strokeColorInt = Color.parseColor("#5468ff")
            val period = 4f
            val angleRad = Math.toRadians(30.0).toFloat()
            val x1 = period * cos(angleRad)
            val y1 = period * sin(angleRad)
            val gradientColors = intArrayOf(backgroundColorInt, backgroundColorInt, strokeColorInt, strokeColorInt, backgroundColorInt, backgroundColorInt)
            val gradientPositions = floatArrayOf(0f, 0.499f, 0.5f, 0.749f, 0.75f, 1f)
            val gradient = LinearGradient(0f, 0f, x1, y1, gradientColors, gradientPositions, Shader.TileMode.REPEAT)

            barChart.background = PaintDrawable().apply { paint.shader = gradient }
            barChart
        },
        update = { view -> view.data = barChart.data },
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
//            .border(1.dp, androidx.compose.ui.graphics.Color(Color.parseColor("#5468ff")))  // Border to match CSS
    )
// ... existing code ...
}

@Composable
fun PieChartView() {
    val context = LocalContext.current
    // Integrate MPAndroidChart for pie chart
    val pieChart = PieChart(context).apply {
        description = Description().apply { text = "Market Share" }
        setUsePercentValues(true)
        setExtraOffsets(5f, 10f, 5f, 5f)
        setDrawHoleEnabled(true)
        holeRadius = 30f
        transparentCircleRadius = 20f

        val entries = listOf(
            PieEntry(45f, "Apple"),
            PieEntry(26.8f, "Samsung"),
            PieEntry(12.8f, "Huawei"),
            PieEntry(15.4f, "Others")
        )
        val dataSet = PieDataSet(entries, "Share")
        dataSet.colors = listOf(
            Color.parseColor("#5468ff"),
            Color.parseColor("#ff5c5c"),
            Color.parseColor("#002a69"),
            Color.parseColor("#5468ff")  // Cycle for the 4th slice
        )  // Restricted to specified colors
        data = PieData(dataSet)
        invalidate()
    }

    // ... existing code ...
    AndroidView(
        factory = {
            val backgroundColorInt = Color.WHITE
            val strokeColorInt = Color.parseColor("#5468ff")
            val period = 4f
            val angleRad = Math.toRadians(30.0).toFloat()
            val x1 = period * cos(angleRad)
            val y1 = period * sin(angleRad)
            val gradientColors = intArrayOf(backgroundColorInt, backgroundColorInt, strokeColorInt, strokeColorInt, backgroundColorInt, backgroundColorInt)
            val gradientPositions = floatArrayOf(0f, 0.499f, 0.5f, 0.749f, 0.75f, 1f)
            val gradient = LinearGradient(0f, 0f, x1, y1, gradientColors, gradientPositions, Shader.TileMode.REPEAT)

            pieChart.background = PaintDrawable().apply { paint.shader = gradient }
            pieChart
        },
        update = { view -> view.data = pieChart.data },
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
//            .border(1.dp, androidx.compose.ui.graphics.Color(Color.parseColor("#5468ff")))  // Border to match CSS
    )
// ... existing code ...
}
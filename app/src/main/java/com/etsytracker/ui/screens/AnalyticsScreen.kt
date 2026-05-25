package com.etsytracker.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.etsytracker.model.*
import com.etsytracker.ui.components.*
import com.etsytracker.ui.theme.*

@Composable
fun AnalyticsScreen(
    selectedShop: Shop,
    selectedFilter: TimeFilter,
    onFilterSelected: (TimeFilter) -> Unit
) {
    val stats = MockData.statsForShop(selectedShop.id)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        TimeFilterBar(
            selectedFilter = selectedFilter,
            accentColor = selectedShop.themeColor,
            onFilterSelected = onFilterSelected
        )

        Spacer(modifier = Modifier.height(20.dp))

        MiniChart(
            title = "Revenue",
            data = MockData.revenueChartData,
            lineColor = selectedShop.themeColor,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        MiniChart(
            title = "Profit",
            data = MockData.profitChartData,
            lineColor = Green,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        MiniChart(
            title = "Orders",
            data = listOf("Mon" to 2.0, "Tue" to 1.0, "Wed" to 3.0, "Thu" to 1.0, "Fri" to 4.0, "Sat" to 2.0, "Sun" to 3.0),
            lineColor = Color(0xFF74B9FF),
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Breakdown",
            color = TextSecondary,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        BreakdownItem("Revenue", stats.totalRevenue, selectedShop.themeColor)
        BreakdownItem("Printing", stats.totalCosts * 0.75, Red)
        BreakdownItem("Etsy Fees", stats.totalCosts * 0.25, Color(0xFFFFAA33))
        BreakdownItem("Gelato+ Saved", stats.totalGelatoSavings, Green)
        BreakdownItem("Net Profit", stats.netProfit, Color(0xFF00D68F))

        Spacer(modifier = Modifier.height(24.dp))

        GelatoSavingsCard(
            totalSavings = stats.totalGelatoSavings,
            accentColor = selectedShop.themeColor,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(100.dp))
    }
}

@Composable
private fun BreakdownItem(label: String, amount: Double, color: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(color)
            )
            Text(
                text = label,
                color = TextSecondary,
                fontSize = 14.sp
            )
        }
        Text(
            text = "$${String.format("%.2f", amount)}",
            color = TextPrimary,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

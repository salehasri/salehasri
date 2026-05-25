package com.etsytracker.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.etsytracker.model.*
import com.etsytracker.ui.components.*
import com.etsytracker.ui.theme.*

@Composable
fun DashboardScreen(
    selectedShop: Shop,
    selectedFilter: TimeFilter,
    onFilterSelected: (TimeFilter) -> Unit
) {
    val stats = MockData.statsForShop(selectedShop.id)
    val budget = MockData.budgetForShop(selectedShop.id)
    val orders = MockData.ordersForShop(selectedShop.id)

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

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatCard(
                label = "Orders",
                value = "${stats.totalOrders}",
                icon = Icons.Default.ShoppingBag,
                accentColor = selectedShop.themeColor,
                modifier = Modifier.weight(1f)
            )
            StatCard(
                label = "Revenue",
                value = "$${String.format("%.0f", stats.totalRevenue)}",
                icon = Icons.Default.AttachMoney,
                accentColor = Green,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatCard(
                label = "Costs",
                value = "$${String.format("%.0f", stats.totalCosts)}",
                icon = Icons.Default.Receipt,
                accentColor = Red,
                modifier = Modifier.weight(1f)
            )
            StatCard(
                label = "Profit",
                value = "$${String.format("%.0f", stats.netProfit)}",
                icon = Icons.Default.TrendingUp,
                accentColor = Color(0xFF00D68F),
                modifier = Modifier.weight(1f),
                subtitle = "${String.format("%.0f", (stats.netProfit / stats.totalRevenue) * 100)}% margin"
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        OrderStatusPipeline(
            orders = orders,
            accentColor = selectedShop.themeColor,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        BudgetCard(
            budget = budget,
            accentColor = selectedShop.themeColor,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        GelatoSavingsCard(
            totalSavings = stats.totalGelatoSavings,
            accentColor = selectedShop.themeColor,
            modifier = Modifier.padding(horizontal = 20.dp)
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

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Recent",
            color = TextSecondary,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        orders.take(3).forEach { order ->
            OrderCard(
                order = order,
                accentColor = selectedShop.themeColor,
                modifier = Modifier.padding(horizontal = 20.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        Spacer(modifier = Modifier.height(100.dp))
    }
}

package com.etsytracker.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.etsytracker.model.*
import com.etsytracker.ui.components.OrderCard
import com.etsytracker.ui.components.TimeFilterBar
import com.etsytracker.ui.theme.*

@Composable
fun OrdersScreen(
    selectedShop: Shop,
    selectedFilter: TimeFilter,
    onFilterSelected: (TimeFilter) -> Unit
) {
    val orders = MockData.ordersForShop(selectedShop.id)
    var statusFilter by remember { mutableStateOf<OrderStatus?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        TimeFilterBar(
            selectedFilter = selectedFilter,
            accentColor = selectedShop.themeColor,
            onFilterSelected = onFilterSelected
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${orders.size} orders",
                color = TextSecondary,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium
            )
            IconButton(onClick = { }) {
                Icon(
                    imageVector = Icons.Default.FilterList,
                    contentDescription = "Filter",
                    tint = TextSecondary
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val filteredOrders = if (statusFilter != null) {
                orders.filter { it.status == statusFilter }
            } else orders

            filteredOrders.forEach { order ->
                OrderCard(
                    order = order,
                    accentColor = selectedShop.themeColor
                )
            }

            Spacer(modifier = Modifier.height(100.dp))
        }
    }
}

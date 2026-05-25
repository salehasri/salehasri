package com.etsytracker.model

import androidx.compose.ui.graphics.Color

object MockData {

    val shops = listOf(
        Shop(
            id = "shop1",
            name = "BookHaven",
            themeColor = Color(0xFFE86833),
            secondaryColor = Color(0xFFFF9A6C)
        ),
        Shop(
            id = "shop2",
            name = "PrintCraft",
            themeColor = Color(0xFF6C5CE7),
            secondaryColor = Color(0xFFA29BFE)
        ),
        Shop(
            id = "shop3",
            name = "ArtVault",
            themeColor = Color(0xFF00B894),
            secondaryColor = Color(0xFF55EFC4)
        )
    )

    val orders = listOf(
        Order("1", "shop1", "The Silent Garden", null, 1, 24.99, 8.50, 11.20, 1.75, "TRK001", OrderStatus.DELIVERED, System.currentTimeMillis()),
        Order("2", "shop1", "Midnight Echoes", null, 1, 19.99, 7.20, 9.80, 1.40, "TRK002", OrderStatus.SHIPPED, System.currentTimeMillis() - 86400000),
        Order("3", "shop1", "Ocean Whispers", null, 2, 44.98, 15.00, 20.40, 3.15, null, OrderStatus.PRINTING, System.currentTimeMillis() - 172800000),
        Order("4", "shop1", "Dawn Runner", null, 1, 29.99, 9.80, 13.20, 2.10, null, OrderStatus.RECEIVED, System.currentTimeMillis()),
        Order("5", "shop1", "The Last Frontier", null, 1, 22.50, 8.00, 10.80, 1.58, "TRK005", OrderStatus.DELIVERED, System.currentTimeMillis() - 259200000),
        Order("6", "shop2", "Custom Poster Set", null, 3, 59.97, 18.00, 24.60, 4.20, "TRK006", OrderStatus.DELIVERED, System.currentTimeMillis()),
        Order("7", "shop2", "Canvas Print XL", null, 1, 49.99, 22.00, 29.50, 3.50, "TRK007", OrderStatus.SHIPPED, System.currentTimeMillis() - 86400000),
        Order("8", "shop2", "Mini Art Cards", null, 5, 34.95, 10.00, 14.00, 2.45, null, OrderStatus.PRINTING, System.currentTimeMillis()),
        Order("9", "shop3", "Abstract Wall Art", null, 1, 39.99, 14.50, 19.60, 2.80, "TRK009", OrderStatus.DELIVERED, System.currentTimeMillis() - 86400000),
        Order("10", "shop3", "Digital Frame Print", null, 2, 55.98, 19.00, 25.80, 3.92, null, OrderStatus.RECEIVED, System.currentTimeMillis())
    )

    fun ordersForShop(shopId: String) = orders.filter { it.shopId == shopId }

    fun statsForShop(shopId: String): ShopStats {
        val shopOrders = ordersForShop(shopId)
        val totalRevenue = shopOrders.sumOf { it.revenue }
        val totalCosts = shopOrders.sumOf { it.printingCost + it.etsyFees }
        val totalSavings = shopOrders.sumOf { it.printingCostBeforeDiscount - it.printingCost }
        return ShopStats(
            totalOrders = shopOrders.size,
            totalRevenue = totalRevenue,
            totalCosts = totalCosts,
            totalGelatoSavings = totalSavings,
            netProfit = totalRevenue - totalCosts
        )
    }

    fun budgetForShop(shopId: String): BudgetInfo {
        val spent = ordersForShop(shopId).sumOf { it.printingCost }
        return BudgetInfo(totalBudget = 1000.0, spent = spent)
    }

    val revenueChartData: List<Pair<String, Double>>
        get() = listOf(
            "Mon" to 24.99,
            "Tue" to 44.98,
            "Wed" to 19.99,
            "Thu" to 74.97,
            "Fri" to 52.49,
            "Sat" to 89.97,
            "Sun" to 29.99
        )

    val profitChartData: List<Pair<String, Double>>
        get() = listOf(
            "Mon" to 13.74,
            "Tue" to 23.68,
            "Wed" to 10.39,
            "Thu" to 42.12,
            "Fri" to 28.96,
            "Sat" to 51.32,
            "Sun" to 16.41
        )
}

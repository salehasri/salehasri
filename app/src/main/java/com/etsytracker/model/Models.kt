package com.etsytracker.model

import androidx.compose.ui.graphics.Color

data class Shop(
    val id: String,
    val name: String,
    val imageUrl: String? = null,
    val themeColor: Color,
    val secondaryColor: Color,
    val currency: String = "USD"
)

data class Order(
    val id: String,
    val shopId: String,
    val itemName: String,
    val itemImageUrl: String? = null,
    val quantity: Int,
    val revenue: Double,
    val printingCost: Double,
    val printingCostBeforeDiscount: Double,
    val etsyFees: Double = 0.0,
    val trackingNumber: String? = null,
    val status: OrderStatus,
    val date: Long
)

enum class OrderStatus {
    RECEIVED, PRINTING, SHIPPED, DELIVERED
}

data class BudgetInfo(
    val totalBudget: Double,
    val spent: Double
) {
    val remaining: Double get() = totalBudget - spent
    val percentUsed: Float get() = if (totalBudget > 0) (spent / totalBudget).toFloat() else 0f
}

data class ShopStats(
    val totalOrders: Int,
    val totalRevenue: Double,
    val totalCosts: Double,
    val totalGelatoSavings: Double,
    val netProfit: Double
)

enum class TimeFilter(val label: String) {
    TODAY("Today"),
    YESTERDAY("Yesterday"),
    THIS_WEEK("Week"),
    THIS_MONTH("Month"),
    LAST_30_DAYS("30 Days"),
    THIS_YEAR("Year"),
    LAST_YEAR("Last Year"),
    ALL_TIME("All")
}

package com.etsytracker.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.etsytracker.model.Order
import com.etsytracker.model.OrderStatus
import com.etsytracker.ui.theme.*

@Composable
fun OrderCard(
    order: Order,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    val statusColor = when (order.status) {
        OrderStatus.RECEIVED -> Color(0xFF74B9FF)
        OrderStatus.PRINTING -> Color(0xFFFFAA33)
        OrderStatus.SHIPPED -> Color(0xFFA29BFE)
        OrderStatus.DELIVERED -> Green
    }
    val statusIcon = when (order.status) {
        OrderStatus.RECEIVED -> Icons.Default.Inbox
        OrderStatus.PRINTING -> Icons.Default.Print
        OrderStatus.SHIPPED -> Icons.Default.LocalShipping
        OrderStatus.DELIVERED -> Icons.Default.CheckCircle
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(DarkCard)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(accentColor.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.MenuBook,
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = order.itemName,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = statusIcon,
                        contentDescription = null,
                        tint = statusColor,
                        modifier = Modifier.size(12.dp)
                    )
                    Text(
                        text = order.status.name.lowercase().replaceFirstChar { it.uppercase() },
                        color = statusColor,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium
                    )
                    if (order.quantity > 1) {
                        Text(
                            text = "  ×${order.quantity}",
                            color = TextMuted,
                            fontSize = 11.sp
                        )
                    }
                }
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "$${String.format("%.2f", order.revenue)}",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(2.dp))
                val profit = order.revenue - order.printingCost - order.etsyFees
                Text(
                    text = "+$${String.format("%.2f", profit)}",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    color = Green
                )
            }
        }
    }
}

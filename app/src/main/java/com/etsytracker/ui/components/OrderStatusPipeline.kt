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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.etsytracker.model.Order
import com.etsytracker.model.OrderStatus
import com.etsytracker.ui.theme.*

@Composable
fun OrderStatusPipeline(
    orders: List<Order>,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    val statuses = listOf(
        StatusItem(OrderStatus.RECEIVED, Icons.Default.Inbox, Color(0xFF74B9FF)),
        StatusItem(OrderStatus.PRINTING, Icons.Default.Print, Color(0xFFFFAA33)),
        StatusItem(OrderStatus.SHIPPED, Icons.Default.LocalShipping, Color(0xFFA29BFE)),
        StatusItem(OrderStatus.DELIVERED, Icons.Default.CheckCircle, Green)
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(DarkCard)
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        statuses.forEach { item ->
            val count = orders.count { it.status == item.status }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(item.color.copy(alpha = 0.12f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = null,
                        tint = item.color,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "$count",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Text(
                    text = item.status.name.lowercase().replaceFirstChar { it.uppercase() },
                    color = TextMuted,
                    fontSize = 10.sp
                )
            }
        }
    }
}

private data class StatusItem(
    val status: OrderStatus,
    val icon: ImageVector,
    val color: Color
)

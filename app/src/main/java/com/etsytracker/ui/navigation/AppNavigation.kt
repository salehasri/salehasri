package com.etsytracker.ui.navigation

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.etsytracker.model.*
import com.etsytracker.ui.components.ShopSelector
import com.etsytracker.ui.screens.*
import com.etsytracker.ui.theme.*

enum class Screen(
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    DASHBOARD("Home", Icons.Filled.Dashboard, Icons.Outlined.Dashboard),
    ORDERS("Orders", Icons.Filled.Receipt, Icons.Outlined.Receipt),
    ANALYTICS("Analytics", Icons.Filled.BarChart, Icons.Outlined.BarChart),
    SETTINGS("Settings", Icons.Filled.Settings, Icons.Outlined.Settings)
}

@Composable
fun AppNavigation() {
    var currentScreen by remember { mutableStateOf(Screen.DASHBOARD) }
    var selectedShop by remember { mutableStateOf(MockData.shops.first()) }
    var selectedFilter by remember { mutableStateOf(TimeFilter.THIS_MONTH) }

    Box(modifier = Modifier.fillMaxSize().background(DarkBackground)) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = currentScreen.label,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(DarkCard),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = null,
                        tint = TextSecondary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            // Shop selector
            ShopSelector(
                shops = MockData.shops,
                selectedShopId = selectedShop.id,
                onShopSelected = { selectedShop = it },
                onAddShop = { }
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Content
            Box(modifier = Modifier.weight(1f)) {
                when (currentScreen) {
                    Screen.DASHBOARD -> DashboardScreen(selectedShop, selectedFilter, { selectedFilter = it })
                    Screen.ORDERS -> OrdersScreen(selectedShop, selectedFilter, { selectedFilter = it })
                    Screen.ANALYTICS -> AnalyticsScreen(selectedShop, selectedFilter, { selectedFilter = it })
                    Screen.SETTINGS -> SettingsScreen(selectedShop)
                }
            }
        }

        // Bottom nav
        BottomNavBar(
            currentScreen = currentScreen,
            accentColor = selectedShop.themeColor,
            onScreenSelected = { currentScreen = it },
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Composable
private fun BottomNavBar(
    currentScreen: Screen,
    accentColor: Color,
    onScreenSelected: (Screen) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(DarkSurface.copy(alpha = 0.95f))
            .navigationBarsPadding()
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Screen.entries.forEach { screen ->
                val isSelected = screen == currentScreen
                val color by animateColorAsState(
                    if (isSelected) accentColor else TextMuted,
                    label = "navColor"
                )

                Column(
                    modifier = Modifier
                        .clickable(
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() }
                        ) { onScreenSelected(screen) }
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = if (isSelected) screen.selectedIcon else screen.unselectedIcon,
                        contentDescription = screen.label,
                        tint = color,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = screen.label,
                        color = color,
                        fontSize = 11.sp,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
                    )
                }
            }
        }
    }
}

package com.etsytracker.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import com.etsytracker.model.Shop
import com.etsytracker.ui.theme.*

@Composable
fun SettingsScreen(
    selectedShop: Shop
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
    ) {
        Spacer(modifier = Modifier.height(12.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(DarkCard)
                .padding(20.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(selectedShop.themeColor),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = selectedShop.name.take(2).uppercase(),
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        text = selectedShop.name,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Text(
                        text = "Shop Settings",
                        color = TextMuted,
                        fontSize = 13.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        SectionLabel("Shop")
        SettingsItem(Icons.Default.Edit, "Name", selectedShop.themeColor)
        SettingsItem(Icons.Default.Palette, "Theme Color", selectedShop.themeColor)
        SettingsItem(Icons.Default.Image, "Shop Image", selectedShop.themeColor)
        SettingsItem(Icons.Default.AttachMoney, "Currency", selectedShop.themeColor)

        Spacer(modifier = Modifier.height(20.dp))

        SectionLabel("Integrations")
        SettingsItem(Icons.Default.Email, "Gmail", selectedShop.themeColor)
        SettingsItem(Icons.Default.Print, "Gelato", selectedShop.themeColor)
        SettingsItem(Icons.Default.CardMembership, "Gelato+", selectedShop.themeColor)

        Spacer(modifier = Modifier.height(20.dp))

        SectionLabel("Budget")
        SettingsItem(Icons.Default.AccountBalanceWallet, "Set Budget", selectedShop.themeColor)
        SettingsItem(Icons.Default.Refresh, "Reset Budget", selectedShop.themeColor)

        Spacer(modifier = Modifier.height(20.dp))

        SectionLabel("Notifications")
        SettingsToggle(Icons.Default.Notifications, "New Orders", selectedShop.themeColor, true)
        SettingsToggle(Icons.Default.Warning, "Low Budget", selectedShop.themeColor, true)

        Spacer(modifier = Modifier.height(20.dp))

        SectionLabel("Data")
        SettingsItem(Icons.Default.FileDownload, "Export CSV", selectedShop.themeColor)
        SettingsItem(Icons.Default.PictureAsPdf, "Export PDF", selectedShop.themeColor)

        Spacer(modifier = Modifier.height(100.dp))
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(
        text = text,
        color = TextMuted,
        fontSize = 12.sp,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier.padding(bottom = 8.dp, start = 4.dp)
    )
}

@Composable
private fun SettingsItem(
    icon: ImageVector,
    label: String,
    accentColor: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(DarkCard)
            .clickable { }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = accentColor,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(14.dp))
        Text(
            text = label,
            color = TextPrimary,
            fontSize = 14.sp,
            modifier = Modifier.weight(1f)
        )
        Icon(
            imageVector = Icons.Default.ChevronRight,
            contentDescription = null,
            tint = TextMuted,
            modifier = Modifier.size(18.dp)
        )
    }
    Spacer(modifier = Modifier.height(4.dp))
}

@Composable
private fun SettingsToggle(
    icon: ImageVector,
    label: String,
    accentColor: Color,
    defaultValue: Boolean
) {
    var checked by remember { mutableStateOf(defaultValue) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(DarkCard)
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = accentColor,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(14.dp))
        Text(
            text = label,
            color = TextPrimary,
            fontSize = 14.sp,
            modifier = Modifier.weight(1f)
        )
        Switch(
            checked = checked,
            onCheckedChange = { checked = it },
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = accentColor,
                uncheckedThumbColor = TextMuted,
                uncheckedTrackColor = DarkCardElevated
            )
        )
    }
    Spacer(modifier = Modifier.height(4.dp))
}

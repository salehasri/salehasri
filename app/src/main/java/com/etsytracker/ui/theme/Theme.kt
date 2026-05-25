package com.etsytracker.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val DarkBackground = Color(0xFF0F0F14)
val DarkSurface = Color(0xFF1A1A24)
val DarkCard = Color(0xFF22222E)
val DarkCardElevated = Color(0xFF2A2A38)
val TextPrimary = Color(0xFFEEEEF0)
val TextSecondary = Color(0xFF8E8E9A)
val TextMuted = Color(0xFF5A5A68)
val Green = Color(0xFF00D68F)
val Red = Color(0xFFFF6B6B)

private val DarkColorScheme = darkColorScheme(
    background = DarkBackground,
    surface = DarkSurface,
    surfaceVariant = DarkCard,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    onSurfaceVariant = TextSecondary,
    primary = Color(0xFFE86833),
    onPrimary = Color.White,
    secondary = Color(0xFF6C5CE7),
    onSecondary = Color.White,
    error = Red
)

@Composable
fun EtsyTrackerTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}

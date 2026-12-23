package com.voltvpn.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val VoltColors = darkColorScheme(
    primary = Color(0xFF75E6D0),
    secondary = Color(0xFF8DA8FF),
    background = Color(0xFF090D16),
    surface = Color(0xFF121A27),
    surfaceVariant = Color(0xFF1B2636),
    onPrimary = Color(0xFF071411),
    onBackground = Color(0xFFEAF1FA),
    onSurface = Color(0xFFEAF1FA)
)

@Composable
fun VoltTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = VoltColors, content = content)
}

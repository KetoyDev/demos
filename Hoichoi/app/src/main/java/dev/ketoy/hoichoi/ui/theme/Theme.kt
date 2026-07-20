package dev.ketoy.hoichoi.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Hoichoi is a fixed dark theme (near-black surfaces, red→magenta accent).
private val HoichoiColorScheme =
    darkColorScheme(
        primary = Color(0xFFE50914),
        secondary = Color(0xFFB0106F),
        background = Color(0xFF0E0E12),
        surface = Color(0xFF16161C),
        onPrimary = Color.White,
        onBackground = Color.White,
        onSurface = Color.White,
    )

@Composable
fun HoichoiTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = HoichoiColorScheme,
        typography = Typography,
        content = content,
    )
}

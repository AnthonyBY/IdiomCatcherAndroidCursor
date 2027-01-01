package com.idiom.catcher.android.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Neutral50 = Color(0xFFF5F5F5)
private val Neutral200 = Color(0xFFCACBCC)
private val Neutral500 = Color(0xFF7C7E80)
private val Neutral900 = Color(0xFF17181A)
private val ShadesWhite = Color(0xFFFFFFFF)

private val Night50 = Color(0xFFECEDEE)
private val Night300 = Color(0xFFA3A5A7)
private val Night700 = Color(0xFF3A3C3F)
private val Night800 = Color(0xFF1E1F21)
private val Night900 = Color(0xFF121314)

private val LightColorScheme = lightColorScheme(
    primary = Neutral900,
    onPrimary = ShadesWhite,
    background = Neutral50,
    onBackground = Neutral900,
    surface = ShadesWhite,
    onSurface = Neutral900,
    surfaceVariant = Neutral50,
    onSurfaceVariant = Neutral500,
    outline = Neutral200,
    inverseSurface = Neutral900,
    inverseOnSurface = ShadesWhite,
    // Highlights the tapped word.
    tertiaryContainer = Color(0xFFFFE08A),
    onTertiaryContainer = Neutral900,
)

private val DarkColorScheme = darkColorScheme(
    primary = Night50,
    onPrimary = Night900,
    background = Night900,
    onBackground = Night50,
    surface = Night800,
    onSurface = Night50,
    surfaceVariant = Night900,
    onSurfaceVariant = Night300,
    outline = Night700,
    inverseSurface = Night50,
    inverseOnSurface = Night900,
    tertiaryContainer = Color(0xFF665010),
    onTertiaryContainer = Night50,
)

@Composable
fun IdiomCatcherTheme(isDark: Boolean, content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isDark) DarkColorScheme else LightColorScheme,
        content = content
    )
}

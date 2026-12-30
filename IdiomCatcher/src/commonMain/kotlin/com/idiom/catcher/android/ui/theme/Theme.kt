package com.idiom.catcher.android.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Neutral50 = Color(0xFFF5F5F5)
val Neutral100 = Color(0xFFE3E5E5)
val Neutral200 = Color(0xFFCACBCC)
val Neutral400 = Color(0xFF969899)
val Neutral500 = Color(0xFF7C7E80)
val Neutral800 = Color(0xFF323333)
val Neutral900 = Color(0xFF17181A)
val ShadesWhite = Color(0xFFFFFFFF)
val WordHighlight = Color(0xFFFFE08A)

private val LightColorScheme = lightColorScheme(
    primary = Neutral900,
    onPrimary = ShadesWhite,
    background = Neutral50,
    onBackground = Neutral900,
    surface = ShadesWhite,
    onSurface = Neutral900,
    surfaceVariant = Neutral50,
    outline = Neutral200,
)

@Composable
fun IdiomCatcherTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        content = content
    )
}

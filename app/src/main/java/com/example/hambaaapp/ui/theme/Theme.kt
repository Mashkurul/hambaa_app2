package com.example.hambaaapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryForest,
    secondary = SecondaryFresh,
    background = Color(0xFF121212),
    surface = GlassSurfaceDark,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFFF0F5F1),
    onSurface = Color(0xFFF0F5F1),
    outline = GlassBorderDark
)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryForest,
    secondary = SecondaryFresh,
    background = Color(0xFFF7F9F5),
    surface = GlassSurface,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFF1A2E20),
    onSurface = Color(0xFF1A2E20),
    outline = GlassBorder
)

@Composable
fun HambaaAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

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
    surface = Color(0xFF1E1E1E),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFFE0E0E0),
    onSurface = Color(0xFFE0E0E0),
    outline = Color(0xFF333333)
)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryForest,
    secondary = SecondaryFresh,
    background = BaseBgCream,
    surface = BaseSurfaceCard,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = BaseTextCharcoal,
    onSurface = BaseTextCharcoal,
    outline = BaseBorderGreen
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

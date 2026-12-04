package com.example.hambaaapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val PrimaryForest = Color(0xFF1B5E20)
val PrimaryForestDark = Color(0xFF144718)
val SecondaryFresh = Color(0xFF4CAF50)
val SoftGreenContainer = Color(0xFFE8F5E9)
val WarningAmber = Color(0xFFF59E0B)
val ErrorRed = Color(0xFFE53935)

// Glassy UI Design Tokens
val GlassSurface = Color(0xB8FFFFFF) // 72% translucent white
val GlassSurfaceDark = Color(0xB81E1E1E) // 72% translucent dark glass
val GlassGreen = Color(0xA6E8F5E9)
val GlassAmber = Color(0xA6FEF3C7)
val GlassRed = Color(0xB8FFEBEE)
val GlassHero = Color(0xD91B5E20)
val GlassBorder = Color(0xE0FFFFFF) // 1dp specular white highlight border
val GlassBorderDark = Color(0x33FFFFFF) // Subtle dark border
val AmbientStart = Color(0xFFE8F3EA)
val AmbientCenter = Color(0xFFF7F9F5)
val AmbientEnd = Color(0xFFDCECE0)

// Theme-aware dynamic glass colors
val BgCream: Color
    @Composable get() = Color.Transparent

val SurfaceCard: Color
    @Composable get() = if (isSystemInDarkTheme()) GlassSurfaceDark else GlassSurface

val TextCharcoal: Color
    @Composable get() = if (isSystemInDarkTheme()) Color(0xFFF0F5F1) else Color(0xFF1A2E20)

val TextMuted: Color
    @Composable get() = if (isSystemInDarkTheme()) Color(0xFFB0C4B1) else Color(0xFF4B554E)

val BorderGreen: Color
    @Composable get() = if (isSystemInDarkTheme()) GlassBorderDark else GlassBorder

package com.example.hambaaapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val PrimaryForest = Color(0xFF1B5E20)
val PrimaryForestDark = Color(0xFF144718)
val SecondaryFresh = Color(0xFF4CAF50)
val SoftGreenContainer = Color(0xFFE8F5E9)
val WarningAmber = Color(0xFFF59E0B)
val ErrorRed = Color(0xFFE53935)

val BaseBgCream = Color(0xFFF7F9F5)
val BaseSurfaceCard = Color(0xB8FFFFFF)
val BaseTextCharcoal = Color(0xFF212121)
val BaseTextMuted = Color(0xFF757575)
val BaseBorderGreen = Color(0xE0FFFFFF)

// Glassy UI Design Tokens
val GlassSurface = Color(0xB8FFFFFF)
val GlassSurfaceDark = Color(0xB81E1E1E)
val GlassGreen = Color(0xA6E8F5E9)
val GlassAmber = Color(0xA6FEF3C7)
val GlassRed = Color(0xB8FFEBEE)
val GlassHero = Color(0xD91B5E20)
val GlassBorder = Color(0xE0FFFFFF)
val GlassBorderDark = Color(0x33FFFFFF)
val AmbientStart = Color(0xFFE8F3EA)
val AmbientCenter = Color(0xFFF7F9F5)
val AmbientEnd = Color(0xFFDCECE0)

// Theme-aware dynamic glass colors mapped directly to MaterialTheme.colorScheme & Transparent background for ambient gradient
val BgCream: Color
    @Composable get() = Color.Transparent

val SurfaceCard: Color
    @Composable get() = if (MaterialTheme.colorScheme.background.red < 0.2f) GlassSurfaceDark else GlassSurface

val TextCharcoal: Color
    @Composable get() = MaterialTheme.colorScheme.onSurface

val TextMuted: Color
    @Composable get() = if (MaterialTheme.colorScheme.background.red < 0.2f) Color(0xFFB0B0B0) else BaseTextMuted

val BorderGreen: Color
    @Composable get() = if (MaterialTheme.colorScheme.background.red < 0.2f) GlassBorderDark else GlassBorder

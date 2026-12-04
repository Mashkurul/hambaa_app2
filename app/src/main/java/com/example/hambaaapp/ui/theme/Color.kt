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

// Glassy UI Design Tokens
val GlassSurface = Color(0xB8FFFFFF)
val GlassSurfaceDark = Color(0xB81E1E1E)
val GlassBorder = Color(0xE0FFFFFF)
val GlassBorderDark = Color(0x33FFFFFF)
val AmbientStart = Color(0xFFE8F3EA)
val AmbientCenter = Color(0xFFF7F9F5)
val AmbientEnd = Color(0xFFDCECE0)

// Theme-aware dynamic colors mapped directly to MaterialTheme.colorScheme
val BgCream: Color
    @Composable get() = MaterialTheme.colorScheme.background

val SurfaceCard: Color
    @Composable get() = MaterialTheme.colorScheme.surface

val TextCharcoal: Color
    @Composable get() = MaterialTheme.colorScheme.onSurface

val TextMuted: Color
    @Composable get() = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)

val BorderGreen: Color
    @Composable get() = MaterialTheme.colorScheme.outline

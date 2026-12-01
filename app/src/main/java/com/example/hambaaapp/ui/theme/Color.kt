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
val BaseSurfaceCard = Color(0xFFFFFFFF)
val BaseTextCharcoal = Color(0xFF212121)
val BaseTextMuted = Color(0xFF757575)
val BaseBorderGreen = Color(0xFFDCE4D8)

// Theme-aware dynamic colors mapped directly to MaterialTheme.colorScheme
val BgCream: Color
    @Composable get() = MaterialTheme.colorScheme.background

val SurfaceCard: Color
    @Composable get() = MaterialTheme.colorScheme.surface

val TextCharcoal: Color
    @Composable get() = MaterialTheme.colorScheme.onSurface

val TextMuted: Color
    @Composable get() = if (MaterialTheme.colorScheme.background.red < 0.2f) Color(0xFFB0B0B0) else BaseTextMuted

val BorderGreen: Color
    @Composable get() = MaterialTheme.colorScheme.outline

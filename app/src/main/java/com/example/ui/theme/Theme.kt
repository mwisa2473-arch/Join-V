package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val ButemboDarkColorScheme = darkColorScheme(
    primary = ElectricTurquoise,
    onPrimary = OnTurquoise,
    primaryContainer = TurquoiseContainer,
    onPrimaryContainer = OnTurquoiseContainer,
    secondary = TurquoiseDim,
    onSecondary = OnTurquoise,
    secondaryContainer = DarkElevated,
    onSecondaryContainer = TextPrimary,
    tertiary = WarmAmber,
    onTertiary = PureBlack,
    background = PureBlack,
    onBackground = TextPrimary,
    surface = ObsidianSurface,
    onSurface = TextPrimary,
    surfaceVariant = DarkCard,
    onSurfaceVariant = TextSecondary,
    surfaceContainerLowest = PureBlack,
    surfaceContainerLow = ObsidianLow,
    surfaceContainer = DarkCard,
    surfaceContainerHigh = DarkElevated,
    surfaceContainerHighest = DarkHighest,
    outline = TextMuted,
    outlineVariant = BorderHairline,
    error = CoralRed,
    onError = PureBlack
)

val ButemboShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun ButemboConnectTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ButemboDarkColorScheme,
        typography = ButemboTypography,
        shapes = ButemboShapes,
        content = content
    )
}

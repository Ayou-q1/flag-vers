package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val FlagverseDarkColorScheme = darkColorScheme(
    primary = ElectricOrange,
    onPrimary = TextPrimary,
    primaryContainer = ElectricOrangeContainer,
    onPrimaryContainer = ElectricOrangeBright,
    secondary = NeonCyan,
    onSecondary = NavyVoid,
    secondaryContainer = NeonCyanContainer,
    onSecondaryContainer = NeonCyan,
    tertiary = ChampGold,
    onTertiary = NavyVoid,
    tertiaryContainer = ChampGoldContainer,
    onTertiaryContainer = ChampGold,
    background = NavyVoid,
    onBackground = TextPrimary,
    surface = NavySurface,
    onSurface = TextPrimary,
    surfaceVariant = NavyCard,
    onSurfaceVariant = TextSecondary,
    surfaceContainerHigh = NavyElevated,
    outline = SlateBorder,
    error = CrimsonAlert,
    onError = TextPrimary,
    errorContainer = CrimsonContainer
)

private val FlagverseShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun FlagverseTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = FlagverseDarkColorScheme,
        typography = FlagverseTypography,
        shapes = FlagverseShapes,
        content = content
    )
}

package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val ZaxxDarkColorScheme = darkColorScheme(
    primary = CrimsonRed,
    onPrimary = CrispWhite,
    primaryContainer = CrimsonDeep,
    onPrimaryContainer = CrimsonBright,
    secondary = SoftSilver,
    onSecondary = ObsidianBlack,
    secondaryContainer = CharcoalSurface,
    onSecondaryContainer = CrispWhite,
    tertiary = RoseGlow,
    onTertiary = ObsidianBlack,
    background = ObsidianBlack,
    onBackground = CrispWhite,
    surface = ObsidianSurface,
    onSurface = CrispWhite,
    surfaceVariant = CharcoalSurface,
    onSurfaceVariant = MutedSlate,
    surfaceContainerLowest = ObsidianBlack,
    surfaceContainerLow = ObsidianSurface,
    surfaceContainer = CharcoalSurface,
    surfaceContainerHigh = CarbonGlass,
    outline = GlassBorder,
    outlineVariant = SubtleDivider,
    error = CoralError,
    onError = ObsidianBlack
)

val ZaxxShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun ZaxxStudioTheme(
    isArabic: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ZaxxDarkColorScheme,
        typography = zaxxTypography(isArabic = isArabic),
        shapes = ZaxxShapes,
        content = content
    )
}

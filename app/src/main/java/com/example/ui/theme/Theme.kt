package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val ArchiveDarkColorScheme = darkColorScheme(
    primary = ArchiveBrassGold,
    onPrimary = ArchiveNightInk,
    primaryContainer = ArchiveBrassContainer,
    onPrimaryContainer = ArchiveBrassGold,
    secondary = ArchiveSourceTeal,
    onSecondary = ArchiveNightInk,
    secondaryContainer = ArchiveSourceTealContainer,
    onSecondaryContainer = ArchiveSourceTeal,
    tertiary = ArchiveStampCrimson,
    onTertiary = Color.White,
    tertiaryContainer = ArchiveStampCrimsonContainer,
    onTertiaryContainer = ArchiveStampCrimson,
    background = ArchiveNightInk,
    onBackground = ArchivePaperText,
    surface = ArchiveSlateSurface,
    onSurface = ArchivePaperText,
    surfaceVariant = ArchiveCardSurface,
    onSurfaceVariant = ArchiveSteelMuted,
    surfaceContainerLow = ArchiveSlateSurface,
    surfaceContainer = ArchiveCardSurface,
    surfaceContainerHigh = ArchiveElevatedSurface,
    outline = ArchiveOutlineDark,
    outlineVariant = Color(0xFF213044),
)

private val ArchiveLightColorScheme = lightColorScheme(
    primary = ArchiveBrassDark,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFF3E4C3),
    onPrimaryContainer = Color(0xFF3E2900),
    secondary = Color(0xFF0F6B64),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFCFF0EC),
    onSecondaryContainer = Color(0xFF063B37),
    tertiary = Color(0xFFB3261E),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFF9DEDC),
    onTertiaryContainer = Color(0xFF410E0B),
    background = ArchivePaperLight,
    onBackground = ArchiveInkTextDark,
    surface = ArchivePaperLight,
    onSurface = ArchiveInkTextDark,
    surfaceVariant = ArchiveCardAltLight,
    onSurfaceVariant = ArchiveMutedTextLight,
    surfaceContainerLow = ArchiveCardLight,
    surfaceContainer = ArchiveCardLight,
    surfaceContainerHigh = ArchiveCardAltLight,
    outline = ArchiveOutlineLight,
    outlineVariant = Color(0xFFE3DDD0),
)

val ArchiveShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(24.dp),
)

@Composable
fun EpsteinAktenTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) ArchiveDarkColorScheme else ArchiveLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = ArchiveShapes,
        content = content,
    )
}

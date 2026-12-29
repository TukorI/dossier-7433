package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// Modern Obsidian & Editorial Crimson Palette
private val ObsidianBg = Color(0xFF0C0E13)
private val ObsidianSurface = Color(0xFF141720)
private val ObsidianSurfaceVariant = Color(0xFF1D212D)
private val ObsidianElevated = Color(0xFF252A38)
private val ObsidianOutline = Color(0xFF2E3444)
private val ObsidianHairline = Color(0xFF212633)

private val EditorialCrimson = Color(0xFFE05252)
private val EditorialCrimsonContainer = Color(0xFF3A181B)
private val WarmGold = Color(0xFFD9B25F)
private val WarmGoldContainer = Color(0xFF302713)
private val JudicialBlue = Color(0xFF8AB4F8)
private val JudicialBlueContainer = Color(0xFF172C4D)
private val IvoryText = Color(0xFFF2F4F8)
private val SlateMuted = Color(0xFF9CA4B4)

private val ArchiveDarkColorScheme = darkColorScheme(
    primary = EditorialCrimson,
    onPrimary = Color.White,
    primaryContainer = EditorialCrimsonContainer,
    onPrimaryContainer = Color(0xFFFFC5C2),
    secondary = WarmGold,
    onSecondary = ObsidianBg,
    secondaryContainer = WarmGoldContainer,
    onSecondaryContainer = Color(0xFFFBE7B5),
    tertiary = JudicialBlue,
    onTertiary = ObsidianBg,
    tertiaryContainer = JudicialBlueContainer,
    onTertiaryContainer = Color(0xFFD6E6FF),
    background = ObsidianBg,
    onBackground = IvoryText,
    surface = ObsidianSurface,
    onSurface = IvoryText,
    surfaceVariant = ObsidianSurfaceVariant,
    onSurfaceVariant = SlateMuted,
    surfaceContainerLow = ObsidianSurface,
    surfaceContainer = ObsidianSurfaceVariant,
    surfaceContainerHigh = ObsidianElevated,
    outline = ObsidianOutline,
    outlineVariant = ObsidianHairline,
)

val ArchiveShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(18.dp),
    extraLarge = RoundedCornerShape(24.dp),
)

@Composable
fun EpsteinAktenTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = ArchiveDarkColorScheme,
        typography = Typography,
        shapes = ArchiveShapes,
        content = content,
    )
}

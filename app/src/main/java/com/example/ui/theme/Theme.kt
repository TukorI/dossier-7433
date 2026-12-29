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

// Gritty True Crime Noir Palette
private val NoirBackground = Color(0xFF09080A)
private val NoirSurface = Color(0xFF141216)
private val NoirSurfaceVariant = Color(0xFF1F1C21)
private val NoirElevated = Color(0xFF2A262D)
private val NoirOutline = Color(0xFF3D353A)

private val NoirCrimson = Color(0xFFE53935)
private val NoirCrimsonContainer = Color(0xFF421213)
private val NoirGold = Color(0xFFD4AF37)
private val NoirGoldContainer = Color(0xFF332911)
private val NoirTextLight = Color(0xFFF2ECE6)
private val NoirTextMuted = Color(0xFFABA196)

private val ArchiveDarkColorScheme = darkColorScheme(
    primary = NoirCrimson,
    onPrimary = Color.White,
    primaryContainer = NoirCrimsonContainer,
    onPrimaryContainer = Color(0xFFFFB4AB),
    secondary = NoirGold,
    onSecondary = NoirBackground,
    secondaryContainer = NoirGoldContainer,
    onSecondaryContainer = Color(0xFFFCE8B2),
    tertiary = Color(0xFF8AB4F8),
    onTertiary = NoirBackground,
    tertiaryContainer = Color(0xFF113264),
    onTertiaryContainer = Color(0xFFD2E3FC),
    background = NoirBackground,
    onBackground = NoirTextLight,
    surface = NoirSurface,
    onSurface = NoirTextLight,
    surfaceVariant = NoirSurfaceVariant,
    onSurfaceVariant = NoirTextMuted,
    surfaceContainerLow = NoirSurface,
    surfaceContainer = NoirSurfaceVariant,
    surfaceContainerHigh = NoirElevated,
    outline = NoirOutline,
    outlineVariant = Color(0xFF262227),
)

private val ArchiveLightColorScheme = lightColorScheme(
    primary = Color(0xFFB71C1C),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFDAD6),
    onPrimaryContainer = Color(0xFF410002),
    secondary = Color(0xFF825500),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFE184),
    onSecondaryContainer = Color(0xFF291800),
    tertiary = Color(0xFF00639B),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFCCE5FF),
    onTertiaryContainer = Color(0xFF001D33),
    background = Color(0xFFFDF8F5),
    onBackground = Color(0xFF1C1B1E),
    surface = Color(0xFFFDF8F5),
    onSurface = Color(0xFF1C1B1E),
    surfaceVariant = Color(0xFFEAE1DE),
    onSurfaceVariant = Color(0xFF4B4547),
    surfaceContainerLow = Color(0xFFFFF8F6),
    surfaceContainer = Color(0xFFF4EDE9),
    surfaceContainerHigh = Color(0xFFEEE7E3),
    outline = Color(0xFF7D7577),
    outlineVariant = Color(0xFFCEC5C7),
)

val ArchiveShapes = Shapes(
    small = RoundedCornerShape(6.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(22.dp),
)

@Composable
fun EpsteinAktenTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    // Enforce high-end Cinematic True Crime Noir theme by default
    val colorScheme = if (darkTheme) ArchiveDarkColorScheme else ArchiveDarkColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = ArchiveShapes,
        content = content,
    )
}

package com.example.myapplication.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = AppPrimary,
    onPrimary = AppOnLight,
    primaryContainer = AppPrimaryContainer,
    onPrimaryContainer = AppOnDark,
    secondary = AppSecondary,
    onSecondary = AppOnLight,
    secondaryContainer = AppSecondaryContainer,
    onSecondaryContainer = AppOnDark,
    tertiary = AppTertiary,
    onTertiary = AppOnLight,
    background = AppBackground,
    onBackground = AppOnDark,
    surface = AppSurface,
    onSurface = AppOnDark,
    surfaceVariant = AppSurfaceVariant,
    onSurfaceVariant = Color(0xFFB6B2C2),
    surfaceContainerLowest = AppBackground,
    surfaceContainerLow = AppSurface,
    surfaceContainer = Color(0xFF191B26),
    surfaceContainerHigh = AppSurfaceVariant,
    surfaceContainerHighest = Color(0xFF302E3B),
    outline = Color(0xFF92899C),
    outlineVariant = Color(0xFF45414F),
    error = AppError,
    onError = AppOnLight
)

private val PinkColorScheme = lightColorScheme(
    primary = PinkPrimary,
    onPrimary = PinkOnLight,
    primaryContainer = PinkPrimaryContainer,
    onPrimaryContainer = PinkOnDark,
    secondary = PinkSecondary,
    onSecondary = PinkOnLight,
    tertiary = PinkTertiary,
    onTertiary = PinkOnLight,
    background = PinkBackground,
    onBackground = PinkOnDark,
    surface = PinkSurface,
    onSurface = PinkOnDark,
    surfaceVariant = PinkSurfaceVariant,
    onSurfaceVariant = Color(0xFF745163),
    secondaryContainer = Color(0xFFF4CEE6),
    onSecondaryContainer = PinkOnDark,
    surfaceContainer = PinkSurface,
    surfaceContainerHigh = PinkSurface,
    error = Color(0xFFAE183D),
    onError = PinkOnLight
)

private val BlueColorScheme = DarkColorScheme.copy(
    primary = Color(0xFF92D6FF),
    onPrimary = Color(0xFF041B38),
    primaryContainer = Color(0xFF164C88),
    secondary = Color(0xFFBAB7FF),
    onSecondary = Color(0xFF13183F),
    secondaryContainer = Color(0xFF313979),
    tertiary = Color(0xFF5BEACB),
    background = Color(0xFF030B1D),
    surface = Color(0xFF0B1C39),
    surfaceVariant = Color(0xFF193860),
    onSurfaceVariant = Color(0xFFC1D5F1),
    surfaceContainerLowest = Color(0xFF040D24),
    surfaceContainerLow = Color(0xFF0B1C39),
    surfaceContainer = Color(0xFF102749),
    surfaceContainerHigh = Color(0xFF16315A),
    surfaceContainerHighest = Color(0xFF214173),
    surfaceTint = Color(0xFF92D6FF),
    outline = Color(0xFF86A5D3),
    outlineVariant = Color(0xFF3A5880)
)

enum class AppTheme(val title: String, val glow: Color) {
    OBSIDIAN("Обсидиан", Color(0xFF942755)),
    BLUE("Синяя", Color(0xFF165EE7)),
    PINK("Розовая", Color(0xFFFF8EC3));

    companion object {
        fun restore(saved: String?, legacyPink: Boolean): AppTheme =
            entries.firstOrNull { it.name == saved } ?: if (legacyPink) PINK else OBSIDIAN
    }
}

val LocalAppTheme = androidx.compose.runtime.staticCompositionLocalOf { AppTheme.OBSIDIAN }

@Composable
fun MyApplicationTheme(
    theme: AppTheme = AppTheme.OBSIDIAN,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = when (theme) {
            AppTheme.OBSIDIAN -> DarkColorScheme
            AppTheme.BLUE -> BlueColorScheme
            AppTheme.PINK -> PinkColorScheme
        },
        shapes = Shapes(
            extraSmall = RoundedCornerShape(12.dp),
            small = RoundedCornerShape(16.dp),
            medium = RoundedCornerShape(22.dp),
            large = RoundedCornerShape(26.dp),
            extraLarge = RoundedCornerShape(32.dp)
        ),
        typography = Typography,
        content = {
            androidx.compose.runtime.CompositionLocalProvider(LocalAppTheme provides theme, content = content)
        }
    )
}

package com.example.myapplication.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import com.example.myapplication.R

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

private val BlueColorScheme = DarkColorScheme.copy(
    primary = Color(0xFF91B6DB),
    onPrimary = Color(0xFF0C1722),
    primaryContainer = Color(0xFF2B4868),
    secondary = Color(0xFFA6B1C5),
    onSecondary = Color(0xFF151C28),
    secondaryContainer = Color(0xFF343F50),
    tertiary = Color(0xFF76CDBB),
    background = Color(0xFF070B11),
    surface = Color(0xFF101A28),
    surfaceVariant = Color(0xFF1D3045),
    onSurfaceVariant = Color(0xFFB5C2D0),
    surfaceContainerLowest = Color(0xFF090E15),
    surfaceContainerLow = Color(0xFF101A28),
    surfaceContainer = Color(0xFF142338),
    surfaceContainerHigh = Color(0xFF1B2D43),
    surfaceContainerHighest = Color(0xFF263D56),
    surfaceTint = Color(0xFF91B6DB),
    outline = Color(0xFF8093A7),
    outlineVariant = Color(0xFF38495C)
)

private val PinkColorScheme = lightColorScheme(
    primary = PinkPrimary,
    onPrimary = PinkOnLight,
    primaryContainer = PinkPrimaryContainer,
    onPrimaryContainer = PinkOnDark,
    secondary = PinkSecondary,
    onSecondary = PinkOnLight,
    secondaryContainer = PinkBackground,
    onSecondaryContainer = PinkOnDark,
    tertiary = PinkTertiary,
    onTertiary = PinkOnLight,
    background = Color(0xFFFFF2F8),
    onBackground = PinkOnDark,
    surface = PinkSurface,
    onSurface = PinkOnDark,
    surfaceVariant = PinkSurfaceVariant,
    onSurfaceVariant = Color(0xFF684558),
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = PinkSurface,
    surfaceContainer = Color(0xFFFFF0F6),
    surfaceContainerHigh = PinkBackground,
    surfaceContainerHighest = PinkSurfaceVariant,
    surfaceTint = PinkPrimary,
    outline = Color(0xFF96657C),
    outlineVariant = Color(0xFFEAC3D5),
    error = Color(0xFFAF1739),
    onError = Color.White
)

enum class AppTheme(val titleRes: Int, val glow: Color) {
    OBSIDIAN(R.string.theme_obsidian, Color(0xFF942755)),
    BLUE(R.string.theme_blue, Color(0xFF305580)),
    PINK(R.string.theme_pink, Color(0xFFFF4295));

    companion object {
        fun restore(saved: String?, legacyPink: Boolean): AppTheme =
            entries.firstOrNull { it.name == saved } ?: OBSIDIAN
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

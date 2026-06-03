package com.n3.habbit.core.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = PrimaryIndigo,
    onPrimary = OnDark,
    primaryContainer = PrimaryIndigoLight,
    onPrimaryContainer = PrimaryIndigoDark,

    secondary = SecondaryNavy,
    onSecondary = OnDark,
    secondaryContainer = NeutralSurfaceVariant,
    onSecondaryContainer = SecondaryNavy,

    tertiary = TertiarySlate,
    onTertiary = OnDark,
    tertiaryContainer = NeutralSurfaceVariant,
    onTertiaryContainer = TertiarySlate,

    background = NeutralBackground,
    onBackground = OnLight,
    surface = NeutralSurface,
    onSurface = OnLight,
    surfaceVariant = NeutralSurfaceVariant,
    onSurfaceVariant = TertiarySlate,
    outline = NeutralOutline,
    outlineVariant = NeutralOutline,

    error = ErrorRed,
    onError = OnDark,
)

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryIndigoLight,
    onPrimary = PrimaryIndigoDark,
    primaryContainer = PrimaryIndigoDark,
    onPrimaryContainer = PrimaryIndigoLight,

    secondary = TertiarySlate,
    onSecondary = OnDark,
    secondaryContainer = SecondaryNavy,
    onSecondaryContainer = NeutralBackground,

    tertiary = TertiarySlate,
    onTertiary = OnDark,

    background = TertiarySlate,
    onBackground = NeutralBackground,
    surface = Color(0xFF1E293B),
    onSurface = NeutralBackground,
    surfaceVariant = Color(0xFF334155),
    onSurfaceVariant = TertiarySlate,
    outline = TertiarySlate,

    error = ErrorRed,
    onError = OnDark,
)

@Composable
fun N3HABBITTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(LocalCoreDimensions provides CoreDimensions()) {
        MaterialTheme(
            colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
            typography = Typography,
            content = content,
        )
    }
}

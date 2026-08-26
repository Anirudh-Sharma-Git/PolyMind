package com.polymind.learner.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = PolyMindOrange,
    onPrimary = PolyMindSurface,

    secondary = PolyMindNavy,
    onSecondary = PolyMindSurface,

    tertiary = PolyMindGreen,
    onTertiary = PolyMindSurface,

    background = PolyMindBackground,
    onBackground = PolyMindTextPrimary,

    surface = PolyMindSurface,
    onSurface = PolyMindTextPrimary,

    surfaceVariant = PolyMindSurfaceSecondary,
    onSurfaceVariant = PolyMindTextSecondary,

    // Navigation / selected-item colors
    primaryContainer = PolyMindOrangeLight,
    onPrimaryContainer = PolyMindNavy,

    secondaryContainer = PolyMindOrangeLight,
    onSecondaryContainer = PolyMindNavy,

    surfaceContainer = PolyMindBackground,
    surfaceContainerLow = PolyMindBackground,
    surfaceContainerHigh = PolyMindSurface,
    surfaceContainerHighest = PolyMindSurfaceSecondary,

    outline = PolyMindBorder
)

private val DarkColorScheme = darkColorScheme(
    primary = PolyMindOrange,
    onPrimary = PolyMindDarkBackground,

    secondary = PolyMindGreen,
    onSecondary = PolyMindDarkBackground,

    tertiary = PolyMindGold,
    onTertiary = PolyMindDarkBackground,

    background = PolyMindDarkBackground,
    onBackground = PolyMindDarkTextPrimary,

    surface = PolyMindDarkSurface,
    onSurface = PolyMindDarkTextPrimary,

    surfaceVariant = PolyMindDarkSurfaceVariant,
    onSurfaceVariant = PolyMindDarkTextSecondary,

    primaryContainer = PolyMindOrange,
    onPrimaryContainer = PolyMindDarkBackground,

    secondaryContainer = PolyMindDarkSurfaceVariant,
    onSecondaryContainer = PolyMindDarkTextPrimary,

    surfaceContainer = PolyMindDarkBackground,
    surfaceContainerLow = PolyMindDarkBackground,
    surfaceContainerHigh = PolyMindDarkSurface,
    surfaceContainerHighest = PolyMindDarkSurfaceVariant,

    outline = PolyMindDarkBorder
)

@Composable
fun PolyMindTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    /*
     * Dynamic colors are intentionally disabled.
     *
     * Android's dynamic Material colors were producing
     * the purple navigation bar seen in the screenshot.
     * PolyMind uses its own fixed brand palette.
     */

    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
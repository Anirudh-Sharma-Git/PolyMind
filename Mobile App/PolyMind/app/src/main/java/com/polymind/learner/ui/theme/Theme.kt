package com.polymind.learner.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val PolyMindLightColorScheme = lightColorScheme(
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

    outline = PolyMindBorder,

    error = PolyMindError,
    onError = PolyMindSurface
)

private val PolyMindDarkColorScheme = darkColorScheme(
    primary = PolyMindOrange,
    onPrimary = PolyMindSurface,

    secondary = PolyMindOrangeLight,
    onSecondary = PolyMindDarkBackground,

    tertiary = PolyMindGreen,
    onTertiary = PolyMindSurface,

    background = PolyMindDarkBackground,
    onBackground = PolyMindDarkTextPrimary,

    surface = PolyMindDarkSurface,
    onSurface = PolyMindDarkTextPrimary,

    surfaceVariant = PolyMindDarkSurfaceVariant,
    onSurfaceVariant = PolyMindDarkTextSecondary,

    outline = PolyMindDarkBorder,

    error = PolyMindError,
    onError = PolyMindSurface
)

@Composable
fun PolyMindTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme =
        if (darkTheme) {
            PolyMindDarkColorScheme
        } else {
            PolyMindLightColorScheme
        }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
package com.example.profilediscovery.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable



private val LightColors = lightColorScheme(
    primary = PrimaryBlue,
    onPrimary = BackgroundWhite,
    primaryContainer = PrimaryBlueLight,

    background = BackgroundWhite,
    onBackground = TextBlack,

    surface = SurfaceLight,
    onSurface = TextBlack,

    error = ErrorRed
)

private val DarkColors = darkColorScheme(
    primary = PrimaryBlueLight,
    onPrimary = TextBlack,
    primaryContainer = PrimaryBlueDark,

    background = BackgroundDark,
    onBackground = TextWhite,

    surface = SurfaceDark,
    onSurface = TextWhite,

    error = ErrorRed
)

@Composable
fun ProfileDiscoveryTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {

    val colorScheme = if (darkTheme) {
        DarkColors
    } else {
        LightColors
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        content = content
    )
}
package com.jcoding.kwatch.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorPalette = darkColorScheme(
    primary = PrimaryBlueAccent,
    primaryContainer = PrimarySoft,
    secondary = SecondaryGreen,
    secondaryContainer = SecondaryOrange,
    onError = SecondaryRed,
    background = PrimaryDark,
    onSurface = TextColorGrey
)

private val LightColorPalette = lightColorScheme(
    primary = PrimaryBlueAccent,
    primaryContainer = PrimarySoft,
    secondary = SecondaryGreen,
    secondaryContainer = SecondaryOrange,
    onError = SecondaryRed,
    background = PrimaryDark,
    onSurface = TextColorGrey,
//    surface = Color.White,
//    onPrimary = Color.White,
//    onSecondary = Color.Black,
    onBackground = Color.White,
    onPrimaryContainer = Color.White,

    )

@Composable
fun KWatchTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = LightColorPalette


    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        shapes = Shapes,
    ) {
        content()
    }
}

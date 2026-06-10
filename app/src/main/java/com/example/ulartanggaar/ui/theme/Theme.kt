package com.example.ulartanggaar.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = HeritageGold,
    onPrimary = HeritageInk,
    primaryContainer = Color(0xFF31594F),
    onPrimaryContainer = Color(0xFFFFE7B3),
    secondary = HeritageTeal,
    onSecondary = HeritageNight,
    secondaryContainer = Color(0xFF174D48),
    onSecondaryContainer = Color(0xFFC7F4EA),
    tertiary = HeritageCoral,
    onTertiary = Color.White,
    background = HeritageNight,
    onBackground = Color(0xFFEAF3EF),
    surface = HeritageNightSurface,
    onSurface = Color(0xFFEAF3EF),
    surfaceVariant = Color(0xFF213632),
    onSurfaceVariant = Color(0xFFC7D5CF),
    outline = Color(0xFF88A098),
    error = ErrorRed
)

private val LightColorScheme = lightColorScheme(
    primary = HeritageGreen,
    onPrimary = Color.White,
    primaryContainer = HeritageMint,
    onPrimaryContainer = HeritageGreenDark,
    secondary = HeritageGold,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFE8BB),
    onSecondaryContainer = Color(0xFF5B3A00),
    tertiary = HeritageCoral,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFFDAD5),
    onTertiaryContainer = Color(0xFF6F160F),
    background = HeritageCream,
    onBackground = HeritageInk,
    surface = Color(0xFFFFFCF6),
    onSurface = HeritageInk,
    surfaceVariant = HeritageSand,
    onSurfaceVariant = Color(0xFF596B65),
    outline = Color(0xFF80918B),
    error = ErrorRed
)

@Composable
fun UlarTanggaARTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        val window = (view.context as Activity).window
        WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = !darkTheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

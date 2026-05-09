package com.example.lapauapp.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary          = Green40,
    onPrimary        = Neutral99,
    primaryContainer = Green90,
    secondary        = Orange40,
    onSecondary      = Neutral99,
    background       = Neutral99,
    surface          = Neutral99,
    onBackground     = Neutral10,
    onSurface        = Neutral10,
)

private val DarkColorScheme = darkColorScheme(
    primary          = Green80,
    onPrimary        = Green10,
    primaryContainer = Green30,
    secondary        = Orange80,
    onSecondary      = Orange10,
    background       = Neutral10,
    surface          = Neutral10,
    onBackground     = Neutral90,
    onSurface        = Neutral90,
)

@Composable
fun LapauAppTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography  = Typography,
        content     = content
    )
}
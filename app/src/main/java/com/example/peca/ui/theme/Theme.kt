package com.example.peca.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColors = lightColorScheme(
    primary = PecaTeal,
    onPrimary = Color.White,
    secondary = PecaGreen,
    onSecondary = LightText,
    background = LightBackground,
    onBackground = LightText,
    surface = LightSurface,
    onSurface = LightText,
    surfaceVariant = Color(0xFFF5F9FA),
    onSurfaceVariant = Color(0xFF4A6368),
    outline = Color(0xFFB8CDD2),
    outlineVariant = Color(0xFFD5E3E7)
)

private val DarkColors = darkColorScheme(
    primary = PecaTealLight,
    onPrimary = DarkBackground,
    secondary = PecaGreenDark,
    onSecondary = DarkBackground,
    background = DarkBackground,
    onBackground = DarkText,
    surface = DarkSurface,
    onSurface = DarkText,
    surfaceVariant = Color(0xFF1E353A),
    onSurfaceVariant = Color(0xFFA8C5CC),
    outline = Color(0xFF3A5A61),
    outlineVariant = Color(0xFF264046)
)

@Composable
fun PecaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            // Status bar color is handled by enableEdgeToEdge() in MainActivity.
            // We only set icon appearance based on the app's darkTheme preference.
            WindowCompat.getInsetsController(window, view)
                .isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
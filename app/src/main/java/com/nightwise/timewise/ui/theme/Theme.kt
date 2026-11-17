package com.nightwise.timewise.ui.theme

import android.app.Activity
import android.graphics.drawable.ColorDrawable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

@Composable
fun TimeWiseTheme(
    darkTheme: Boolean = false,
    absoluteDark: Boolean = false,
    content: @Composable () -> Unit
) {
    // Set before any token is read below, so both the scheme and the screens use this mode.
    PaletteMode.isDark = darkTheme
    PaletteMode.isAbsolute = darkTheme && absoluteDark

    val scheme = remember(darkTheme, absoluteDark) {
        val colors = if (darkTheme) darkColorScheme() else lightColorScheme()
        colors.copy(
            primary = Forest,
            onPrimary = CardWhite,
            primaryContainer = Mint,
            onPrimaryContainer = ForestText,
            secondary = Purple,
            onSecondary = CardWhite,
            background = Cream,
            onBackground = Ink,
            surface = CardWhite,
            onSurface = Ink,
            surfaceVariant = StepperBg,
            onSurfaceVariant = Slate,
            outline = CardBorder,
            error = Red
        )
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            // Matches the window colour behind Compose, so the app does not flash cream in dark mode.
            window.setBackgroundDrawable(ColorDrawable(if (darkTheme) 0xFF000000.toInt() else 0xFFFAF7F0.toInt()))
            // Status and navigation bar icons must stay readable on the chosen background.
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = scheme,
        typography = Typography,
        content = content
    )
}

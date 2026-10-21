package com.example.codemaster.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Dark theme for the CodeMaster programming app.
private val DarkColorScheme = darkColorScheme(
    primary = CodeBlue,
    onPrimary = CodeOnBlue,
    secondary = CodeSuccess,
    onSecondary = CodeDark,
    tertiary = CodeBlue,
    background = CodeDark,
    onBackground = CodeWhite,
    surface = CodeSurface,
    onSurface = CodeWhite,
    surfaceVariant = CodeSurfaceVariant,
    onSurfaceVariant = CodeMuted,
    primaryContainer = CodeSurfaceVariant,
    onPrimaryContainer = CodeWhite,
    secondaryContainer = Color(0xFF34435B),
    onSecondaryContainer = CodeWhite,
    error = CodeError,
    onError = CodeDark,
    errorContainer = Color(0xFF512B35),
    onErrorContainer = Color(0xFFFFDAD9)
)

// Light theme for users who prefer a light appearance.
private val LightColorScheme = lightColorScheme(
    primary = CodeBlueDark,
    onPrimary = Color.White,
    secondary = CodeSuccess,
    onSecondary = CodeDark,
    tertiary = CodeBlueDark,
    background = CodeLightBackground,
    onBackground = CodeLightText,
    surface = CodeLightSurface,
    onSurface = CodeLightText,
    surfaceVariant = CodeLightSurfaceVariant,
    onSurfaceVariant = CodeLightMuted,
    primaryContainer = Color(0xFFDCE4FF),
    onPrimaryContainer = Color(0xFF17264A),
    secondaryContainer = Color(0xFFD8F5DF),
    onSecondaryContainer = Color(0xFF163D25),
    error = Color(0xFFBA1A1A),
    onError = Color.White,
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002)
)

/**
 * Applies the shared CodeMaster colours and typography.
 *
 * Follows the device's dark or light setting by default.
 * Dynamic colours are disabled to preserve the app's design.
 */
@Composable
fun CodeMasterTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    // Use CodeMaster's own palette rather than system-generated colours.
    val colorScheme = if (dynamicColor) {
        // Dynamic colours are intentionally not applied.
        if (darkTheme) DarkColorScheme else LightColorScheme
    } else {
        if (darkTheme) DarkColorScheme else LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

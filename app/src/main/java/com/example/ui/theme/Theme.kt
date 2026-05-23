package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = TechEmerald,
    secondary = TechBlue,
    tertiary = TechAmber,
    background = Slate900,
    surface = Slate800,
    onPrimary = Slate900,
    onSecondary = Slate100,
    onTertiary = Slate900,
    onBackground = Slate100,
    onSurface = Slate100,
    surfaceVariant = Slate700,
    onSurfaceVariant = Slate100
)

private val LightColorScheme = lightColorScheme(
    primary = TechEmerald,
    secondary = TechBlue,
    tertiary = TechAmber,
    background = CoolSlate50,
    surface = CoolSlate100,
    onPrimary = CoolSlate50,
    onSecondary = CoolSlate800,
    onTertiary = CoolSlate800,
    onBackground = CoolSlate800,
    onSurface = CoolSlate800,
    surfaceVariant = CoolSlate300,
    onSurfaceVariant = CoolSlate800
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Forcing our custom theme
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

package com.example.todoapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val ModernColorScheme = lightColorScheme(
    primary = RosePinkPrimary,
    secondary = RosePinkSecondary,
    tertiary = RosePinkTertiary,
    background = RosePinkBackground,
    surface = RosePinkSurface,
    onPrimary = RosePinkOnPrimary,
    onSecondary = RosePinkOnSurface,
    onBackground = RosePinkOnBackground,
    onSurface = RosePinkOnSurface,
    surfaceVariant = RosePinkSurfaceVariant,
    outline = RosePinkOutline
)

@Composable
fun TodoAppTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ModernColorScheme,
        typography = Typography,
        content = content
    )
}
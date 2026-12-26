package com.example.booknest.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Scheme = lightColorScheme(
    primary = Olive,
    onPrimary = Color.White,
    primaryContainer = OliveLight,
    onPrimaryContainer = Olive,
    secondaryContainer = OliveLight,
    onSecondaryContainer = Olive,
    background = Cream,
    onBackground = Ink,
    surface = Cream,
    onSurface = Ink,
    surfaceVariant = CardGray,
    onSurfaceVariant = Muted,
    outline = Line,
    outlineVariant = Line,
    error = Terracotta,
    errorContainer = Blush,
    onErrorContainer = Terracotta
)

@Composable
fun BookNestTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = Scheme,
        typography = Typography,
        content = content
    )
}
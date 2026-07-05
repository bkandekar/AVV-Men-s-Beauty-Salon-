package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = Gold,
    secondary = Gold,
    tertiary = TextMuted,
    background = BgLight,
    surface = SurfaceLight,
    surfaceVariant = SurfaceVariant,
    onPrimary = TextMain,
    onSecondary = TextMain,
    onTertiary = TextMain,
    onBackground = TextMain,
    onSurface = TextMain,
    onSurfaceVariant = TextSecondary,
    outline = TextMuted,
    outlineVariant = BorderLight
)

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = false, // Force light theme
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  MaterialTheme(
      colorScheme = LightColorScheme, 
      typography = Typography, 
      content = content
  )
}

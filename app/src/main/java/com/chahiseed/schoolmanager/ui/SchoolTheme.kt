package com.chahiseed.schoolmanager.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val SchoolColors = darkColorScheme(
    primary = Color(0xFF4DB6FF),
    secondary = Color(0xFF9CCC65),
    tertiary = Color(0xFFFFB74D),
    background = Color(0xFF08121C),
    surface = Color(0xFF101B27),
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onTertiary = Color.Black,
    onBackground = Color(0xFFEAF2FF),
    onSurface = Color(0xFFEAF2FF)
)

@Composable
fun SchoolTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = SchoolColors, content = content)
}

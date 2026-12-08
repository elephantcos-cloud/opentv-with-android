package com.opentv.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Bg = Color(0xFF0E1116)
val Surface1 = Color(0xFF171C24)
val Surface2 = Color(0xFF212835)
val Accent = Color(0xFF4DA3FF)

private val Scheme = darkColorScheme(
    primary = Accent,
    onPrimary = Color(0xFF00213D),
    background = Bg,
    onBackground = Color(0xFFE8ECF2),
    surface = Surface1,
    onSurface = Color(0xFFE8ECF2),
    surfaceVariant = Surface2,
    onSurfaceVariant = Color(0xFFA9B4C4),
    error = Color(0xFFFF6B6B),
)

@Composable
fun OpenTvTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = Scheme, content = content)
}

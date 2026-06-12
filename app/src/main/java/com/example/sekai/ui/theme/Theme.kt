package com.example.sekai.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val SekaiColorScheme = darkColorScheme(
    primary = SekaiPrimary,
    background = SekaiBackground,
    surface = SekaiSurface,
    surfaceVariant = SekaiSurfaceVariant,
    onBackground = SekaiOnBackground,
    onSurface = SekaiOnBackground,
    onSurfaceVariant = SekaiOnSurfaceVariant,
)

/** Sekai is dark-only to match the reference design. */
@Composable
fun SekaiTheme(
    @Suppress("UNUSED_PARAMETER") darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = SekaiColorScheme,
        typography = SekaiTypography,
        content = content,
    )
}

package com.example.elpanteon.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = VerdeYggdrasil,
    onPrimary = NegroPanteon,

    primaryContainer = VerdeOscuroPanteon,
    onPrimaryContainer = NegroPanteon,

    secondary = MarronPanteon,
    onSecondary = BlancoPanteon,

    background = NegroPanteon,
    onBackground = BlancoPanteon,

    surface = GrisOscuroPanteon,
    surfaceContainer = GrisOscuroPanteon,
    onSurface = BlancoPanteon,


    // COLORES DE ERROR
    error = ErrorOscuroPanteon,
    onError = OnErrorOscuroPanteon,
    errorContainer = ErrorContainerOscuroPanteon,
    onErrorContainer = OnErrorContainerOscuroPanteon
)

private val LightColorScheme = lightColorScheme(
    primary = VerdeYggdrasil,
    onPrimary = BlancoPanteon,

    primaryContainer = VerdeOscuroPanteon,
    onPrimaryContainer = BlancoPanteon,

    secondary = MarronPanteon,
    onSecondary = BlancoPanteon,

    background = BlancoPanteon,
    onBackground = NegroPanteon,

    surface = BlancoPanteon,
    surfaceContainer = BlancoPanteon,
    onSurface = GrisOscuroPanteon,

    // COLORES DE ERROR
    error = ErrorClaroPanteon,
    onError = OnErrorClaroPanteon,
    errorContainer = ErrorContainerClaroPanteon,
    onErrorContainer = OnErrorContainerClaroPanteon
)

@Composable
fun ElPanteonTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = TipografiaPanteon,
        content = content
    )
}
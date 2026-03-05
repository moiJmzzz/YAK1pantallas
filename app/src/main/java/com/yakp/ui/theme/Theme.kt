package com.yakp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

// Esquema de colores claro
private val EsquemaDeColores = lightColorScheme(
    primary = VerdePrimario,
    onPrimary = TextoClaro,
    primaryContainer = VerdeClaro,
    onPrimaryContainer = TextoOscuro,
    secondary = VerdeOscuro,
    onSecondary = TextoClaro,
    background = Blanco,
    onBackground = TextoOscuro,
    surface = Blanco,
    onSurface = TextoOscuro,
    surfaceVariant = GrisClaro,
    onSurfaceVariant = TextoOscuro
)

@Composable
fun YakPTheme(contenido: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = EsquemaDeColores,
        content = contenido
    )
}

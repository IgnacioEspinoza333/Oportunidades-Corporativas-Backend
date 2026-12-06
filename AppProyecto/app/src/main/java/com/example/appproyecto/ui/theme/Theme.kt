package com.example.appproyecto.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider

private val EsquemaClaro = lightColorScheme(
    primary = Azul40,
    onPrimary = Blanco,
    primaryContainer = Azul90,
    onPrimaryContainer = Azul10,
    secondary = Gris40,
    onSecondary = Blanco,
    secondaryContainer = Gris90,
    onSecondaryContainer = Gris10,
    tertiary = Turquesa40,
    onTertiary = Blanco,
    tertiaryContainer = Turquesa90,
    onTertiaryContainer = Turquesa10,
    error = Rojo40,
    onError = Blanco,
    errorContainer = Rojo90,
    onErrorContainer = Rojo10,
    background = Neutro99,
    onBackground = Neutro10,
    surface = Neutro99,
    onSurface = Neutro10,
    surfaceVariant = NeutroVar90,
    onSurfaceVariant = NeutroVar30,
    outline = NeutroVar50,
    outlineVariant = NeutroVar80,
    surfaceContainerLowest = SuperficieClara0,
    surfaceContainerLow = SuperficieClara1,
    surfaceContainer = SuperficieClara2,
    surfaceContainerHigh = SuperficieClara3,
    surfaceContainerHighest = SuperficieClara4
)

private val EsquemaOscuro = darkColorScheme(
    primary = Azul80,
    onPrimary = Azul20,
    primaryContainer = Azul30,
    onPrimaryContainer = Azul90,
    secondary = Gris80,
    onSecondary = Gris30,
    secondaryContainer = Gris30,
    onSecondaryContainer = Gris90,
    tertiary = Turquesa80,
    onTertiary = Turquesa30,
    tertiaryContainer = Turquesa30,
    onTertiaryContainer = Turquesa90,
    error = Rojo80,
    onError = Rojo10,
    errorContainer = Rojo40,
    onErrorContainer = Rojo90,
    background = Neutro10,
    onBackground = Neutro90,
    surface = Neutro10,
    onSurface = Neutro90,
    surfaceVariant = NeutroVar30,
    onSurfaceVariant = NeutroVar80,
    outline = NeutroVar60,
    outlineVariant = NeutroVar30,
    surfaceContainerLowest = SuperficieOscura0,
    surfaceContainerLow = SuperficieOscura1,
    surfaceContainer = SuperficieOscura2,
    surfaceContainerHigh = SuperficieOscura3,
    surfaceContainerHighest = SuperficieOscura4
)

/**
 * Tema de la app. No usa "color dinámico" del sistema a propósito: así los colores de marca y los
 * semánticos (estados, éxito, advertencia) se ven igual en todos los teléfonos.
 *
 * Además fija el texto base en 14sp (bodyMedium): todo Text sin estilo propio se ve del mismo
 * tamaño. Los botones, barras, chips y etiquetas siguen usando su propio estilo.
 */
@Composable
fun AppProyectoTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalColoresApp provides (if (darkTheme) ColoresAppOscuro else ColoresAppClaro)
    ) {
        MaterialTheme(
            colorScheme = if (darkTheme) EsquemaOscuro else EsquemaClaro,
            typography = Typography,
            shapes = Formas
        ) {
            ProvideTextStyle(value = MaterialTheme.typography.bodyMedium, content = content)
        }
    }
}
package com.example.appproyecto.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/**
 * Radios de esquina de toda la app. Los componentes de Material los toman solos:
 *  - extraSmall / small (8dp): campos de texto, chips e insignias
 *  - medium (12dp): tarjetas
 *  - large (16dp): botón flotante
 *  - extraLarge (24dp): diálogos
 */
val Formas = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(24.dp)
)
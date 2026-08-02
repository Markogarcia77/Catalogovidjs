package com.example.act1parcial3.model

/**
 * Project: Act1Parcial3
 * From: com.example.act1parcial3.ui.components
 * Created by: Enrique y Marco
 * On: 14/7/2026
 * All rights reserved: 2026
 */

import androidx.annotation.DrawableRes

data class Videojuego(
    val id: Int,
    val nombre: String,
    val genero: String,
    val plataforma: String,
    val precio: String,
    @DrawableRes val imagen: Int,
    val desarrollador: String,
    val lanzamiento: Int
)

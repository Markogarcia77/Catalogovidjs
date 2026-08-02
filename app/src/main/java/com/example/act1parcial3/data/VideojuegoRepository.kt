package com.example.act1parcial3.data

/**
 * Project: Act1Parcial3
 * From: com.example.act1parcial3.ui.components
 * Created by: Enrique y Marco
 * On: 14/7/2026
 * All rights reserved: 2026
 */

import com.example.act1parcial3.R
import com.example.act1parcial3.model.Videojuego

object VideojuegoRepository {
    val listaVideojuegos = listOf(
        Videojuego(
            1, "Left 4 Dead 2", "Acción/Zombis", "PC/Xbox 360", "$199.00 MXN", 
            R.drawable.left_4_dead_2, "Valve", 2009
        ),
        Videojuego(
            2, "Cyberpunk 2077", "RPG/Acción", "PS5/PC/Xbox", "$1,199.00 MXN", 
            R.drawable.cyberpunk_2077, "CD Projekt Red", 2020
        ),
        Videojuego(
            3, "GTA V", "Acción/Aventura", "PS5/PC/Xbox", "$599.00 MXN", 
            R.drawable.gta_5, "Rockstar Games", 2013
        ),
        Videojuego(
            4, "Pragmata", "Aventura/Sci-Fi", "PS5/PC/Xbox", "$1,199.00 MXN", 
            R.drawable.pragmata_cover, "Capcom", 2025
        ),
        Videojuego(
            5, "The Last of Us", "Acción/Aventura", "PS5/PC", "$999.00 MXN", 
            R.drawable.the_last_of_us, "Naughty Dog", 2013
        ),
        Videojuego(
            6, "Fortnite", "Battle Royale", "Múltiple", "Gratis", 
            R.drawable.fortnite, "Epic Games", 2017
        )
    )
}

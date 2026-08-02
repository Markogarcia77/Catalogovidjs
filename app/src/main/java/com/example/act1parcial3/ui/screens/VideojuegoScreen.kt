package com.example.act1parcial3.ui.screens

/**
 * Project: Act1Parcial3
 * From: com.example.act1parcial3.ui.components
 * Created by: Enrique y Marco
 * On: 14/7/2026
 * All rights reserved: 2026
 */

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.act1parcial3.data.VideojuegoRepository
import com.example.act1parcial3.ui.components.VideojuegoCard
import com.example.act1parcial3.ui.theme.Act1Parcial3Theme


@Composable
fun VideojuegoScreen(modifier: Modifier = Modifier) {
    val videojuegos = VideojuegoRepository.listaVideojuegos
    
    Column(modifier = modifier.fillMaxSize()) {

        Text(
            text = "Catálogo de Videojuegos",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(16.dp)
                .align(Alignment.CenterHorizontally)
        )


        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            items(videojuegos) { videojuego ->
                VideojuegoCard(videojuego = videojuego)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun VideojuegoScreenPreview() {
    Act1Parcial3Theme {
        VideojuegoScreen()
    }
}

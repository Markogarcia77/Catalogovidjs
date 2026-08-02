package com.example.act1parcial3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.act1parcial3.ui.screens.VideojuegoScreen
import com.example.act1parcial3.ui.theme.Act1Parcial3Theme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Act1Parcial3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    VideojuegoScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

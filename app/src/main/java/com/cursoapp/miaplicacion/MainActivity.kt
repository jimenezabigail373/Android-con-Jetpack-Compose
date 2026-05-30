package com.cursoapp.miaplicacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.cursoapp.miaplicacion.ui.theme.MiAplicacionTheme
import com.cursoapp.miaplicacion.ui.screens.MainScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MiAplicacionTheme {
                MainScreen()
            }
        }
    }
}
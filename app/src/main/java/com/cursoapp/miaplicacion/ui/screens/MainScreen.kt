package com.cursoapp.miaplicacion.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.cursoapp.miaplicacion.ui.components.BottomNavigationBar
import com.cursoapp.miaplicacion.ui.components.Material3AlertDialog
import com.cursoapp.miaplicacion.ui.components.Material3TopBar
import com.cursoapp.miaplicacion.ui.components.MaterialDogCard

@Composable
fun MainScreen() {
    var showDialog by remember { mutableStateOf(false) }
    var selectedItemIndex by remember { mutableStateOf(0) }

    if (showDialog) {
        Material3AlertDialog(
            onDismiss = { showDialog = false }
        )
    }

    Scaffold(
        topBar = { Material3TopBar() },
        bottomBar = {
            BottomNavigationBar(
                onItemSelected = { actualIndex ->
                    selectedItemIndex = actualIndex
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showDialog = true }) {
                Icon(Icons.Filled.Add, contentDescription = null)
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            when (selectedItemIndex) {
                0 -> MaterialDogCard()
                1 -> Text("Favorites screen")
                2 -> Text("Notifications screen")
                3 -> SettingsScreen()
            }
        }
    }
}
package com.cursoapp.miaplicacion.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

@Composable
fun Material3BottomBar() {
    BottomAppBar(
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary
    ) {
        IconButton(onClick = { }) {
            Icon(Icons.Filled.Favorite, contentDescription = null)
        }
        IconButton(onClick = { }) {
            Icon(Icons.Filled.Create, contentDescription = null)
        }
        IconButton(onClick = { }) {
            Icon(Icons.Filled.Check, contentDescription = null)
        }
    }
}
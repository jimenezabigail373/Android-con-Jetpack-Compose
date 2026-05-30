package com.cursoapp.miaplicacion.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen() {
    var username by remember { mutableStateOf("") }
    var composeSelected by remember { mutableStateOf(false) }
    var xmlSelected by remember { mutableStateOf(false) }
    var composeSkills by remember { mutableFloatStateOf(1f) }
    var darkModeEnabled by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ) {
        // TextField
        TextField(
            value = username,
            onValueChange = { newValue -> username = newValue },
            label = { Text("Add your name here") },
            placeholder = { Text("Username") },
            isError = username.isEmpty(),
            modifier = Modifier.fillMaxWidth()
        )
        Text("Your username is: $username")

        Spacer(modifier = Modifier.height(30.dp))

        // FilterChips
        Row {
            FilterChip(
                selected = composeSelected,
                onClick = { composeSelected = !composeSelected },
                label = { Text("Compose") },
                leadingIcon = {
                    AnimatedVisibility(visible = composeSelected) {
                        Icon(
                            imageVector = Icons.Filled.Check,
                            contentDescription = null
                        )
                    }
                }
            )

            Spacer(modifier = Modifier.width(15.dp))

            FilterChip(
                selected = xmlSelected,
                onClick = { xmlSelected = !xmlSelected },
                label = { Text("XML") },
                leadingIcon = {
                    AnimatedVisibility(visible = xmlSelected) {
                        Icon(
                            imageVector = Icons.Filled.Check,
                            contentDescription = null
                        )
                    }
                }
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        // Slider
        Text("Compose Skills: ${composeSkills.toInt()}")
        Slider(
            value = composeSkills,
            onValueChange = { newValue -> composeSkills = newValue },
            steps = 4,
            valueRange = 1f..5f,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(30.dp))

        // Switch
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Dark Mode Enabled: $darkModeEnabled")
            Spacer(modifier = Modifier.width(15.dp))
            Switch(
                checked = darkModeEnabled,
                onCheckedChange = { newValue -> darkModeEnabled = newValue },
                thumbContent = {
                    AnimatedVisibility(visible = darkModeEnabled) {
                        Icon(
                            imageVector = Icons.Filled.DarkMode,
                            contentDescription = null
                        )
                    }
                }
            )
        }
    }
}
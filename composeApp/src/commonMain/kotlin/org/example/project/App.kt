package org.example.project

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.navigator.CurrentScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App() {
    MaterialTheme {
        Navigator(WelcomeScreen()) { navigator ->
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text("Empleo", color = Color.White) },
                        colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF1C2751)),
                        actions = {
                            TextButton(onClick = { navigator.push(WelcomeScreen()) }) { Text("Inicio", color = Color.White) }
                            TextButton(onClick = { navigator.push(InscripcionScreen()) }) { Text("Inscripción", color = Color.White) }
                            TextButton(onClick = { navigator.push(SolicitudesScreen()) }) { Text("Solicitudes", color = Color.White) }
                            TextButton(onClick = { navigator.push(AyudaScreen()) }) { Text("Ayuda", color = Color.White) }
                        }
                    )
                }
            ) { padding ->
                Box(modifier = Modifier.padding(padding)) { CurrentScreen() }
            }
        }
    }
}
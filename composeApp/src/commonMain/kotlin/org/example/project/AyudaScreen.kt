package org.example.project

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.core.screen.Screen
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.unit.dp

class AyudaScreen : Screen {
    @Composable
    override fun Content() {
        val uriHandler = LocalUriHandler.current
        Column(Modifier.padding(16.dp)) {
            Text("Esta aplicación busca facilitarte la búsqueda de trabajo... [Copia el texto del examen]")
            Button(onClick = { uriHandler.openUri("https://www.sepe.es") }) {
                Text("Ir al SEPE")
            }
        }
    }
}
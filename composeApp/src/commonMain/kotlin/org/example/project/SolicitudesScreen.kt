package org.example.project

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import androidx.compose.foundation.clickable
import androidx.compose.ui.graphics.Color

class SolicitudesScreen : Screen {
    @Composable
    override fun Content() {
        var filtro by remember { mutableStateOf("") }
        var textoFiltro by remember { mutableStateOf("") }
        var personaDetalle by remember { mutableStateOf<Persona?>(null) }

        val listaFiltrada = DataStore.inscritos.filter { it.nombre.contains(filtro, ignoreCase = true) }

        Column(Modifier.padding(16.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = textoFiltro, onValueChange = { textoFiltro = it }, label = { Text("Filtrar por nombre") }, modifier = Modifier.weight(1f))
                Button(onClick = { filtro = textoFiltro }) { Text("Filtrar") }
                Button(onClick = { filtro = ""; textoFiltro = "" }) { Text("X") }
            }

            LazyColumn {
                items(listaFiltrada) { p ->
                    ListItem(
                        headlineContent = { Text(p.nombre) },
                        trailingContent = {
                            IconButton(onClick = { DataStore.inscritos.remove(p) }) {
                                Text("X", color = Color.Red) // Solución rápida al error de iconos
                            }
                        },
                        modifier = Modifier.clickable { personaDetalle = p }
                    )
                }
            }

            // "Detalle" como un Dialog simple
            personaDetalle?.let { p ->
                AlertDialog(
                    onDismissRequest = { personaDetalle = null },
                    confirmButton = { Button(onClick = { personaDetalle = null }) { Text("Cerrar") } },
                    title = { Text(p.nombre) },
                    text = { Text("DNI: ${p.dni}\nEdad: ${p.edad}\nEmail: ${p.email}\nHabilidades: ${p.habilidades}") }
                )
            }
        }
    }
}
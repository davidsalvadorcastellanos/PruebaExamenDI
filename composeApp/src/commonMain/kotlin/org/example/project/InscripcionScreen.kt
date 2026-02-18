package org.example.project

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen

class InscripcionScreen : Screen {
    @Composable
    override fun Content() {
        var nombre by remember { mutableStateOf("") }
        var dni by remember { mutableStateOf("") }
        var edad by remember { mutableStateOf("18") }
        var sexo by remember { mutableStateOf("Masculino") }
        var direccion by remember { mutableStateOf("") }
        var email by remember { mutableStateOf("") }
        var telefono by remember { mutableStateOf("") }
        var habilidades by remember { mutableStateOf("") }

        var expEdad by remember { mutableStateOf(false) }
        var expSexo by remember { mutableStateOf(false) }

        Column(Modifier.padding(16.dp).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre y Apellidos") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = dni, onValueChange = { dni = it }, label = { Text("DNI") }, modifier = Modifier.fillMaxWidth())

            // Edad Dropdown
            Box {
                OutlinedButton(onClick = { expEdad = true }, modifier = Modifier.fillMaxWidth()) { Text("Edad: $edad") }
                DropdownMenu(expanded = expEdad, onDismissRequest = { expEdad = false }) {
                    (18..67).forEach { e -> DropdownMenuItem(text = { Text(e.toString()) }, onClick = { edad = e.toString(); expEdad = false }) }
                }
            }

            // Sexo Dropdown
            Box {
                OutlinedButton(onClick = { expSexo = true }, modifier = Modifier.fillMaxWidth()) { Text("Sexo: $sexo") }
                DropdownMenu(expanded = expSexo, onDismissRequest = { expSexo = false }) {
                    listOf("Masculino", "Femenino", "Otro", "No desea compartirlo").forEach { s ->
                        DropdownMenuItem(text = { Text(s) }, onClick = { sexo = s; expSexo = false })
                    }
                }
            }

            OutlinedTextField(value = direccion, onValueChange = { direccion = it }, label = { Text("Dirección") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = telefono, onValueChange = { telefono = it }, label = { Text("Teléfono") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = habilidades, onValueChange = { habilidades = it }, label = { Text("Habilidades") }, modifier = Modifier.fillMaxWidth(), minLines = 3)

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(onClick = { nombre=""; dni=""; email=""; habilidades="" }) { Text("Borrar") }
                Button(onClick = {
                    DataStore.inscritos.add(Persona(nombre, dni, edad, sexo, direccion, email, telefono, habilidades))
                    nombre=""; dni=""; email=""
                }) { Text("Guardar") }
            }
        }
    }
}
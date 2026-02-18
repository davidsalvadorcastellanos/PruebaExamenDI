package org.example.project

import androidx.compose.runtime.mutableStateListOf

data class Persona(
    val nombre: String, val dni: String, val edad: String,
    val sexo: String, val direccion: String, val email: String,
    val telefono: String, val habilidades: String
)

object DataStore {
    val inscritos = mutableStateListOf<Persona>()
}
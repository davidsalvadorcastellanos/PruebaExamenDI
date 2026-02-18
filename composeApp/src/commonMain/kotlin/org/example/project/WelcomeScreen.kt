package org.example.project

import androidx.compose.runtime.Composable
import cafe.adriel.voyager.core.screen.Screen
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource
import pruebaexamen.composeapp.generated.resources.Res
import pruebaexamen.composeapp.generated.resources.logo

class WelcomeScreen : Screen {
    @Composable
    override fun Content() {
        Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally) {
            androidx.compose.foundation.Image(painterResource(Res.drawable.logo), null, modifier = Modifier.size(200.dp))
            Text("Bienvenido a Empleo", style = MaterialTheme.typography.headlineLarge)
        }
    }
}
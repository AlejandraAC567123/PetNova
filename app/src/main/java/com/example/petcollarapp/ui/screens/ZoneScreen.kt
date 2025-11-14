// file: app/src/main/java/com/example/petcollarapp/ui/screens/ZoneScreen.kt
package com.example.petcollarapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ZoneScreen(navController: NavController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Zonas seguras") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Aquí aparecerán las zonas seguras (próximamente).")
            Spacer(modifier = Modifier.height(8.dp))
            Text("Puedes agregar zonas con nombre, radio y (futuro) selección en el mapa.")
            Spacer(modifier = Modifier.weight(1f))
            Button(onClick = { /* navegar a editor de zona cuando esté listo */ }) {
                Text("Crear nueva zona")
            }
        }
    }
}

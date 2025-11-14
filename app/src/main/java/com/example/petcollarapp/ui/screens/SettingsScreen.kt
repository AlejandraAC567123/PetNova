package com.example.petcollarapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.petcollarapp.data.SessionManager

@Composable
fun SettingsScreen(
    navController: NavController,
    session: SessionManager
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Ajustes",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(onClick = {
                // 🔹 Limpia la sesión
                session.clearLogin()

                // 🔹 Usa el navController principal
                navController.navigate("welcome") {
                    popUpTo(0) { inclusive = true } // Limpia todo el stack de pantallas
                }
            }) {
                Text("Cerrar sesión")
            }
        }
    }
}

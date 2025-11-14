package com.example.petcollarapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController // ✅ usa NavHostController para navegación estable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CollarScreen(navController: NavHostController) {
    var soundEnabled by remember { mutableStateOf(true) }
    var vibrationEnabled by remember { mutableStateOf(false) }
    var volumeLevel by remember { mutableStateOf(50f) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Configuración del Collar") }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(
                text = "Opciones principales",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Sonido activado")
                Switch(
                    checked = soundEnabled,
                    onCheckedChange = { soundEnabled = it }
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Vibración activada")
                Switch(
                    checked = vibrationEnabled,
                    onCheckedChange = { vibrationEnabled = it }
                )
            }

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Nivel de volumen: ${volumeLevel.toInt()}%")
                Slider(
                    value = volumeLevel,
                    onValueChange = { volumeLevel = it },
                    valueRange = 0f..100f
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = { /* Aquí luego se sincronizará con el collar real */ },
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text("Guardar configuración")
            }

            Divider(modifier = Modifier.padding(vertical = 20.dp))

            // 🔔 Nueva sección de control
            Text(
                text = "Controles adicionales",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )

            // ✅ Corrección: rutas simples (no deep links)
            Button(
                onClick = { navController.navigate("alarms") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("⏰ Programar alarmas")
            }

            Button(
                onClick = { navController.navigate("zones") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("📍 Designar áreas seguras")
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Nota: Estas opciones aún no están vinculadas al collar físico.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.outline
            )
        }
    }
}

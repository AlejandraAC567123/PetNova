package com.example.petcollarapp.ui.screens.help

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HelpGuideScreen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Guía: Cómo conectar el collar", style = MaterialTheme.typography.h6)
        Spacer(Modifier.height(8.dp))
        Text("1. Enciende el collar y asegúrate que tiene batería.")
        Text("2. Activa Bluetooth en tu dispositivo.")
        Text("3. En la app, ve a Configuración > Dispositivo y selecciona el collar.")
        Text("4. Si no se conecta, reinicia el collar y reintenta.")
        Spacer(Modifier.height(16.dp))
        Text("Consejos:", style = MaterialTheme.typography.subtitle1)
        Text("- Mantén el collar cerca durante el emparejamiento.")
        Text("- Revisa permisos de ubicación si Android lo solicita para Bluetooth LE.")
    }
}

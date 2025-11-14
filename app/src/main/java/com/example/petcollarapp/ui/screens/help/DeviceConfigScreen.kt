package com.example.petcollarapp.ui.screens.help

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.petcollarapp.bluetooth.BluetoothManager

@Composable
fun DeviceConfigScreen( bluetoothManager: BluetoothManager) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Configuración del dispositivo", style = MaterialTheme.typography.h6)
        Spacer(Modifier.height(8.dp))
        Button(onClick = { bluetoothManager.enable() }) {
            Text("Activar Bluetooth")
        }
        Spacer(Modifier.height(8.dp))
        Text("Estado: ${if (bluetoothManager.isEnabled()) "ON" else "OFF"}")
    }
}

package com.example.petcollarapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.petcollarapp.data.PetDao
import com.example.petcollarapp.ui.viewmodels.CollarViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(petDao: PetDao, viewModel: CollarViewModel = androidx.lifecycle.viewmodel.compose.viewModel()) {
    val isConnected by viewModel.isConnected.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Inicio") })
        }
    ) { padding ->
        Surface(
            color = MaterialTheme.colorScheme.background,
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Text(
                    text = "Estado del Collar",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isConnected) MaterialTheme.colorScheme.primaryContainer
                        else MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(if (isConnected) "📶 Collar conectado" else "❌ Collar desconectado")
                        Text("Actualización en tiempo real (simulada)")
                        Button(onClick = { viewModel.toggleConnection() }) {
                            Text(if (isConnected) "Desconectar" else "Conectar")
                        }
                    }
                }
            }
        }
    }
}

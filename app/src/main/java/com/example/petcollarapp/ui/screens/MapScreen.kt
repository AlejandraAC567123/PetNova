package com.example.petcollarapp.ui.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.google.maps.android.compose.*
import com.example.petcollarapp.simulation.CollarSimulator
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun MapScreen(navController: NavController) {
    val scope = rememberCoroutineScope()
    val location by CollarSimulator.location.collectAsState()
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(LatLng(location.first, location.second), 16f)
    }

    LaunchedEffect(Unit) {
        // Actualiza la ubicación cada 2 segundos
        while (true) {
            CollarSimulator.updateLocation()
            delay(2000)
        }
    }

    GoogleMap(
        modifier = Modifier.fillMaxSize(),
        cameraPositionState = cameraPositionState
    ) {
        Marker(
            state = MarkerState(LatLng(location.first, location.second)),
            title = "Mi mascota 🐾",
            snippet = "Ubicación actual simulada"
        )
    }
}

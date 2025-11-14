package com.example.petcollarapp.simulation

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.random.Random

object CollarSimulator {

    // Estados simulados
    private val _isConnected = MutableStateFlow(true)
    val isConnected = _isConnected.asStateFlow()

    private val _isAlerting = MutableStateFlow(false)
    val isAlerting = _isAlerting.asStateFlow()

    private val _location = MutableStateFlow(Pair(-12.0464, -77.0428)) // Lima como posición inicial
    val location = _location.asStateFlow()

    suspend fun toggleConnection() {
        _isConnected.value = !_isConnected.value
    }

    suspend fun triggerAlert() {
        _isAlerting.value = true
        delay(3000) // simulamos alerta 3 segundos
        _isAlerting.value = false
    }

    suspend fun updateLocation() {
        // Simula movimiento aleatorio pequeño
        val (lat, lon) = _location.value
        val newLat = lat + Random.nextDouble(-0.0005, 0.0005)
        val newLon = lon + Random.nextDouble(-0.0005, 0.0005)
        _location.value = Pair(newLat, newLon)
    }
}

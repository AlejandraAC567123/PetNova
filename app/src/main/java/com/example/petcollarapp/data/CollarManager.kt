package com.example.petcollarapp.data

import android.bluetooth.BluetoothAdapter
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class CollarManager {

    private val bluetoothAdapter: BluetoothAdapter? = BluetoothAdapter.getDefaultAdapter()
    private val _isConnected = MutableStateFlow(false)
    val isConnected: StateFlow<Boolean> = _isConnected

    // Comprueba si el adapter está disponible y si existe al menos un dispositivo emparejado.
    fun refreshConnectionState() {
        // NOTA: esto es una comprobación simple. Para BLE/connection real debes implementar
        // scanning y conexión específica al MAC o nombre del collar.
        val enabled = bluetoothAdapter?.isEnabled == true
        val paired = bluetoothAdapter?.bondedDevices?.isNotEmpty() ?: false
        _isConnected.value = enabled && paired
    }

    fun connect() {
        // Abre request de activación del bluetooth (la UI debe pedir al usuario permitir)
        bluetoothAdapter?.enable()
        // No podemos forzar emparejamiento desde aquí; el proceso más seguro es guiar al usuario
        _isConnected.value = bluetoothAdapter?.isEnabled == true
    }

    fun disconnect() {
        // No hay API para desconectar programáticamente de todos los dispositivos en todas las versiones.
        // Informamos al UI que ya no hay conexión.
        _isConnected.value = false
    }
}

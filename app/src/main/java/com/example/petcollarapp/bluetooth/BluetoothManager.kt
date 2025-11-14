package com.example.petcollarapp.bluetooth

import android.bluetooth.BluetoothAdapter
import android.content.Context
import android.content.IntentFilter

class BluetoothManager(private val context: Context, private val receiver: BluetoothReceiver) {
    private val adapter: BluetoothAdapter? = BluetoothAdapter.getDefaultAdapter()

    fun register() {
        val filter = IntentFilter().apply {
            addAction(BluetoothAdapter.ACTION_CONNECTION_STATE_CHANGED)
            addAction(BluetoothAdapter.ACTION_STATE_CHANGED)
        }
        context.registerReceiver(receiver, filter)
    }

    fun unregister() {
        try { context.unregisterReceiver(receiver) } catch (e: Exception) { /* ignore*/ }
    }

    fun isEnabled() = adapter?.isEnabled ?: false

    fun enable() = adapter?.enable() ?: false
}

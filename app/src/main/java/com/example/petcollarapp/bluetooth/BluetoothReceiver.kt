package com.example.petcollarapp.bluetooth

import android.bluetooth.BluetoothAdapter
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.petcollarapp.notifications.NotificationHelper
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class BluetoothReceiver(private val notificationHelper: NotificationHelper) : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        if (intent == null) return

        when (intent.action) {
            BluetoothAdapter.ACTION_CONNECTION_STATE_CHANGED -> {
                val state = intent.getIntExtra(BluetoothAdapter.EXTRA_CONNECTION_STATE, -1)
                if (state == BluetoothAdapter.STATE_CONNECTED) {
                    // show visual notification of successful BT connection
                    CoroutineScope(Dispatchers.Main).launch {
                        notificationHelper.notify(
                            9999,
                            "PetNova",
                            "Conexión Bluetooth exitosa con el collar."
                        )
                    }
                }
            }
            BluetoothAdapter.ACTION_STATE_CHANGED -> {
                // optional handling of adapter on/off
            }
        }
    }
}

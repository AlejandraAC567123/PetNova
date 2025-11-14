package com.example.petcollarapp.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationManagerCompat
import com.example.petcollarapp.workers.AlarmWorker

class StopAlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        // Detiene el sonido
        AlarmWorker.stopCurrentSound()

        // Cancela la notificación
        val alarmId = intent?.getLongExtra("alarmId", -1L) ?: -1L
        val nm = NotificationManagerCompat.from(context)
        if (alarmId != -1L) {
            nm.cancel((alarmId % Int.MAX_VALUE).toInt())
        } else {
            nm.cancelAll()
        }
    }
}

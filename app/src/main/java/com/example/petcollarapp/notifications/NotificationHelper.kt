package com.example.petcollarapp.notifications

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.media.RingtoneManager
import android.os.Build
import androidx.core.app.NotificationCompat
import com.example.petcollarapp.R

class NotificationHelper(private val context: Context) {
    companion object {
        const val CHANNEL_ID = "petnova_channel"
        const val CHANNEL_NAME = "PetNova Alerts"
    }

    fun createChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val chan = NotificationChannel(
                CHANNEL_ID,
                CHANNEL_NAME,
                NotificationManager.IMPORTANCE_HIGH
            )
            val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            nm.createNotificationChannel(chan)
        }
    }

    fun buildNotification(title: String, body: String, toneUri: String? = null): android.app.Notification {
        val defaultTone = toneUri ?: RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION).toString()
        return NotificationCompat.Builder(context, CHANNEL_ID)
            .setContentTitle(title)
            .setContentText(body)
            .setSmallIcon(R.drawable.ic_notification) // add this drawable
            .setAutoCancel(true)
            .setSound(android.net.Uri.parse(defaultTone))
            .build()
    }

    fun notify(id: Int, title: String, body: String, toneUri: String? = null) {
        val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        nm.notify(id, buildNotification(title, body, toneUri))
    }
}

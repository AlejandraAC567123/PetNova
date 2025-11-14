package com.example.petcollarapp.workers

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.media.MediaPlayer
import android.net.Uri
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.petcollarapp.R
import com.example.petcollarapp.data.AppDatabase
import com.example.petcollarapp.data.Alarm
import com.example.petcollarapp.receivers.StopAlarmReceiver
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.Calendar

class AlarmWorker(appContext: Context, params: WorkerParameters) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result = withContext(Dispatchers.IO) {
        val alarmId = inputData.getLong("alarmId", -1L)
        if (alarmId == -1L) return@withContext Result.failure()

        val db = AppDatabase.getDatabase(applicationContext)
        val alarm = db.alarmDao().getById(alarmId) ?: return@withContext Result.failure()

        // Mostrar notificación
        showNotification(alarm)

        // Reproducir sonido
        alarm.audioUri?.let { uriString ->
            try {
                val uri = Uri.parse(uriString)
                val mp = MediaPlayer().apply {
                    setDataSource(applicationContext, uri)
                    isLooping = true
                    setOnPreparedListener { it.start() }
                    prepareAsync()
                }
                currentMediaPlayer = mp
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        // Reprogramar si es repetitiva
        if (alarm.repeatDaysMask != 0) {
            rescheduleNext(alarm)
        }

        Result.success()
    }

    private fun showNotification(alarm: Alarm) {
        val channelId = "alarm_channel"
        val nm = applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // Crear canal (solo 1 vez)
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            val ch = NotificationChannel(
                channelId,
                "Alarmas PetNova",
                NotificationManager.IMPORTANCE_HIGH
            )
            nm.createNotificationChannel(ch)
        }

        // Intent para detener la alarma (se envía al receiver)
        val stopIntent = Intent(applicationContext, StopAlarmReceiver::class.java).apply {
            putExtra("alarmId", alarm.id)
        }

        val stopPendingIntent = PendingIntent.getBroadcast(
            applicationContext,
            alarm.id.toInt(),
            stopIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        // La misma acción para tocar la notificación
        val contentPendingIntent = stopPendingIntent

        val notification = NotificationCompat.Builder(applicationContext, channelId)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("⏰ Alarma: ${alarm.name}")
            .setContentText("Sonando... toca para detener")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(contentPendingIntent)
            .addAction(android.R.drawable.ic_menu_close_clear_cancel, "Detener", stopPendingIntent)
            .setOngoing(true)
            .setAutoCancel(true)
            .build()

        // Verifica permiso POST_NOTIFICATIONS
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            val granted = ContextCompat.checkSelfPermission(
                applicationContext,
                android.Manifest.permission.POST_NOTIFICATIONS
            ) == android.content.pm.PackageManager.PERMISSION_GRANTED
            if (!granted) {
                android.util.Log.w("AlarmWorker", "⚠️ No permission for notifications")
                return
            }
        }

        nm.notify((alarm.id % Int.MAX_VALUE).toInt(), notification)
    }

    private fun rescheduleNext(alarm: Alarm) {
        val now = Calendar.getInstance()
        val todayIndex = now.get(Calendar.DAY_OF_WEEK)
        for (i in 1..7) {
            val next = (todayIndex + i - 1) % 7 + 1
            val bit = 1 shl ((next - 1) % 7)
            if ((alarm.repeatDaysMask and bit) != 0) {
                val nextCal = Calendar.getInstance().apply {
                    add(Calendar.DAY_OF_YEAR, i)
                    set(Calendar.HOUR_OF_DAY, alarm.hour)
                    set(Calendar.MINUTE, alarm.minute)
                    set(Calendar.SECOND, 0)
                }
                val delay = nextCal.timeInMillis - Calendar.getInstance().timeInMillis
                val data = androidx.work.workDataOf("alarmId" to alarm.id)
                val req = androidx.work.OneTimeWorkRequestBuilder<AlarmWorker>()
                    .setInputData(data)
                    .setInitialDelay(delay, java.util.concurrent.TimeUnit.MILLISECONDS)
                    .addTag("alarm_${alarm.id}")
                    .build()
                androidx.work.WorkManager.getInstance(applicationContext).enqueue(req)
                break
            }
        }
    }

    companion object {
        private var currentMediaPlayer: MediaPlayer? = null

        fun stopCurrentSound() {
            currentMediaPlayer?.let {
                if (it.isPlaying) it.stop()
                it.release()
            }
            currentMediaPlayer = null
        }
    }
}

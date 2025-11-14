package com.example.petcollarapp.data

import android.content.Context
import androidx.work.*
import com.example.petcollarapp.workers.AlarmWorker
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import java.util.concurrent.TimeUnit
import java.util.Calendar

class AlarmRepository(private val context: Context, private val alarmDao: AlarmDao) {

    fun allAlarmsFlow() = alarmDao.getAllFlow()

    suspend fun insertAndSchedule(alarm: Alarm) : Long {
        val id = alarmDao.insert(alarm)
        scheduleAlarm(context, id, alarm)
        return id
    }

    suspend fun updateAndReschedule(alarm: Alarm) {
        alarmDao.update(alarm)
        cancelScheduledAlarm(context, alarm.id)
        if (alarm.enabled) scheduleAlarm(context, alarm.id, alarm)
    }

    suspend fun deleteAndCancel(alarm: Alarm) {
        alarmDao.delete(alarm)
        cancelScheduledAlarm(context, alarm.id)
    }

    private fun scheduleAlarm(context: Context, alarmId: Long, alarm: Alarm) {
        // build Data
        val data = workDataOf("alarmId" to alarmId)
        // compute delay until next occurrence
        val now = Calendar.getInstance()
        val next = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, alarm.hour)
            set(Calendar.MINUTE, alarm.minute)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        if (next.timeInMillis <= now.timeInMillis) {
            // if today already passed, move to next day (or next repeat)
            next.add(Calendar.DAY_OF_YEAR, 1)
        }

        val initialDelay = next.timeInMillis - now.timeInMillis
        val request = OneTimeWorkRequestBuilder<AlarmWorker>()
            .setInputData(data)
            .setInitialDelay(initialDelay, TimeUnit.MILLISECONDS)
            .addTag("alarm_$alarmId")
            .build()

        WorkManager.getInstance(context).enqueue(request)
    }

    private fun cancelScheduledAlarm(context: Context, alarmId: Long) {
        WorkManager.getInstance(context).cancelAllWorkByTag("alarm_$alarmId")
    }
}

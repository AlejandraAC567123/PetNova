package com.example.petcollarapp.schedulers

import android.content.Context
import androidx.work.*
import java.util.concurrent.TimeUnit

object RoutineScheduler {
    fun scheduleOneTime(context: Context, routineId: Long, delayMillis: Long) {
        val data = Data.Builder().putLong("routineId", routineId).build()
        val work = OneTimeWorkRequestBuilder<androidx.work.CoroutineWorker>()
            .setInitialDelay(delayMillis, TimeUnit.MILLISECONDS)
            .setInputData(data)
            .build()

        WorkManager.getInstance(context).enqueue(work)
    }

    // Alternative: schedule exact with AlarmManager for precise time (depends on API)
}

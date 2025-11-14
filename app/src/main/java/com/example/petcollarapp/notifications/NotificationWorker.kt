package com.example.petcollarapp.notifications

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.petcollarapp.data.repository.RoutineRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class NotificationWorker(
    appContext: Context,
    params: WorkerParameters,
    private val routineRepository: RoutineRepository,
    private val notificationHelper: NotificationHelper
) : CoroutineWorker(appContext, params) {
    override suspend fun doWork(): Result = withContext(Dispatchers.IO) {
        try {
            val routineId = inputData.getLong("routineId", -1L)
            if (routineId == -1L) return@withContext Result.failure()
            val routine = routineRepository.getRoutine(routineId)
            if (routine != null && routine.enabled) {
                notificationHelper.notify(
                    routine.id.toInt(),
                    routine.title,
                    routine.description ?: "Es hora: ${routine.title}",
                    routine.soundUri
                )
            }
            Result.success()
        } catch (e: Exception) {
            Result.failure()
        }
    }
}

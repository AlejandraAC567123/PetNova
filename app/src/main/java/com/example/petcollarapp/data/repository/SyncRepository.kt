package com.example.petcollarapp.data.repository

import com.example.petcollarapp.data.local.entities.Routine
import com.example.petcollarapp.data.remote.api.PetNovaApi
import com.example.petcollarapp.data.remote.dto.RoutineDto
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class SyncRepository(
    private val routineRepository: RoutineRepository,
    private val api: PetNovaApi
) {
    suspend fun syncAll(): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            val pending = routineRepository.getPendingSync()

            val dtoList = pending.map { r ->
                RoutineDto(
                    id = r.id,
                    petId = r.petId,
                    title = r.title,
                    timeMillis = r.timeMillis,
                    repeatRule = r.repeatRule,
                    soundUri = r.soundUri,
                    enabled = r.enabled
                )
            }

            if (dtoList.isNotEmpty()) api.pushRoutines(dtoList)

            val remote = api.fetchRoutines()
            // TODO: mapear y guardar rutinas remotas en la base local
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

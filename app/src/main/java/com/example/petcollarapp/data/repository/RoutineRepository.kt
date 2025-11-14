package com.example.petcollarapp.data.repository

import com.example.petcollarapp.data.local.dao.RoutineDao
import com.example.petcollarapp.data.local.entities.Routine
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class RoutineRepository(private val dao: RoutineDao) {

    fun getAll(): Flow<List<Routine>> = dao.getAll()

    suspend fun insert(routine: Routine) = withContext(Dispatchers.IO) {
        dao.insert(routine)
    }

    suspend fun update(routine: Routine) = withContext(Dispatchers.IO) {
        dao.update(routine)
    }

    suspend fun delete(routine: Routine) = withContext(Dispatchers.IO) {
        dao.delete(routine)
    }

    // 🔹 Simula obtención de rutinas pendientes de sincronizar
    suspend fun getPendingSync(): List<Routine> = withContext(Dispatchers.IO) {
        dao.getAllNow().filter { it.needsSync }
    }
}


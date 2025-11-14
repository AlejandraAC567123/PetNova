package com.example.petcollarapp.data.repository

import com.example.petcollarapp.data.local.dao.ConfigDao
import com.example.petcollarapp.data.local.entities.Config
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class SettingsRepository(private val configDao: ConfigDao) {
    fun allConfigsFlow(): Flow<List<Config>> = configDao.allFlow()

    suspend fun upsertConfig(key: String, value: String) = withContext(Dispatchers.IO) {
        configDao.upsert(Config(key = key, value = value))
    }

    suspend fun getConfig(key: String): Config? = withContext(Dispatchers.IO) {
        configDao.get(key)
    }
}

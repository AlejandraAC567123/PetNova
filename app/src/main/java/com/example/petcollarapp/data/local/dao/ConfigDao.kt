package com.example.petcollarapp.data.local.dao

import androidx.room.*
import com.example.petcollarapp.data.local.entities.Config
import kotlinx.coroutines.flow.Flow

@Dao
interface ConfigDao {
    @Query("SELECT * FROM configs WHERE `key` = :key LIMIT 1")
    suspend fun get(key: String): Config?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(config: Config)

    @Query("SELECT * FROM configs")
    fun allFlow(): Flow<List<Config>>
}

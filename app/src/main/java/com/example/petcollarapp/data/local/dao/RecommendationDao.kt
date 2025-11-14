package com.example.petcollarapp.data.local.dao

import androidx.room.*
import com.example.petcollarapp.data.local.entities.Recommendation
import kotlinx.coroutines.flow.Flow

@Dao
interface RecommendationDao {
    @Query("SELECT * FROM recommendations ORDER BY updatedAt DESC")
    fun recommendationsFlow(): Flow<List<Recommendation>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<Recommendation>)
}

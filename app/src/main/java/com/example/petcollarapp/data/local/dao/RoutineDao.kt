package com.example.petcollarapp.data.local.dao

import androidx.room.*
import com.example.petcollarapp.data.local.entities.Routine
import kotlinx.coroutines.flow.Flow

@Dao
interface RoutineDao {
    @Query("SELECT * FROM routines")
    fun getAll(): Flow<List<Routine>>

    @Query("SELECT * FROM routines")
    suspend fun getAllNow(): List<Routine>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(routine: Routine)

    @Update
    suspend fun update(routine: Routine)

    @Delete
    suspend fun delete(routine: Routine)

    @Query("SELECT * FROM routines")
    fun getAllFlow(): Flow<List<Routine>>

    @Query("SELECT * FROM routines WHERE id = :id")
    suspend fun getById(id: Long): Routine?

}



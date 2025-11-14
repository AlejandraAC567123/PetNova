package com.example.petcollarapp.data

import androidx.room.*

@Dao
interface PetDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPet(pet: Pet)

    @Query("SELECT * FROM pets WHERE ownerUsername = :username")
    suspend fun getPetsByOwner(username: String): List<Pet>

    @Query("SELECT * FROM pets WHERE id = :id")
    suspend fun getPetById(id: Int): Pet?

    @Delete
    suspend fun deletePet(pet: Pet)

    @Update
    suspend fun updatePet(pet: Pet)

    @Query("SELECT * FROM pets")
    suspend fun getAllPets(): List<Pet>
}

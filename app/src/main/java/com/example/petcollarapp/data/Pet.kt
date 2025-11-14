package com.example.petcollarapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pets")
data class Pet(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val ownerUsername: String, // Relación con el usuario que registró la mascota
    val name: String,
    val species: String,
    val breed: String,
    val age: Int,
    val description: String
)

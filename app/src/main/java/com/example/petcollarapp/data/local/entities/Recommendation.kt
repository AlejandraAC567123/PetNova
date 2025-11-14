package com.example.petcollarapp.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "recommendations")
data class Recommendation(
    @PrimaryKey val id: String,
    val title: String,
    val content: String,
    val category: String, // "ALIMENTACION" or "ENTRENAMIENTO" etc.
    val updatedAt: Long
)

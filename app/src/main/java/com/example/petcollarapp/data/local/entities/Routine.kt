package com.example.petcollarapp.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "routines")
data class Routine(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val petId: Long = 0,
    val title: String,
    val description: String? = null,
    val timeMillis: Long,
    val repeatRule: String? = null,
    val soundUri: String? = null,
    val enabled: Boolean = true,
    val needsSync: Boolean = true, // importante para sync
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)



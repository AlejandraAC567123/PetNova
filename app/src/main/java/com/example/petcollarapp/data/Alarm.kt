package com.example.petcollarapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "alarms")
data class Alarm(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val owner: String? = null,      // username from SessionManager
    val name: String,
    val hour: Int,
    val minute: Int,
    val repeatDaysMask: Int = 0,    // bitmask Sun=1,Mon=2,...Sat=64 (0 = no repeat)
    val audioUri: String? = null,   // content URI string
    val enabled: Boolean = true,
    val lastSynced: Long? = null,
    val pendingSync: Boolean = false
)

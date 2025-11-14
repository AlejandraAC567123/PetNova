package com.example.petcollarapp.data.remote.dto

data class RoutineDto(
    val id: Long?,
    val petId: Long?,
    val title: String,
    val timeMillis: Long,
    val repeatRule: String?,
    val soundUri: String?,
    val enabled: Boolean
)

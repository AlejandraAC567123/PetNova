package com.example.petcollarapp.data.remote.api

import com.example.petcollarapp.data.remote.dto.RoutineDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface PetNovaApi {
    @POST("routines/sync")
    suspend fun pushRoutines(@Body routines: List<RoutineDto>)

    @GET("routines")
    suspend fun fetchRoutines(): List<RoutineDto>
}

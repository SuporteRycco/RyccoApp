package com.example.ryccoptt.Services

import com.example.ryccoptt.DTOs.RadioLoginDTO
import com.example.ryccoptt.DTOs.ResponseDTO
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface IApiService {
    @POST("/radio/login")
    suspend fun getUser
                (@Body dto : RadioLoginDTO) : ResponseDTO<String>
}
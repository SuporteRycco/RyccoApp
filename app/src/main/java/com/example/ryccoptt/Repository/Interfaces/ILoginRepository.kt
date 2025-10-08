package com.example.ryccoptt.Repository.Interfaces

import com.example.ryccoptt.DTOs.RadioLoginDTO
import com.example.ryccoptt.DTOs.ResponseDTO

interface ILoginRepository {
    suspend fun makeRequestLogin (login : RadioLoginDTO) : ResponseDTO<String>
}
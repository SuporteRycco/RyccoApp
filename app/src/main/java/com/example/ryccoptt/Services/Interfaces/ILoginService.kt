package com.example.ryccoptt.Services.Interfaces

import androidx.appcompat.app.AppCompatActivity
import com.example.ryccoptt.DTOs.RadioLoginDTO
import com.example.ryccoptt.DTOs.ResponseDTO

interface ILoginService {
    suspend fun makeLoginProcess(login: RadioLoginDTO): ResponseDTO<String>
}
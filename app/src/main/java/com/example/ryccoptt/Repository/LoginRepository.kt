package com.example.ryccoptt.Repository

import android.util.Log
import com.example.ryccoptt.DTOs.RadioLoginDTO
import com.example.ryccoptt.DTOs.ResponseDTO
import com.example.ryccoptt.Data.RetrofitService
import com.example.ryccoptt.Repository.Interfaces.ILoginRepository

class LoginRepository : ILoginRepository{
    override suspend fun makeRequestLogin(login: RadioLoginDTO): ResponseDTO<String> {
        return RetrofitService.service.getUser(login)
    }
}
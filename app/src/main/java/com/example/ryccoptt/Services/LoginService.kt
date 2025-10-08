package com.example.ryccoptt.Services

import android.widget.Toast
import android.widget.Toast.LENGTH_SHORT
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.ryccoptt.DTOs.RadioLoginDTO
import com.example.ryccoptt.DTOs.ResponseDTO
import com.example.ryccoptt.LoginActivity
import com.example.ryccoptt.Repository.Interfaces.ILoginRepository
import com.example.ryccoptt.Repository.LoginRepository
import com.example.ryccoptt.Services.Interfaces.ILoginService
import kotlinx.coroutines.launch

class LoginService(private val loginRepository: ILoginRepository) : ILoginService{
    override suspend fun makeLoginProcess(login: RadioLoginDTO): ResponseDTO<String> {
        return try {
            loginRepository.makeRequestLogin(login)
        }
        catch(e : Exception){
            ResponseDTO("Error", "${e.message}")
        }
    }
}
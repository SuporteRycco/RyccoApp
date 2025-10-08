package com.example.ryccoptt

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import android.widget.Toast.LENGTH_SHORT
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.ryccoptt.DTOs.RadioLoginDTO
import com.example.ryccoptt.DTOs.ResponseDTO
import com.example.ryccoptt.Data.RetrofitService
import com.example.ryccoptt.databinding.ActivityLoginBinding
import kotlinx.coroutines.launch
import androidx.core.content.edit
import com.example.ryccoptt.Repository.LoginRepository
import com.example.ryccoptt.Services.Interfaces.ILoginService
import com.example.ryccoptt.Services.LoginService

class LoginActivity : AppCompatActivity() {
    lateinit var binding : ActivityLoginBinding
    lateinit var btn_enter : Button
    lateinit var et_username : EditText
    lateinit var et_password : EditText
    val loginRepository = LoginRepository()
    val loginService = LoginService(loginRepository)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        componentsInitialize()
    }

    private fun componentsInitialize() {
        btn_enter = binding.btnEnter
        et_password = binding.etPassword
        et_username = binding.etUsername
    }
    private fun fieldsEmptyVerify(){
        if(et_username.text.toString() == ""){
            Toast.makeText(this, "Favor preencher todos os campos", LENGTH_SHORT).show()
            et_username.requestFocus()
        }
        else if(et_password.toString() == ""){
            Toast.makeText(this, "Favor preencher todos os campos", LENGTH_SHORT).show()
            et_password.requestFocus()
        }
    }
    fun onEnterClick(view: View) {
        fieldsEmptyVerify()
        enterAccount()
    }

    private fun enterAccount() {
        val login = RadioLoginDTO(et_username.text.toString(), et_password.text.toString())
        lifecycleScope.launch {
            val request = loginService.makeLoginProcess(login)
            loginVerification(request)
        }
    }

    private fun loginVerification(dto: ResponseDTO<String>) {
        if(!dto.status){
            Toast.makeText(this@LoginActivity, "Nome ou senha incorretos", LENGTH_SHORT).show()
            et_username.setText("")
            et_password.setText("")
            et_username.requestFocus()
            return
        }
        if(dto.data.isNullOrEmpty()) {
            Toast.makeText(this@LoginActivity, "Falha ao realizar login", LENGTH_SHORT).show()
            return
        }
        saveInformations(dto.data.toString())
        Toast.makeText(this@LoginActivity, dto.data.toString(), LENGTH_SHORT).show()
    }

    private fun saveInformations(token : String) {
        val prefs = getSharedPreferences("AuthPrefs", MODE_PRIVATE)
        prefs.edit { putString("auth_token", token) }
    }
}
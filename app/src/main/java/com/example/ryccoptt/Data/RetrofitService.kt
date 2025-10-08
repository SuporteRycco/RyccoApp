package com.example.ryccoptt.Data

import com.example.ryccoptt.Services.IApiService
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.Retrofit.Builder
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitService {
    fun client(): OkHttpClient =
        OkHttpClient.Builder()
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(10, TimeUnit.SECONDS)
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            })
            .build()

    fun gson() : Gson = GsonBuilder().create()

    var retrofit: Retrofit = Builder()
        .baseUrl("http://192.168.15.5:5000")
        .client(client())
        .addConverterFactory(GsonConverterFactory.create(gson()))
        .build()

    var service: IApiService = retrofit.create(IApiService::class.java)
}
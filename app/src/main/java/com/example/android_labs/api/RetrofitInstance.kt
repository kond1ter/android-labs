package com.example.android_labs.api

import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

object RetrofitInstance {

    private val json = Json { ignoreUnknownKeys = true }
    private val contentType = "application/json".toMediaType()

    val api: DogApi = Retrofit.Builder()
        .baseUrl("https://api.thedogapi.com/")
        .addConverterFactory(json.asConverterFactory(contentType))
        .build()
        .create(DogApi::class.java)
}

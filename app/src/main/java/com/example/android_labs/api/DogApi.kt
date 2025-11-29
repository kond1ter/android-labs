package com.example.android_labs.api

import retrofit2.http.GET

interface DogApi {
    @GET("v1/breeds")
    suspend fun getBreeds(): List<DogApiDto>
}

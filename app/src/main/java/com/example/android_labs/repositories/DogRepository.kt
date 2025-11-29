package com.example.android_labs.repositories

import com.example.android_labs.api.RetrofitInstance
import com.example.android_labs.entities.Dog

class DogRepository {

    private val api = RetrofitInstance.api

    suspend fun loadDogs(): List<Dog> {
        return try {
            api.getBreeds().map { dto ->

                val imageUrl = dto.imageId?.let {
                    "https://cdn2.thedogapi.com/images/$it.jpg"
                }

                Dog(
                    breed = dto.name,
                    temperament = dto.temperament ?: "Нет данных",
                    lifeSpan = dto.lifeSpan ?: "Нет данных",
                    origin = dto.origin ?: "Нет данных",
                    image = imageUrl ?: ""
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }
}

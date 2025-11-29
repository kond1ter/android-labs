package com.example.android_labs.repositories

import android.content.Context
import com.example.android_labs.api.RetrofitInstance
import com.example.android_labs.db.AppDatabase
import com.example.android_labs.entities.Dog
import com.example.android_labs.entities.DogEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map

class DogRepository(private val context: Context) {

    private val api = RetrofitInstance.api
    private val dogDao = AppDatabase.getDatabase(context).dogDao()

    val dogsFlow: Flow<List<Dog>> = dogDao.getAllDogs().map { entities ->
        entities.map { e ->
            Dog(
                breed = e.breed,
                temperament = e.temperament,
                lifeSpan = e.lifeSpan,
                origin = e.origin,
                image = e.image
            )
        }
    }

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> get() = _isLoading

    private val _isLoadingMore = MutableStateFlow(false)
    val isLoadingMore: StateFlow<Boolean> get() = _isLoadingMore

    suspend fun loadDogsFromApi(limit: Int, offset: Int, isLoadMore: Boolean = false) {
        if (isLoadMore) _isLoadingMore.value = true else _isLoading.value = true
        try {
            val apiList = api.getBreeds().drop(offset).take(limit)
            if (apiList.isNotEmpty()) {
                val entities = apiList.map { dto ->
                    val imageUrl = dto.imageId?.let { "https://cdn2.thedogapi.com/images/$it.jpg" } ?: ""
                    DogEntity(
                        id = dto.id,
                        breed = dto.name,
                        temperament = dto.temperament ?: "Нет данных",
                        lifeSpan = dto.lifeSpan ?: "Нет данных",
                        origin = dto.origin ?: "Нет данных",
                        image = imageUrl
                    )
                }
                dogDao.insertAll(entities)
            }
        } finally {
            if (isLoadMore) _isLoadingMore.value = false else _isLoading.value = false
        }
    }

    suspend fun clearDogs() {
        dogDao.clearAll()
    }
}

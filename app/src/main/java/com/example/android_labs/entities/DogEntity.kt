package com.example.android_labs.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "dogs")
data class DogEntity(
    @PrimaryKey val id: Int,
    val breed: String,
    val temperament: String,
    val lifeSpan: String,
    val origin: String,
    val image: String
)
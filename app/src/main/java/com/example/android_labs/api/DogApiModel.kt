package com.example.android_labs.api

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DogApiDto(
    val id: Int,
    val name: String,
    val temperament: String? = null,
    val origin: String? = null,
    @SerialName("life_span") val lifeSpan: String? = null,
    @SerialName("reference_image_id") val imageId: String? = null,
)
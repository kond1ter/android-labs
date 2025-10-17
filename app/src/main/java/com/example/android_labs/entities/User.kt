package com.example.android_labs.entities

import java.io.Serializable

data class User(
    val firstName: String,
    val lastname: String,
    val email: String,
    val password: String
) : Serializable

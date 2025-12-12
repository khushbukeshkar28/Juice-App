package com.example.juiceapp.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class RegisterResponse(
    val success: Boolean,
    val message: String
)
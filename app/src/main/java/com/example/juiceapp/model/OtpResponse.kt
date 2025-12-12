package com.example.juiceapp.model

import com.squareup.moshi.JsonClass


@JsonClass(generateAdapter = true)
data class OtpResponse(
    val success: Boolean,
    val message: String,
    val token: String? = null
)


package com.example.juiceapp.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class OtpRequest(
    val mobile: String,
    val otp: String
)

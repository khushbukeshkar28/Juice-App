package com.example.juiceapp.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class VerifyRequest(
    val paymentId: String
)
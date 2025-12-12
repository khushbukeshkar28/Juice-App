package com.example.juiceapp.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class VerifyResponse(
    val paymentId: String,
    val status: String,              // "success" or "failed"
    val transactionId: String? = null,
    val reason: String? = null
)

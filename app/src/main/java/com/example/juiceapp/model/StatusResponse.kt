package com.example.juiceapp.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class StatusResponse(
    val paymentId: String,
    val orderId: String,
    val amount: Int,
    val currency: String,
    val status: String,
    val transactionId: String?,
    val timestamp: String?
)
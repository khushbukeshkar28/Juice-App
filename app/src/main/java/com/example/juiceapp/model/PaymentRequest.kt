package com.example.juiceapp.model

import com.squareup.moshi.JsonClass


@JsonClass(generateAdapter = true)
data class PaymentRequest(
    val amount: Int,
    val currency: String = "INR",
    val orderId: String,
    val upiId: String
)

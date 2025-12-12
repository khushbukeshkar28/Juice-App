package com.example.juiceapp.model

import com.squareup.moshi.JsonClass


@JsonClass(generateAdapter = true)
data class PaymentResponse(
    val paymentId: String,
    val orderId: String,
    val status: String,              // "pending"
    val upiDeepLink: String? = null  // deep link to open UPI app
)

package com.example.juiceapp.service

import android.R

data class PaymentResponse(
    val status: R.string,
    val transactionId: String,
    val amount: Double,
    val message: String
)

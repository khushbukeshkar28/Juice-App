package com.example.juiceapp.respository

import com.example.juiceapp.model.PaymentRequest
import com.example.juiceapp.model.PaymentResponse
import com.example.juiceapp.model.StatusResponse
import com.example.juiceapp.model.VerifyRequest
import com.example.juiceapp.model.VerifyResponse
import com.example.juiceapp.service.PaymentApi
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PaymentRepository @Inject constructor(
    private val api: PaymentApi
) {
    suspend fun initiatePayment(request: PaymentRequest): PaymentResponse =
        api.initiatePayment(request)

    suspend fun verifyPayment(paymentId: String): VerifyResponse =
        api.verifyPayment(VerifyRequest(paymentId))

    suspend fun getStatus(paymentId: String): StatusResponse =
        api.getPaymentStatus(paymentId)
}
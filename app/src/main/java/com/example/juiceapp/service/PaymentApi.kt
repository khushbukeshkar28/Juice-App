package com.example.juiceapp.service

import com.example.juiceapp.model.PaymentRequest
import com.example.juiceapp.model.PaymentResponse
import com.example.juiceapp.model.StatusResponse
import com.example.juiceapp.model.VerifyRequest
import com.example.juiceapp.model.VerifyResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

 interface PaymentApi {

    @POST("payment/initiate")
    suspend fun initiatePayment(@Body request: PaymentRequest): PaymentResponse

    @POST("payment/verify")
    suspend fun verifyPayment(@Body request: VerifyRequest): VerifyResponse

    @GET("payment/status/{paymentId}")
    suspend fun getPaymentStatus(@Path("paymentId") paymentId: String): StatusResponse
}
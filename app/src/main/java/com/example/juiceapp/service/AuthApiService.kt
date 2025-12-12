package com.example.juiceapp.service

import com.example.juiceapp.model.OtpResponse
import com.example.juiceapp.model.RegisterResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query
interface AuthApiService {

    @POST("register")
    suspend fun registerUser(
        @Body request: Map<String, String>
    ): Response<RegisterResponse>

    @POST("send-otp")
    suspend fun sendOtp(
        @Body request: Map<String, String>
    ): Response<OtpResponse>

    @POST("verify-otp")
    suspend fun verifyOtp(
        @Body request: Map<String, String>
    ): Response<OtpResponse>
}

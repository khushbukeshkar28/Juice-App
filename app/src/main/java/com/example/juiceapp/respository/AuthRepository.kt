package com.example.juiceapp.respository

import androidx.lifecycle.LiveData
import com.example.juiceapp.db.UserDao
import com.example.juiceapp.model.OtpResponse
import com.example.juiceapp.model.RegisterResponse
import com.example.juiceapp.model.User
import com.example.juiceapp.service.AuthApiService
import javax.inject.Inject
class AuthRepository @Inject constructor(
    private val api: AuthApiService,
    private val userDao: UserDao
) {

    // REGISTER
    suspend fun registerUser(name: String, mobile: String): RegisterResponse {
        return try {
            val req = mapOf(
                "name" to name,
                "mobile" to mobile,

            )

            val res = api.registerUser(req)

            res.body() ?: RegisterResponse(false, "Registration failed")

        } catch (e: Exception) {
            RegisterResponse(false, "Network Error")
        }
    }

    // SEND OTP
    suspend fun sendOtp(mobile: String): OtpResponse {
        return try {
            val res = api.sendOtp(mapOf("mobile" to mobile))

            res.body() ?: OtpResponse(false, "Failed to send OTP")

        } catch (e: Exception) {
            OtpResponse(false, "Network Error")
        }
    }

    // VERIFY OTP
    suspend fun verifyOtp(mobile: String, otp: String): OtpResponse {
        return try {
            val res = api.verifyOtp(
                mapOf(
                    "mobile" to mobile,
                    "otp" to otp
                )
            )

            res.body() ?: OtpResponse(false, "OTP incorrect")

        } catch (e: Exception) {
            OtpResponse(false, "Network Error")
        }
    }

    // SAVE USER
    suspend fun saveUser(user: User) {
        userDao.insertUser(user)
    }

    fun getUser(): LiveData<User?> = userDao.getUser()
}

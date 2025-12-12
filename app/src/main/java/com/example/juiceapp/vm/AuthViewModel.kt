package com.example.juiceapp.vm

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.juiceapp.model.OtpResponse
import com.example.juiceapp.model.RegisterResponse
import com.example.juiceapp.model.User
import com.example.juiceapp.respository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class AuthViewModel @Inject constructor(
    private val repo: AuthRepository
) : ViewModel() {

    private val _signupResult = MutableLiveData<RegisterResponse?>()
    val signupResult: LiveData<RegisterResponse?> = _signupResult

    private val _sendOtpResult = MutableLiveData<OtpResponse?>()
    val sendOtpResult: LiveData<OtpResponse?> = _sendOtpResult

    private val _verifyOtpResult = MutableLiveData<OtpResponse?>()
    val verifyOtpResult: LiveData<OtpResponse?> = _verifyOtpResult

    val currentUser = repo.getUser()

    // REGISTER
    fun signup(name: String, mobile: String) {
        viewModelScope.launch {
            _signupResult.value = repo.registerUser(name, mobile)
        }
    }

    // SEND OTP
    fun sendOtp(mobile: String) {
        viewModelScope.launch {
            _sendOtpResult.value = repo.sendOtp(mobile)
        }
    }

    // VERIFY OTP
    fun verifyOtp(mobile: String, otp: String) {
        viewModelScope.launch {
            _verifyOtpResult.value = repo.verifyOtp(mobile, otp)
        }
    }
}

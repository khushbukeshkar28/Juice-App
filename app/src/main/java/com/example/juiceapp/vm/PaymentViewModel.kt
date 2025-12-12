package com.example.juiceapp.vm

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.juiceapp.model.PaymentRequest
import com.example.juiceapp.respository.PaymentRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface PaymentUiState {
    object Idle : PaymentUiState
    object Loading : PaymentUiState
    data class WaitingForUPI(val paymentId: String, val upiDeepLink: String?) : PaymentUiState
    data class Verified(val txnId: String?, val status: String) : PaymentUiState
    data class Error(val message: String) : PaymentUiState
}
@HiltViewModel
class PaymentViewModel @Inject constructor(
    private val repo: PaymentRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<PaymentUiState>(PaymentUiState.Idle)
    val uiState = _uiState.asStateFlow()

    fun initiatePayment(amount: Int, orderId: String, upiId: String) {
        Log.d("PAYMENT", "Initiating payment for order $orderId with ₹$amount")

        viewModelScope.launch {
            _uiState.value = PaymentUiState.Loading

            try {
                val request = PaymentRequest(
                    amount = amount,
                    orderId = orderId,
                    upiId = upiId,
                    currency = "INR")
                val res = repo.initiatePayment(request)

                Log.d("PAYMENT", "Payment initiated: $res")
                _uiState.value = PaymentUiState.WaitingForUPI(
                    paymentId = res.paymentId,
                    upiDeepLink = res.upiDeepLink

                )

            } catch (e: Exception) {
                Log.e("PAYMENT", "INITIATE FAILED", e)
                _uiState.value = PaymentUiState.Error("Failed to initiate")
            }
        }
    }

    fun verifyPayment(paymentId: String) {
        Log.d("PAYMENT", "Verifying payment ID: $paymentId")

        viewModelScope.launch {
            try {
                val res = repo.verifyPayment(paymentId)
                Log.d("PAYMENT", "Verification result: $res")

                _uiState.value = PaymentUiState.Verified(
                    status = res.status,
                    txnId = res.transactionId
                )

            } catch (e: Exception) {
                Log.e("PAYMENT", "VERIFY FAILED", e)
                _uiState.value = PaymentUiState.Error("Verification failed")
            }
        }
    }

    fun reset() {
        _uiState.value = PaymentUiState.Idle
    }
}

package com.example.juiceapp.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.juiceapp.vm.PaymentUiState
import com.example.juiceapp.vm.PaymentViewModel
@Composable
fun PaymentScreen(
    amount: Int = 100,
    orderId: String = "ORDER_${System.currentTimeMillis()}",
    vm: PaymentViewModel = hiltViewModel()
) {
    val ctx = LocalContext.current
    val state by vm.uiState.collectAsState()

    var upiId by remember { mutableStateOf("test@upi") }
    var amountTxt by remember { mutableStateOf(amount.toString()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF6E5)) // Cream BG
            .padding(20.dp)
    ) {
        // TITLE
        Text(
            text = "UPI Payment",
            style = MaterialTheme.typography.headlineMedium,
            color = Color(0xFF333333)
        )

        Spacer(Modifier.height(20.dp))

        // CONTAINER CARD
        androidx.compose.material3.Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = androidx.compose.material3.CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = androidx.compose.material3.CardDefaults.cardElevation(6.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {

                // Amount Field
                OutlinedTextField(
                    value = amountTxt,
                    onValueChange = { amountTxt = it },
                    label = { Text("Amount (₹)") },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(12.dp))

                // UPI ID Field
                OutlinedTextField(
                    value = upiId,
                    onValueChange = { upiId = it },
                    label = { Text("UPI ID") },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(20.dp))

                when (val st = state) {

                    // IDLE
                    is PaymentUiState.Idle -> {
                        Button(
                            onClick = {
                                val amtInt = amountTxt.toIntOrNull() ?: 0
                                vm.initiatePayment(amtInt, orderId, upiId)
                                Toast.makeText(ctx, "Initiating payment…", Toast.LENGTH_SHORT).show()
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Pay ₹$amountTxt")
                        }
                    }

                    // LOADING
                    is PaymentUiState.Loading -> {
                        CircularProgressIndicator(
                            modifier = Modifier.align(Alignment.CenterHorizontally)
                        )
                    }

                    // WAITING FOR UPI
                    is PaymentUiState.WaitingForUPI -> {
                        Text("Payment ID: ${st.paymentId}")

                        Spacer(Modifier.height(10.dp))

                        st.upiDeepLink?.let { deep ->
                            Button(
                                onClick = {
                                    try {
                                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(deep))
                                        ctx.startActivity(intent)
                                        Toast.makeText(ctx, "Opening UPI App…", Toast.LENGTH_SHORT)
                                            .show()
                                    } catch (e: Exception) {
                                        Toast.makeText(ctx, "No UPI app installed!", Toast.LENGTH_SHORT).show()
                                    }
                                },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("Open UPI App")
                            }
                        }

                        Spacer(Modifier.height(10.dp))

                        Button(
                            onClick = { vm.verifyPayment(st.paymentId) },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Verify Payment")
                        }
                    }

                    // VERIFIED
                    is PaymentUiState.Verified -> {
                        Text("Payment Successful!", color = Color(0xFF2E7D32))
                        Text("Status: ${st.status}")

                        Spacer(Modifier.height(10.dp))

                        Button(
                            onClick = { vm.reset() },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Done")
                        }
                    }

                    // ERROR
                    is PaymentUiState.Error -> {
                        Text("Error: ${st.message}", color = Color.Red)

                        Spacer(Modifier.height(10.dp))

                        Button(
                            onClick = { vm.reset() },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Retry")
                        }
                    }
                }
            }
        }
    }
}

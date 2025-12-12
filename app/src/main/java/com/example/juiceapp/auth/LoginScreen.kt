package com.example.juiceapp.auth

import android.widget.Toast
import androidx.compose.foundation.Image

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.filled.Phone

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Phone
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.platform.LocalContext

import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel


import androidx.navigation.NavController
import coil.util.CoilUtils.result
import com.example.juiceapp.R
import com.example.juiceapp.vm.AuthViewModel

@Composable
fun LoginScreen(navController: NavController, authViewModel: AuthViewModel = hiltViewModel()) {

    var phone by remember { mutableStateOf("") }
    var otp by remember { mutableStateOf("") }
    var phoneError by remember { mutableStateOf(false) }

    val sendOtpResult by authViewModel.sendOtpResult.observeAsState()
    val verifyOtpResult by authViewModel.verifyOtpResult.observeAsState()

    val context = LocalContext.current

    val yellow = colorResource(id = R.color.yellow)
    val cream = colorResource(id = R.color.cream_bg)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(cream)
    ) {

        // Top Yellow Shape
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .background(
                    color = yellow,
                    shape = RoundedCornerShape(bottomStart = 60.dp, bottomEnd = 60.dp)
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(60.dp))

            // Image Card
            Card(
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .height(230.dp)
                    .fillMaxWidth(),
            ) {
                Image(
                    painter = painterResource(id = R.drawable.loginbg),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Welcome!",
                style = MaterialTheme.typography.headlineMedium.copy(
                    color = colorResource(id = R.color.dark_text)
                )
            )

            Text(
                text = "Enter your phone number to continue",
                color = colorResource(id = R.color.grey_text),
                modifier = Modifier.padding(top = 6.dp)
            )

            Spacer(modifier = Modifier.height(22.dp))

            // Phone Number Field
            // Phone Field
            OutlinedTextField(
                value = phone,
                onValueChange = { if (it.length <= 10) phone = it; phoneError = false },
                label = { Text("Phone Number") },
                isError = phoneError,
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )



            Spacer(modifier = Modifier.height(18.dp))
            OutlinedTextField(
                value = otp,
                onValueChange = { if (it.length <= 6) otp = it },
                label = { Text("Enter OTP") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                trailingIcon = {
                    Text(
                        "Get OTP",
                        color = yellow,
                        modifier = Modifier.clickable {
                            if (phone.length == 10) authViewModel.sendOtp(phone)
                            else Toast.makeText(context, "Enter valid number", Toast.LENGTH_SHORT).show()
                        }
                    )

                }
            )

            sendOtpResult?.let { result ->
                if (result.success) {
                    Text("OTP Sent Successfully!", color = Color.Green)
                } else {
                    Text(result.message ?: "Failed to send OTP", color = Color.Red)
                }
            }
            Spacer(modifier = Modifier.height(26.dp))

            // Verify Button
            Button(onClick = {
                when {
                    phone.length != 10 -> phoneError = true
                    otp.length != 6 -> Toast.makeText(
                        context,
                        "Enter 6-digit OTP",
                        Toast.LENGTH_SHORT
                    ).show()

                   else -> authViewModel.verifyOtp(phone, otp)
                }
            }) {
                Text("Verify & Login")
            }

            LaunchedEffect(verifyOtpResult) {
                verifyOtpResult?.let {
                    if (it.success) {
                        Toast.makeText(context, "OTP Verified", Toast.LENGTH_SHORT).show()

                        navController.navigate("home") {
                            popUpTo("register") { inclusive = true }
                            popUpTo("otp") { inclusive = true }
                        }

                    } else {
                        Toast.makeText(context, it.message, Toast.LENGTH_SHORT).show()
                    }
                }
            }

        }


        }
    }

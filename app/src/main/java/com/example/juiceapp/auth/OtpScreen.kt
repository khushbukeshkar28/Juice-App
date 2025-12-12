package com.example.juiceapp.auth

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.juiceapp.R
import com.example.juiceapp.vm.AuthViewModel
@Composable
fun OtpScreen(
    mobile: String,
    navController: NavController,
    authViewModel: AuthViewModel = hiltViewModel()
) {
    val context = LocalContext.current

    var otp by remember { mutableStateOf("") }

    val otpResult by authViewModel.verifyOtpResult.observeAsState()
    val sendOtpResult by authViewModel.sendOtpResult.observeAsState()

    // Screen khulte hi OTP bhejna
    LaunchedEffect(Unit) {
        authViewModel.sendOtp(mobile)
    }

    // Send OTP response
    LaunchedEffect(sendOtpResult) {
        sendOtpResult?.let {
            Toast.makeText(context, it.message, Toast.LENGTH_SHORT).show()
        }
    }

    // Verify OTP response
    LaunchedEffect(otpResult) {
        otpResult?.let {
            if (it.success) {
                Toast.makeText(context, "OTP Verified!", Toast.LENGTH_SHORT).show()
                navController.navigate("home") {
                    popUpTo("register") { inclusive = true }
                }
            } else {
                Toast.makeText(context, it.message, Toast.LENGTH_SHORT).show()
            }
        }
    }

    val yellow = colorResource(id = R.color.yellow)
    val cream = colorResource(id = R.color.cream_bg)

    // ---------------- UI START ------------------
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(cream)
    ) {

        // Top Yellow Rounded Background
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .background(
                    color = yellow,
                    shape = RoundedCornerShape(
                        bottomStart = 60.dp,
                        bottomEnd = 60.dp
                    )
                )
        )

        Column(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(60.dp))

            // Image Card (same as Register Screen)
            Card(
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .height(230.dp)
                    .fillMaxWidth()
                    .shadow(8.dp, RoundedCornerShape(16.dp)),
            ) {
                Image(
                    painter = painterResource(id = R.drawable.loginbg),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                "Verify OTP",
                fontSize = 26.sp,
                color = Color.Black
            )

            Text(
                text = "OTP sent to +91 $mobile",
                color = colorResource(id = R.color.grey_text),
                modifier = Modifier.padding(top = 6.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // OTP Input
            OutlinedTextField(
                value = otp,
                onValueChange = {
                    if (it.length <= 6 && it.all { ch -> ch.isDigit() }) {
                        otp = it
                    }
                },
                label = { Text("Enter 6-digit OTP") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(30.dp))

            // VERIFY BUTTON
            Button(
                onClick = {
                    when{
                        otp.length !=6 ->{
                            Toast.makeText(context,"Enter 6-digit OTP", Toast.LENGTH_SHORT).show()
                        }
                        else ->{
                            authViewModel.verifyOtp(mobile, otp)
                        }
                    }

                },
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(yellow),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
            ) {
                Text(
                    "Verify OTP",
                    fontSize = 18.sp,
                    color = Color.Black
                )
            }
        }
    }
}

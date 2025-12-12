package com.example.juiceapp.auth


import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.juiceapp.R
import com.example.juiceapp.vm.AuthViewModel
@Composable
fun RegisterScreen(
    navController: NavController,
    authViewModel: AuthViewModel = hiltViewModel()
) {

    val context = LocalContext.current

    var name by remember { mutableStateOf("") }
    var mobile by remember { mutableStateOf("") }
    var otp by remember { mutableStateOf("") }

    val signupResult by authViewModel.signupResult.observeAsState()

    // Signup Response Handle
    LaunchedEffect(signupResult) {
        signupResult?.let { result ->
            if (result.success) {
                Toast.makeText(context, "Signup success!", Toast.LENGTH_SHORT).show()

                // Go to OTP Screen
                navController.navigate("otp/$mobile")
            } else {
                Toast.makeText(context, result.message, Toast.LENGTH_SHORT).show()
            }
        }
    }
    val yellow = colorResource(id = R.color.yellow)
    val cream = colorResource(id = R.color.cream_bg)
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(cream)
    ) {

        // TOP YELLOW BG WITH CURVED BOTTOM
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

            // Image Card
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

            Text("Create Account", fontSize = 26.sp, color = Color.Black)
            Text(
                text = "Register to explore fresh juices",
                color = colorResource(id = R.color.grey_text),
                modifier = Modifier.padding(top = 6.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // NAME FIELD
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Full Name") },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { Icon(Icons.Default.Person, null) }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // MOBILE FIELD
            OutlinedTextField(
                value = mobile,
                onValueChange = {
                    if (it.length <= 10 && it.all { ch -> ch.isDigit() }) {
                        mobile = it
                    }
                },
                label = { Text("Mobile Number") },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { Icon(Icons.Default.Phone, null) }
            )




            Spacer(modifier = Modifier.height(30.dp))

            // REGISTER BUTTON
            Button(
                onClick = {
                    when {
                        name.isEmpty() -> {
                            Toast.makeText(context, "Enter your name", Toast.LENGTH_SHORT).show()
                        }
                        mobile.isEmpty() -> {
                            Toast.makeText(context, "Enter mobile number", Toast.LENGTH_SHORT).show()
                        }
                        mobile.length != 10 -> {
                            Toast.makeText(context, "Enter valid 10-digit mobile", Toast.LENGTH_SHORT).show()
                        }


                        else -> {
                            // All good → call signup
                            authViewModel.signup(name, mobile)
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
                    "Create Account",
                    fontSize = 18.sp,
                    color = Color.Black
                )
            }
        }
    }
}

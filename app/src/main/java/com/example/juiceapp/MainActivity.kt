package com.example.juiceapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.juiceapp.auth.LoginScreen
import com.example.juiceapp.auth.OtpScreen
import com.example.juiceapp.auth.RegisterScreen
import com.example.juiceapp.screens.CartScreen
import com.example.juiceapp.screens.FruitSalad
import com.example.juiceapp.screens.HomeScreen
import com.example.juiceapp.screens.JuiceDetailScreen
import com.example.juiceapp.screens.PaymentScreen
import com.example.juiceapp.screens.VegetableScreen
import com.example.juiceapp.vm.CartViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val navController = rememberNavController()
            val cartViewModel: CartViewModel = hiltViewModel()

            NavHost(navController = navController, startDestination = "splash") {
                composable("splash") {
                    SplashScreen(
                        onLogin = { navController.navigate("login") },
                        onSignup = { navController.navigate("register") }
                    )
                }
                composable("login") { LoginScreen(navController) }
                composable("register") { RegisterScreen(navController) }
                composable(
                    route = "otp/{mobile}",
                    arguments = listOf(
                        navArgument("mobile") { type = NavType.StringType }
                    )
                ) { backStackEntry ->
                    val mobile = backStackEntry.arguments?.getString("mobile") ?: ""
                    OtpScreen(mobile, navController)
                }
                // Home screen must be a direct child
                composable("home") { HomeScreen(navController, cartViewModel) }

                // Cart screen also a direct child
                composable("cart") { CartScreen(cartVM = cartViewModel, navController = navController) }


                composable("detail/{id}") { backStackEntry ->
                    val id = backStackEntry.arguments?.getString("id")!!.toInt()
                    JuiceDetailScreen(itemId = id, navController = navController)
                }

                composable("fruitSalad") { FruitSalad(navController) }
                composable("seasonalscreen") { FruitSalad(navController) }
                composable("vegetablescreen") { VegetableScreen(navController) }

                composable("payment/{amount}/{orderId}") { backStackEntry ->
                    val amount = backStackEntry.arguments?.getString("amount")!!.toInt()
                    val orderId = backStackEntry.arguments?.getString("orderId")!!
                    PaymentScreen(amount = amount, orderId = orderId)
                }
            }
        }
    }
}


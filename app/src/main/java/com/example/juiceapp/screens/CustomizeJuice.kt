package com.example.juiceapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.juiceapp.R
import com.example.juiceapp.db.CartItem
import com.example.juiceapp.vm.CartViewModel
import kotlinx.coroutines.delay

// Countdown helper
val gridItems = listOf(
    Triple(R.drawable.banana, "Banana Milk Shake ", 30),
    Triple(R.drawable.amla, "Amla Juice", 15),
    Triple(R.drawable.coconutmilkshake, "Coconut Milk Shake", 30),
    Triple(R.drawable.grapesjuice, "Grape Juice", 10),
    Triple(R.drawable.applejuice, "Apple Juice", 10),
    Triple(R.drawable.pineapple, "Pineapple Juice", 45)
)
@Composable
fun rememberCountDown(totalMinutes: Int): Int {
    var timeLeft by remember { mutableStateOf(totalMinutes) }


    LaunchedEffect(totalMinutes) {
        while (timeLeft > 0) {
            delay(60_000) // 1 minute
            timeLeft--
        }
    }

    return timeLeft


}
@Composable
fun CustomizeJuice (navController: NavController,cartVM: CartViewModel = hiltViewModel()){


    // GRID LIST
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(gridItems.size) { i ->
            val item = gridItems[i]
            val timeLeft = rememberCountDown(item.third)

            Column(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0xFFF4F4F4))
                    .clickable{navController.navigate("detail/${i}")

                    }
                    .padding(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Box {
                    Image(
                        painter = painterResource(item.first),
                        contentDescription = item.second,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .height(140.dp)
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                    )

                    // TIMER BADGE
                    Row(
                        modifier = Modifier
                            .padding(8.dp)
                            .clip(RoundedCornerShape(50))
                            .background(
                                if (timeLeft <= 1) Color.Red else Color.White.copy(0.9f)
                            )
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                            .align(Alignment.TopStart),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.clock),
                            contentDescription = "Timer",
                            modifier = Modifier.size(14.dp),
                            tint = if (timeLeft <= 1) Color.White else Color.Black
                        )

                        Spacer(modifier = Modifier.width(4.dp))

                        Text(
                            text = "$timeLeft min",
                            fontSize = 12.sp,
                            color = if (timeLeft <= 1) Color.White else Color.Black
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = item.second,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(10.dp))

                // ADD TO CART BUTTON
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color(0xFFE8A41A))
                        .padding(vertical = 8.dp)
                        .clickable {
                            val cartItem = CartItem(
                                productId = i,              // correct field
                                name = item.second,
                                price = item.third.toDouble(),
                                imageRes = item.first
                            )

                            cartVM.addToCart(cartItem)

                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Add to Cart",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }
            }
        }
    }
}
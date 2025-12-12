package com.example.juiceapp.screens

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.juiceapp.R
import com.example.juiceapp.db.CartItem
import com.example.juiceapp.vm.CartViewModel
@Composable
fun JuiceDetailScreen(
    itemId: Int,
    navController: NavController,
    cartVM: CartViewModel = hiltViewModel()
) {
    val item = gridItems[itemId] // Make sure gridItems is accessible
    val context = LocalContext.current
    var quantity by remember { mutableStateOf(1) }
    var isFavorite by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {

        // IMAGE
        Image(
            painter = painterResource(id = item.first),
            contentDescription = item.second,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
        )

        // Scrollable Content (below buttons)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(top = 240.dp, bottom = 100.dp)
                .clip(RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
                .background(Color.White)
                .padding(20.dp)
                .zIndex(0f) // make sure it's below buttons
        ) {
            Text(item.second, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(10.dp))

            InfoIcon("35", "mins", R.drawable.clock)

            Spacer(modifier = Modifier.height(14.dp))

            Text("Ingredients", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))

            IngredientItem("2 Banana")
            IngredientItem("Whipped Cream")
            IngredientItem("1/2 Cup Whole milk")
            IngredientItem("2 Tablespoon Sugar/Honey")

            Spacer(modifier = Modifier.height(20.dp))

            ProductCard(
                quantity = quantity,
                onQuantityChange = { quantity = it },
                price = item.third.toString(),
                onAddToCart = {
                    val cartItem = CartItem(
                        productId = itemId,
                        name = item.second,
                        price = item.third.toDouble(),
                        quantity = quantity,
                        imageRes = item.first
                    )
                    cartVM.addToCart(cartItem)
                    Toast.makeText(context, "Added to cart!", Toast.LENGTH_SHORT).show()
                },
                isFavorite = isFavorite,
                onFavoriteClick = { isFavorite = !isFavorite },
                productImageRes = item.first
            )
        }

        // BACK BUTTON (on top)
        IconButton(
            onClick = { navController.navigate("home") },
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(16.dp)
                .zIndex(1f) // ensure it's above scrollable content
        ) {
            Icon(
                painter = painterResource(R.drawable.outline_arrow_back_24),
                contentDescription = "Back",
                modifier = Modifier
                    .size(38.dp)
                    .background(Color(0xFFFFD740), RoundedCornerShape(12.dp))
                    .padding(8.dp)
            )
        }

        // BOOKMARK BUTTON (optional)
        Icon(
            painter = painterResource(id = R.drawable.ribbon),
            contentDescription = null,
            tint = Color.Black,
            modifier = Modifier
                .padding(16.dp)
                .size(40.dp)
                .background(Color.White, RoundedCornerShape(12.dp))
                .padding(8.dp)
                .align(Alignment.TopEnd)
        )
    }

}

@Composable
fun InfoIcon(value: String, label: String, iconRes: Int) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = label,
            tint = Color.Black,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(value, fontSize = 16.sp, fontWeight = FontWeight.Bold)
    }

    if (label.isNotEmpty()) {
        Text(label, fontSize = 12.sp, color = Color.Gray)
    }

}

@Composable
fun IngredientItem(text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .background(Color(0xFFFFC107), RoundedCornerShape(50))
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(text, fontSize = 16.sp)
    }
}
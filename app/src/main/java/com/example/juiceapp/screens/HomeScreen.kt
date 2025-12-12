package com.example.juiceapp.screens

import android.content.Intent
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale

import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.juiceapp.JuiceItem

import com.example.juiceapp.R
import com.example.juiceapp.SearchViewModel
import com.example.juiceapp.db.CartItem
import com.example.juiceapp.vm.CartViewModel
import kotlinx.coroutines.delay


val JuiceItem.imageResId: Int
    get() = this.image

// TypingText Composable with highlights
@Composable
fun TypingText(
    lines: List<String>,
    highlights: List<String> = listOf("home", "juice", "fruit salad", "custard")
) {
    var currentLineIndex by remember { mutableStateOf(0) }
    var displayedText by remember { mutableStateOf("") }


    LaunchedEffect(Unit) {
        while (true) {
            val line = lines[currentLineIndex]
            displayedText = ""
            for (i in line.indices) {
                displayedText = line.substring(0, i + 1)
                delay(40)
            } // typing speed }
            delay(800) // pause before next line
            currentLineIndex = (currentLineIndex + 1) % lines.size
        }
    }

    val annotated = buildAnnotatedString {
        var lastIndex = 0
        for (highlight in highlights) {
            val index = displayedText.indexOf(highlight, lastIndex)
            if (index >= 0) {
                append(displayedText.substring(lastIndex, index))
                withStyle(SpanStyle(color = Color(0xFFFFD700), fontWeight = FontWeight.Bold)) {
                    append(displayedText.substring(index, index + highlight.length))
                }
                lastIndex = index + highlight.length
            }
        }
        if (lastIndex < displayedText.length) {
            append(displayedText.substring(lastIndex))
        }
    }

    Text(
        text = annotated,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold
    )


}
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeScreen(
    navController: NavHostController, cartVM: CartViewModel = hiltViewModel(),searchVM: SearchViewModel = hiltViewModel()
) {
    val cartItems by cartVM.cartItems.collectAsState()


    var selectedIndex by remember { mutableStateOf(0) }

    // Voice Recognition Launcher
    val speechLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val spokenText = result.data
            ?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            ?.get(0)

        if (!spokenText.isNullOrBlank()) {
            searchVM.searchText = spokenText
        }
    }

    fun startVoiceRecognition() {
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "en-US")
            putExtra(RecognizerIntent.EXTRA_PROMPT, "Speak juice name")
        }
        speechLauncher.launch(intent)
    }

    val filtered = searchVM.filteredJuices

    val categoryItems = listOf(
        Pair(R.drawable.banana, "Popular"),
        Pair(R.drawable.coconutmilkshake, "Customise\nJuice"),
        Pair(R.drawable.salad, "Fruit\nSalad"),
        Pair(R.drawable.seasonal, "Seasonal\nFruit"),
        Pair(R.drawable.vegetablejuice, "Vegetable\nJuice")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .background(colorResource(R.color.bg))
    ) {

        // ---------------- PROFILE ----------------
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Card(shape = RoundedCornerShape(12.dp)) {
                Image(
                    painter = painterResource(R.drawable.kim),
                    contentDescription = "Profile",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.size(50.dp)
                )
            }
            Spacer(modifier = Modifier.weight(1f))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Notification icon
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = "Notifications",
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Box {
                    IconButton(onClick  = { navController.navigate("cart") }) {
                        Icon(
                            painter = painterResource(R.drawable.bag),
                            contentDescription = "Cart",
                            modifier = Modifier.size(28.dp)
                        )
                    }

                    if (cartItems.isNotEmpty()) {
                        // Badge showing number of items
                        Box(
                            modifier = Modifier
                                .size(18.dp)
                                .background(Color.Red, shape = RoundedCornerShape(9.dp))
                                .align(Alignment.TopEnd),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = cartItems.sumOf { it.quantity }.toString(),
                                color = Color.White,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row {
            Text("Hello,", fontSize = 16.sp)
            Spacer(Modifier.width(4.dp))
            Text("Kim!", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(10.dp))

        TypingText(
            lines = listOf(
                "Make your own juice — stay at home",
                "Make your own fruit salad",
                "Get refreshing juice anytime",
                "Get fruit custard"
            )
        )

        Spacer(modifier = Modifier.height(20.dp))

        // ---------------- SEARCH BAR ----------------
        TextField(
            value = searchVM.searchText,
            onValueChange = { searchVM.searchText = it },
            placeholder = { Text("Search any recipe", color = Color.Gray) },
            leadingIcon = {
                Icon(Icons.Default.Search, contentDescription = "Search", tint = Color.Gray)
            },
            trailingIcon = {
                IconButton(onClick = { startVoiceRecognition() }) {
                    Icon(Icons.Default.Mic, contentDescription = "Voice", tint = Color.Gray)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp)),
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color(0xFFF2F2F2),
                focusedContainerColor = Color(0xFFEFEFEF),
                unfocusedIndicatorColor = Color.Transparent,
                focusedIndicatorColor = Color.Transparent
            ),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(20.dp))

        // ✅ IF SEARCH AVAILABLE → SHOW SEARCH RESULTS
        if (searchVM.searchText.isNotBlank()) {

            Text(
                text = "Results for \"${searchVM.searchText}\"",
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp
            )

            Spacer(Modifier.height(10.dp))

            LazyColumn {
                items(filtered) { juice ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                            .clickable {
                                navController.navigate("detail/${juice.id}")
                            },
                        shape = RoundedCornerShape(16.dp),
                        elevation = CardDefaults.cardElevation(6.dp),colors = CardDefaults.cardColors(
                            containerColor = colorResource(id = R.color.cream_bg)
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Image(
                                painter = painterResource(juice.image),
                                contentDescription = juice.name,
                                modifier = Modifier
                                    .size(70.dp)
                                    .background(colorResource(id = R.color.yellow))

                            )

                            Spacer(Modifier.width(16.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(juice.name, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                                Text("₹${juice.price}", color = Color.Gray)
                            }

                            Button(
                                onClick = {

                                    val cartItem = CartItem(
                                        productId = juice.id.toInt(),
                                        name = juice.name,
                                        price = juice.price.toDouble(),
                                        quantity = 1,
                                        imageRes = juice.image // fallback if null
                                    )
                                    cartVM.addToCart(cartItem)
                                 },
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFFFC107), // Button ka background color
                                    contentColor = Color.White           // Text ka color
                                )
                            ) {
                                Text("Add to cart")
                            }


                        }
                    }
                }
            }

        } else {
            // ---------------- CATEGORY SLIDER ----------------
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                itemsIndexed(categoryItems) { index, item ->

                    val isSelected = index == selectedIndex

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.clickable { selectedIndex = index }
                    ) {
                        Box(
                            modifier = Modifier
                                .width(90.dp)
                                .height(140.dp)
                                .clip(RoundedCornerShape(50.dp))
                                .background(if (isSelected) Color(0xFFFFC34E) else Color(0xFFF6F6F6)),
                            contentAlignment = Alignment.TopCenter
                        ) {

                            Column(horizontalAlignment = Alignment.CenterHorizontally) {

                                Box(
                                    modifier = Modifier
                                        .padding(top = 12.dp)
                                        .size(65.dp)
                                        .clip(RoundedCornerShape(50.dp))
                                        .background(Color.White),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Image(
                                        painter = painterResource(item.first),
                                        contentDescription = item.second,
                                        modifier = Modifier.size(45.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                Text(item.second, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            when (selectedIndex) {
                0 -> Popular(
                    itemId = 0, // your product ID
                    title = "10% Discount",
                    description = "Rich creamy Banana Shake!",
                    imageRes = R.drawable.banana,
                    price = 30.0, )

                1 -> CustomizeJuice(navController)
                2 -> FruitSalad(navController)
                3 -> SeasonalScreen(navController)
                4 -> VegetableScreen(navController)
            }
        }
    }
}

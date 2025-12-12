package com.example.juiceapp.screens

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll

import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.juiceapp.db.CartItem
import com.example.juiceapp.vm.CartViewModel

@Composable
fun Popular(
    itemId: Int,             // unique product ID
    title: String,           // product name
    description: String,     // product description
    imageRes: Int,           // image resource
    price: Double,           // product price
    quantity: Int = 1,

    backgroundColor: Color = Color(0xFFFFC34E), cartVM: CartViewModel = hiltViewModel()
) {val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth(),
//            .height(150.dp)
            contentAlignment = Alignment.CenterStart
        )


        {

            // CARD (left side)
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = backgroundColor),
                modifier = Modifier
                    .fillMaxWidth(0.8f)         // reduced width
                    .align(Alignment.CenterStart)
                    .height(150.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 20.dp, top = 20.dp, bottom = 20.dp, end = 20.dp)
                ) {

                    Text(
                        text = title,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = description,
                        fontSize = 14.sp,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Button
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color.White)
                            .clickable {
                                // Add your onClick logic here
                                val cartItem = CartItem(
                                    productId = itemId,
                                    name = title,
                                    price = price,
                                    quantity = quantity,
                                    imageRes = imageRes
                                )
                                cartVM.addToCart(cartItem)

                                Toast.makeText(
                                    context,
                                    "Added to cart!",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = "Add to cart",
                            color = backgroundColor,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            //IMAGE  (Right Overlapping)


            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(130.dp)
                    .align(Alignment.CenterEnd)
                    .clip(RoundedCornerShape(20.dp)),   // 🔥 Rounded corners here


            )
        }

        Spacer(modifier = Modifier.height(10.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth(),
//            .height(150.dp)
            contentAlignment = Alignment.CenterStart
        )


        {

            // CARD (left side)
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = backgroundColor),
                modifier = Modifier
                    .fillMaxWidth(0.8f)         // reduced width
                    .align(Alignment.CenterStart)
                    .height(150.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 20.dp, top = 20.dp, bottom = 20.dp, end = 20.dp)
                ) {

                    Text(
                        text = title,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = description,
                        fontSize = 14.sp,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Button
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color.White)
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = "Explore More",
                            color = backgroundColor,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            //IMAGE  (Right Overlapping)


            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(130.dp)
                    .align(Alignment.CenterEnd)
                    .clip(RoundedCornerShape(20.dp)),   // 🔥 Rounded corners here


            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth(),
//            .height(150.dp)
            contentAlignment = Alignment.CenterStart
        )


        {

            // CARD (left side)
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = backgroundColor),
                modifier = Modifier
                    .fillMaxWidth(0.8f)         // reduced width
                    .align(Alignment.CenterStart)
                    .height(150.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 20.dp, top = 20.dp, bottom = 20.dp, end = 20.dp)
                ) {

                    Text(
                        text = title,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = description,
                        fontSize = 14.sp,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Button
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color.White)
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = "Explore More",
                            color = backgroundColor,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            //IMAGE  (Right Overlapping)


            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(130.dp)
                    .align(Alignment.CenterEnd)
                    .clip(RoundedCornerShape(20.dp)),   // 🔥 Rounded corners here


            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth(),
//            .height(150.dp)
            contentAlignment = Alignment.CenterStart
        )


        {

            // CARD (left side)
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = backgroundColor),
                modifier = Modifier
                    .fillMaxWidth(0.8f)         // reduced width
                    .align(Alignment.CenterStart)
                    .height(150.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 20.dp, top = 20.dp, bottom = 20.dp, end = 20.dp)
                ) {

                    Text(
                        text = title,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = description,
                        fontSize = 14.sp,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Button
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color.White)
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = "Add to cart",
                            color = backgroundColor,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            //IMAGE  (Right Overlapping)


            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(130.dp)
                    .align(Alignment.CenterEnd)
                    .clip(RoundedCornerShape(20.dp)),   // 🔥 Rounded corners here


            )
        }

        Spacer(modifier = Modifier.height(10.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth(),
//            .height(150.dp)
            contentAlignment = Alignment.CenterStart
        )


        {

            // CARD (left side)
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = backgroundColor),
                modifier = Modifier
                    .fillMaxWidth(0.8f)         // reduced width
                    .align(Alignment.CenterStart)
                    .height(150.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 20.dp, top = 20.dp, bottom = 20.dp, end = 20.dp)
                ) {

                    Text(
                        text = title,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = description,
                        fontSize = 14.sp,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Button
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color.White)
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = "Add to cart",
                            color = backgroundColor,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            //IMAGE  (Right Overlapping)


            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(130.dp)
                    .align(Alignment.CenterEnd)
                    .clip(RoundedCornerShape(20.dp)),   // 🔥 Rounded corners here


            )
        }

        Spacer(modifier = Modifier.height(10.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth(),
//            .height(150.dp)
            contentAlignment = Alignment.CenterStart
        )


        {

            // CARD (left side)
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = backgroundColor),
                modifier = Modifier
                    .fillMaxWidth(0.8f)         // reduced width
                    .align(Alignment.CenterStart)
                    .height(150.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 20.dp, top = 20.dp, bottom = 20.dp, end = 20.dp)
                ) {

                    Text(
                        text = title,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = description,
                        fontSize = 14.sp,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Button
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color.White)
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = "Add to cart",
                            color = backgroundColor,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            //IMAGE  (Right Overlapping)


            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(130.dp)
                    .align(Alignment.CenterEnd)
                    .clip(RoundedCornerShape(20.dp)),
                // 🔥 Rounded corners here


            )
        }


    }

}
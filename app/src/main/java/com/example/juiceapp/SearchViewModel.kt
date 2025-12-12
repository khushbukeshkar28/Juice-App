package com.example.juiceapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

data class JuiceItem(
    val id: Int,
    val name: String,
    val image: Int,
    val price: Int
)

@HiltViewModel
class SearchViewModel @Inject constructor() : ViewModel() {

    val allJuices = listOf(
        JuiceItem(1, "Banana Milk Shake", R.drawable.banana, 30),
        JuiceItem(2, "Amla Juice", R.drawable.amla, 15),
        JuiceItem(3, "Coconut Milk Shake", R.drawable.coconutmilkshake, 30),
        JuiceItem(4, "Grape Juice", R.drawable.grapesjuice, 10),
        JuiceItem(5, "Apple Juice", R.drawable.applejuice, 10),
        JuiceItem(6, "Pineapple Juice", R.drawable.pineapple, 20),
        JuiceItem(7, "Tomato Juice", R.drawable.tomatojuice, 15),
        JuiceItem(8, "Grape Fruit Juice", R.drawable.grapefruitjuice, 25),
        JuiceItem(9, "Green Apple Juice", R.drawable.greenapplejuice, 20),
        JuiceItem(10, "Fruit Nut Salad", R.drawable.fruitnut, 45)
    )

    var searchText by mutableStateOf("")

    val filteredJuices: List<JuiceItem>
        get() = if (searchText.isEmpty()) {
            allJuices
        } else {
            allJuices.filter {
                it.name.contains(searchText, ignoreCase = true)
            }
        }
}
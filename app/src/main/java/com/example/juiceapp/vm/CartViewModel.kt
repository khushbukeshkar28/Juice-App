package com.example.juiceapp.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.juiceapp.db.CartItem
import com.example.juiceapp.respository.CartRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class CartViewModel @Inject constructor(
    private val repo: CartRepository
) : ViewModel() {

    val cartItems = repo.getCartItems().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(),
        emptyList()
    )

    fun addToCart(item: CartItem) = viewModelScope.launch {
        repo.addToCart(item)
    }

    fun increaseQty(id: Int) = viewModelScope.launch {
        repo.increaseQty(id)
    }

    fun decreaseQty(id: Int) = viewModelScope.launch {
        repo.decreaseQty(id)
    }

    fun remove(item: CartItem) = viewModelScope.launch {
        repo.deleteItem(item)
    }
}

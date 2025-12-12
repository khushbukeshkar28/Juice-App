package com.example.juiceapp.respository

import com.example.juiceapp.db.CartDao
import com.example.juiceapp.db.CartItem

import javax.inject.Inject

class CartRepository @Inject constructor(
    private val dao: CartDao
) {

    suspend fun addToCart(item: CartItem) = dao.insert(item)

    fun getCartItems() = dao.getAllCartItems()

    suspend fun deleteItem(item: CartItem) = dao.delete(item)

    suspend fun increaseQty(id: Int) {
        val current = dao.findById(id)
        if (current != null) {
            dao.update(current.copy(quantity = current.quantity + 1))
        }
    }

    suspend fun decreaseQty(id: Int) {
        val current = dao.findById(id)
        if (current != null && current.quantity > 1) {
            dao.update(current.copy(quantity = current.quantity - 1))
        }
    }
}

package com.example.juiceapp.respository

import com.example.juiceapp.db.CartItem
import com.example.juiceapp.db.ProductEntity
import kotlinx.coroutines.flow.Flow

interface JuiceRepository {

    fun observeProducts() : Flow<List<ProductEntity>>
    suspend fun getProduct(id: Long) : ProductEntity?

    fun observeCart(): Flow<List<CartItem>>
    suspend fun addToCart(product: ProductEntity, qty: Int = 1)
    suspend fun updateCartItem(item: CartItem)
    suspend fun removeCartItem(item: CartItem)
    suspend fun clearCart()

}
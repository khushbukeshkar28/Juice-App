package com.example.juiceapp.respository

import com.example.juiceapp.R
import com.example.juiceapp.db.CartDao
import com.example.juiceapp.db.CartItem
import com.example.juiceapp.db.ProductDao
import com.example.juiceapp.db.ProductEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
class JuiceRepositoryImpl @Inject constructor(
    private val productDao: ProductDao,
    private val cartDao: CartDao
) : JuiceRepository {

    override fun observeProducts(): Flow<List<ProductEntity>> {
        return productDao.getAllProducts()
    }

    override suspend fun getProduct(id: Long): ProductEntity? {
        return productDao.getProductById(id)
    }

    override fun observeCart(): Flow<List<CartItem>> {
        return cartDao.getAllCartItems()
    }

    override suspend fun addToCart(product: ProductEntity, qty: Int) {

        val existing = cartDao.findByProduct(product.id)

        if (existing != null) {
            val updated = existing.copy(quantity = existing.quantity + qty)
            cartDao.update(updated)
        } else {
            val newItem = CartItem(
                productId = product.id.toInt(),
                name = product.name,
                price = product.price,
                quantity = qty,
                imageRes = product.imageResId ?: R.drawable.bag

            )
            cartDao.insert(newItem)
        }
    }

    override suspend fun updateCartItem(item: CartItem) {
        cartDao.update(item)
    }

    override suspend fun removeCartItem(item: CartItem) {
        cartDao.delete(item)
    }

    override suspend fun clearCart() {
        cartDao.clearCart()
    }
}
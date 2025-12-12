package com.example.juiceapp.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

import kotlinx.coroutines.flow.Flow
@Dao
interface CartDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: CartItem)

    @Update
    suspend fun update(item: CartItem)

    @Delete
    suspend fun delete(item: CartItem)

    @Query("SELECT * FROM cart_table")
    fun getAllCartItems(): Flow<List<CartItem>>

    @Query("SELECT * FROM cart_table WHERE id = :id LIMIT 1")
    suspend fun findById(id: Int): CartItem?

    @Query("SELECT * FROM cart_table WHERE productId = :productId LIMIT 1")
    suspend fun findByProduct(productId: Long): CartItem?

    @Query("DELETE FROM cart_table")
    suspend fun clearCart()
}

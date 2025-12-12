package com.example.juiceapp.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey val id: Long,
    val name: String,
    val description: String,
    val price: Double,
    val imageResId: Int?,       // nullable
    val category: String,
    val prepTimeMinutes: Int
)

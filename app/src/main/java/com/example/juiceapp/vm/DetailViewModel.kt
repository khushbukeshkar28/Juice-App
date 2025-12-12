package com.example.juiceapp.vm

import androidx.lifecycle.ViewModel
import com.example.juiceapp.db.ProductEntity
import com.example.juiceapp.respository.JuiceRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val repo: JuiceRepository
) : ViewModel() {
    suspend fun getProduct(id: Long): ProductEntity? = repo.getProduct(id)
}
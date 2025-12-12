package com.example.juiceapp.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.juiceapp.db.ProductEntity
import com.example.juiceapp.respository.JuiceRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductViewModel @Inject constructor(
    private val repo: JuiceRepository
) : ViewModel() {

    // Observe products as a StateFlow
    val products: StateFlow<List<ProductEntity>> = repo.observeProducts()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Lazily,
            initialValue = emptyList()
        )

    // Optional: bootstrap function to insert default products if DB is empty
    fun loadProductsIfEmpty(defaults: List<ProductEntity>) {
        viewModelScope.launch {
            if (products.value.isEmpty()) {
                defaults.forEach { product ->
                    // Add logic to insert products into DB, e.g.,
                    // repo.addProduct(product) — implement in repository
                }
            }
        }
    }
}

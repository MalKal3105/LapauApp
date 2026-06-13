package com.example.lapauapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lapauapp.data.FoodProductRepository
import com.example.lapauapp.network.Product
import kotlinx.coroutines.launch

// ── ViewModel that handles API fetching ───────────────────────
class FoodProductViewModel : ViewModel() {

    private val repository = FoodProductRepository()

    // ── UI states ─────────────────────────────────────────────
    var isLoading       by mutableStateOf(false)
        private set

    var fetchedProduct  by mutableStateOf<Product?>(null)
        private set

    var errorMessage    by mutableStateOf<String?>(null)
        private set

    // ── Fetch product by barcode ──────────────────────────────
    fun fetchProduct(barcode: String) {
        viewModelScope.launch {
            isLoading      = true
            errorMessage   = null
            fetchedProduct = null

            val product = repository.fetchProductByBarcode(barcode)
            if (product != null) {
                fetchedProduct = product
            } else {
                errorMessage = "Product not found. Try another barcode."
            }
            isLoading = false
        }
    }

    fun clearResult() {
        fetchedProduct = null
        errorMessage   = null
    }
}
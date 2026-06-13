package com.example.lapauapp.data

import com.example.lapauapp.network.Product
import com.example.lapauapp.network.RetrofitClient

// ── Repository for API calls ──────────────────────────────────
class FoodProductRepository {

    suspend fun fetchProductByBarcode(barcode: String): Product? {
        return try {
            val response = RetrofitClient.api.getProductByBarcode(barcode)
            if (response.status == 1) {
                response.product
            } else {
                null  // product not found
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}
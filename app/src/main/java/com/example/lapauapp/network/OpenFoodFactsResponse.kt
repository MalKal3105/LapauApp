package com.example.lapauapp.network

// ── API Response Models ───────────────────────────────────────
data class OpenFoodFactsResponse(
    val status      : Int     = 0,
    val status_verbose: String = "",
    val product     : Product? = null
)

data class Product(
    val product_name : String? = null,
    val brands       : String? = null,
    val categories   : String? = null,
    val image_url    : String? = null,
    val nutriscore_grade : String? = null,
    val quantity     : String? = null,
    val ingredients_text : String? = null
)
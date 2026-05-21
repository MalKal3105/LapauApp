package com.example.lapauapp

data class UserData(
    val name   : String = "",
    val alamat : String = "",
    val phone  : String = "",
    val role   : String = ""
)

data class DonationItem(
    val foodName : String = "",
    val quantity : String = "",
    val location : String = ""
)

// ── Updated food item with price ──────────────────────────────
data class CartItem(
    val name     : String  = "",
    val price    : Double  = 0.0,
    val quantity : Int     = 1,
    val imageRes : Int     = 0
) {
    val totalPrice: Double get() = price * quantity
}

// ── Order summary calculation ─────────────────────────────────
data class OrderSummary(
    val subtotal        : Double,
    val deliveryFee     : Double,
    val donationAmount  : Double,
    val serviceFee      : Double,
    val sstAmount       : Double,
    val totalAmount     : Double,
    val isFreeDelivery  : Boolean,
    val mealsFromOrder  : Int
)
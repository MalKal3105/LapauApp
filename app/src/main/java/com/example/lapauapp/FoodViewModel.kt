package com.example.lapauapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class FoodViewModel : ViewModel() {

    var userData      by mutableStateOf(UserData())
        private set

    var donationItems by mutableStateOf(listOf<DonationItem>())
        private set

    var cartItems     by mutableStateOf(listOf<CartItem>())
        private set

    var mealsDonated  by mutableStateOf(0)
        private set

    // ── Total quantity of all items in cart ───────────────────
    val totalItemsInCart: Int
        get() = cartItems.sumOf { it.quantity }

    // ── Every 3 items = 1 meal funded ─────────────────────────
    val totalMealsFunded: Int
        get() = totalItemsInCart / OrderCalculator.ITEMS_PER_MEAL

    // ── Total progress = meals funded + food donations ────────
    val totalProgress: Int
        get() = totalMealsFunded + donationItems.size

    // ── Live order summary ────────────────────────────────────
    val orderSummary: OrderSummary
        get() = OrderCalculator.calculate(cartItems)

    // ── User data ─────────────────────────────────────────────
    fun updateUserData(name: String, alamat: String, phone: String, role: String) {
        userData = UserData(name = name, alamat = alamat, phone = phone, role = role)
    }

    // ── Donation ──────────────────────────────────────────────
    fun addDonation(item: DonationItem) {
        donationItems = donationItems + item
    }

    // ── Add item to cart ──────────────────────────────────────
    fun addToCart(name: String, price: Double, imageRes: Int) {
        val existing = cartItems.find { it.name == name }
        cartItems = if (existing != null) {
            cartItems.map {
                if (it.name == name) it.copy(quantity = it.quantity + 1)
                else it
            }
        } else {
            cartItems + CartItem(name = name, price = price, imageRes = imageRes)
        }
        // update mealsDonated based on new cart
        mealsDonated = totalMealsFunded
    }

    // ── Remove item from cart ─────────────────────────────────
    fun removeFromCart(index: Int) {
        cartItems    = cartItems.toMutableList().also { it.removeAt(index) }
        mealsDonated = totalMealsFunded
    }

    // ── Increase quantity ─────────────────────────────────────
    fun increaseQuantity(name: String) {
        cartItems = cartItems.map {
            if (it.name == name) it.copy(quantity = it.quantity + 1)
            else it
        }
        mealsDonated = totalMealsFunded
    }

    // ── Decrease quantity ─────────────────────────────────────
    fun decreaseQuantity(name: String) {
        cartItems = cartItems.map {
            if (it.name == name && it.quantity > 1)
                it.copy(quantity = it.quantity - 1)
            else it
        }.filter { it.quantity > 0 }
        mealsDonated = totalMealsFunded
    }

    // ── Clear cart after checkout ─────────────────────────────
    fun clearCart() {
        cartItems    = listOf()
        mealsDonated = 0
    }

    // ── Manual increment/decrement (kept for compatibility) ───
    fun incrementMeals() { mealsDonated++ }
    fun decrementMeals() { if (mealsDonated > 0) mealsDonated-- }
}
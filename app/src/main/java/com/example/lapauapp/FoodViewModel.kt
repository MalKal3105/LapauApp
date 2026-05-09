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

    var mealsDonated  by mutableStateOf(0)
        private set

    // ── Total progress = meals ordered + food donated ─────────
    val totalProgress: Int
        get() = mealsDonated + donationItems.size

    fun updateUserData(name: String, address: String, phone: String) {
        userData = UserData(name = name, alamat = address, phone = phone)
    }

    fun addDonation(item: DonationItem) {
        donationItems = donationItems + item  // ← this auto updates totalProgress
    }

    fun incrementMeals() {
        mealsDonated++
    }

    fun decrementMeals() {
        if (mealsDonated > 0) mealsDonated--
    }
}
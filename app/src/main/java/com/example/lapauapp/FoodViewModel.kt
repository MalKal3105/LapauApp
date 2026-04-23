package com.example.lapauapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class FoodViewModel : ViewModel() {

    // Holds UserData instance
    var userData by mutableStateOf(UserData())
        private set

    // Update user data
    fun updateUserData(name: String, address: String, phone: String) {
        userData = UserData(
            name    = name,
            alamat = address,
            phone   = phone
        )
    }
}
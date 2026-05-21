package com.example.lapauapp

import android.app.Application
import com.example.lapauapp.data.DonationRepository
import com.example.lapauapp.data.LapauDatabase

// ── Application class — initializes database on app start ─────
class LapauApplication : Application() {

    val database   : LapauDatabase by lazy {
        LapauDatabase.getInstance(this)
    }

    val repository : DonationRepository by lazy {
        DonationRepository(database.donationDao())
    }
}
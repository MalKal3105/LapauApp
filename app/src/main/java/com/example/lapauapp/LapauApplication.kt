package com.example.lapauapp

import android.app.Application
import com.example.lapauapp.data.DonationRepository
import com.example.lapauapp.data.FridgeRepository
import com.example.lapauapp.data.LapauDatabase

class LapauApplication : Application() {

    val database: LapauDatabase by lazy {
        LapauDatabase.getInstance(this)
    }

    val donationRepository: DonationRepository by lazy {
        DonationRepository(database.donationDao())
    }

    val fridgeRepository: FridgeRepository by lazy {
        FridgeRepository(database.fridgeDao())
    }
}
package com.example.lapauapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "fridge_items")
data class FridgeItem(
    @PrimaryKey(autoGenerate = true)
    val id            : Int     = 0,
    val barcode       : String  = "",
    val productName   : String  = "",
    val brand         : String  = "",
    val imageUrl      : String  = "",
    val category      : String  = "",
    val nutriscore    : String  = "",
    val addedAt       : Long    = System.currentTimeMillis(),
    val expiryDays    : Int     = 7
)
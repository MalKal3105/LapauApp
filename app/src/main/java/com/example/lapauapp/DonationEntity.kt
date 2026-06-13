package com.example.lapauapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// ── Room Entity — maps to a database table ────────────────────
@Entity(tableName = "donations")
data class DonationEntity(
    @PrimaryKey(autoGenerate = true)
    val id        : Int    = 0,
    val foodName  : String = "",
    val quantity  : String = "",
    val location  : String = "",
    val timestamp : Long   = System.currentTimeMillis()
)
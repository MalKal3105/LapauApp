package com.example.lapauapp.data

// ── Firestore data model ──────────────────────────────────────
data class CommunityDonation(
    val id        : String = "",
    val foodName  : String = "",
    val quantity  : String = "",
    val location  : String = "",
    val donorName : String = "",
    val timestamp : Long   = System.currentTimeMillis()
) {
    // No-arg constructor required by Firestore
    constructor() : this("", "", "", "", "", 0L)
}
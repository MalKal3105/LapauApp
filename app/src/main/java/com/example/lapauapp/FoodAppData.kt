package com.example.lapauapp

data class UserData(
    val name     : String = "",
    val alamat  : String = "",
    val phone    : String = ""
)

data class DonationItem(
    val foodName : String = "",
    val quantity : String = "",
    val location : String = ""
)
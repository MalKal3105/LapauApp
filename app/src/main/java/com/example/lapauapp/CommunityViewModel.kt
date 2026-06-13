package com.example.lapauapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lapauapp.data.CommunityDonation
import com.example.lapauapp.data.FirebaseRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CommunityViewModel : ViewModel() {

    private val repository = FirebaseRepository()

    // ── Live community donations from Firestore ───────────────
    val donations: StateFlow<List<CommunityDonation>> =
        repository.getAllDonations().stateIn(
            scope        = viewModelScope,
            started      = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    var isUploading by mutableStateOf(false)
        private set

    var uploadSuccess by mutableStateOf(false)
        private set

    // ── Push donation to cloud ────────────────────────────────
    fun donateToCommunity(
        foodName  : String,
        quantity  : String,
        location  : String,
        donorName : String
    ) {
        viewModelScope.launch {
            isUploading = true
            val success = repository.addDonation(
                CommunityDonation(
                    foodName  = foodName,
                    quantity  = quantity,
                    location  = location,
                    donorName = donorName
                )
            )
            isUploading   = false
            uploadSuccess = success
        }
    }

    fun deleteDonation(id: String) {
        viewModelScope.launch {
            repository.deleteDonation(id)
        }
    }

    fun resetUploadStatus() {
        uploadSuccess = false
    }
}
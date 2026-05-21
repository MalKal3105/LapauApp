package com.example.lapauapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.lapauapp.data.DonationEntity
import com.example.lapauapp.data.DonationRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// ── ViewModel for Room donations ──────────────────────────────
class DonationViewModel(
    private val repository: DonationRepository
) : ViewModel() {

    // ── Expose donations as StateFlow to UI ───────────────────
    val donations: StateFlow<List<DonationEntity>> =
        repository.allDonations.stateIn(
            scope         = viewModelScope,
            started       = SharingStarted.WhileSubscribed(5000),
            initialValue  = emptyList()
        )

    // ── Expose total count ────────────────────────────────────
    val totalCount: StateFlow<Int> =
        repository.totalCount.stateIn(
            scope        = viewModelScope,
            started      = SharingStarted.WhileSubscribed(5000),
            initialValue = 0
        )

    // ── Insert donation ───────────────────────────────────────
    fun addDonation(foodName: String, quantity: String, location: String) {
        viewModelScope.launch {
            repository.insert(
                DonationEntity(
                    foodName = foodName,
                    quantity = quantity,
                    location = location
                )
            )
        }
    }

    // ── Delete donation ───────────────────────────────────────
    fun deleteDonation(donation: DonationEntity) {
        viewModelScope.launch {
            repository.delete(donation)
        }
    }

    // ── Delete all ────────────────────────────────────────────
    fun deleteAll() {
        viewModelScope.launch {
            repository.deleteAll()
        }
    }
}

// ── Factory to create DonationViewModel with repository ───────
class DonationViewModelFactory(
    private val repository: DonationRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DonationViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return DonationViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
package com.example.lapauapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.lapauapp.data.FridgeItem
import com.example.lapauapp.data.FridgeRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FridgeViewModel(
    private val repository: FridgeRepository
) : ViewModel() {

    val items: StateFlow<List<FridgeItem>> =
        repository.allItems.stateIn(
            scope        = viewModelScope,
            started      = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addToFridge(item: FridgeItem) {
        viewModelScope.launch {
            repository.insert(item)
        }
    }

    fun deleteFromFridge(item: FridgeItem) {
        viewModelScope.launch {
            repository.delete(item)
        }
    }
}

class FridgeViewModelFactory(
    private val repository: FridgeRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(FridgeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return FridgeViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
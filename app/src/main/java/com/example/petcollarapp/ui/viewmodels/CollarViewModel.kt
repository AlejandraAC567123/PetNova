package com.example.petcollarapp.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.petcollarapp.data.CollarManager
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CollarViewModel : ViewModel() {
    private val collarManager = CollarManager()

    val isConnected: StateFlow<Boolean> = collarManager.isConnected

    fun toggleConnection() {
        viewModelScope.launch {
            if (isConnected.value) collarManager.disconnect()
            else collarManager.connect()
        }
    }
}

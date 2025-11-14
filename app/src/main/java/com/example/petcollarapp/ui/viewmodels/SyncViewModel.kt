package com.example.petcollarapp.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.petcollarapp.sync.SyncManager
import kotlinx.coroutines.launch

class SyncViewModel(private val syncManager: SyncManager) : ViewModel() {
    fun syncNow() {
        viewModelScope.launch { syncManager.trySyncNow() }
    }
}

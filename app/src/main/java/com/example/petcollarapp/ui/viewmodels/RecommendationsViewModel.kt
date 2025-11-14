package com.example.petcollarapp.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.petcollarapp.data.repository.SettingsRepository
import com.example.petcollarapp.data.repository.SyncRepository
import com.example.petcollarapp.data.local.entities.Recommendation
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class RecommendationsViewModel(
    private val syncRepo: SyncRepository,
    private val settingsRepo: SettingsRepository,
    private val recommendationsFlow: kotlinx.coroutines.flow.Flow<List<Recommendation>>
) : ViewModel() {
    val recs = recommendationsFlow.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun refresh() {
        viewModelScope.launch {
            // optionally trigger remote fetch via syncRepo
            syncRepo.syncAll()
        }
    }
}

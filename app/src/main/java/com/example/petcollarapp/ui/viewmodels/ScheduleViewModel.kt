package com.example.petcollarapp.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.petcollarapp.data.local.dao.RoutineDao
import com.example.petcollarapp.data.local.entities.Routine
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ScheduleViewModel(
    private val routineDao: RoutineDao
) : ViewModel() {

    val routinesFlow = routineDao.getAllFlow()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    suspend fun getRoutineSync(id: Long): Routine? = routineDao.getById(id)

    fun createRoutine(routine: Routine) {
        viewModelScope.launch {
            routineDao.insert(routine)
        }
    }
}

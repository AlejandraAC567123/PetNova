package com.example.petcollarapp.ui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.petcollarapp.data.Alarm
import com.example.petcollarapp.data.AlarmRepository
import com.example.petcollarapp.data.AppDatabase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AlarmViewModel(context: Context) : ViewModel() {
    private val db = AppDatabase.getDatabase(context)
    private val repo = AlarmRepository(context, db.alarmDao())

    val alarmsFlow = repo.allAlarmsFlow()

    fun createAlarm(alarm: Alarm, onDone: (Long)->Unit = {}) {
        viewModelScope.launch {
            val id = repo.insertAndSchedule(alarm)
            onDone(id)
        }
    }

    fun updateAlarm(alarm: Alarm) {
        viewModelScope.launch { repo.updateAndReschedule(alarm) }
    }

    fun deleteAlarm(alarm: Alarm) {
        viewModelScope.launch { repo.deleteAndCancel(alarm) }
    }
}

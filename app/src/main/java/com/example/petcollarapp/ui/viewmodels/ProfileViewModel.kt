package com.example.petcollarapp.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.petcollarapp.data.repository.UserRepository
import com.example.petcollarapp.data.User
import kotlinx.coroutines.launch

class ProfileViewModel(private val userRepo: UserRepository) : ViewModel() {
    suspend fun getUser() = userRepo.getCurrentUser()
    fun updateUser(user: User) = viewModelScope.launch {
        userRepo.updateUser(user)
    }
}

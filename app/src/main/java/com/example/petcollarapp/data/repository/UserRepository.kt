package com.example.petcollarapp.data.repository

import com.example.petcollarapp.data.User
import com.example.petcollarapp.data.UserDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class UserRepository(private val userDao: UserDao) {

    fun getUserFlow(): Flow<User?> = userDao.getUserFlow()

    suspend fun getUser(): User? = withContext(Dispatchers.IO) {
        userDao.getUser()
    }

    suspend fun updateUser(user: User) = withContext(Dispatchers.IO) {
        userDao.update(user)
    }

    suspend fun insertUser(user: User) = withContext(Dispatchers.IO) {
        userDao.insert(user)
    }

    suspend fun clearUser() = withContext(Dispatchers.IO) {
        userDao.clearAll()
    }
}


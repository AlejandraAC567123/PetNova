package com.example.petcollarapp.data

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {
    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences("user_session", Context.MODE_PRIVATE)

    fun saveLogin(username: String) {
        sharedPreferences.edit().putString("username", username).apply()
    }

    fun getLogin(): String? {
        return sharedPreferences.getString("username", null)
    }

    fun clearLogin() {
        sharedPreferences.edit().clear().apply()
    }
}


package com.example.petcollarapp.data_store

import android.content.Context
import androidx.datatore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.Flow

private const val DATASTORE_NAME = "petnova_prefs"
val Context.dataStore by preferencesDataStore(name = DATASTORE_NAME)

class PreferenceManager(private val context: Context) {
    private val ds = context.dataStore

    companion object {
        val KEY_NOTIFICATIONS_ENABLED = booleanPreferencesKey("notifications_enabled")
        val KEY_NOTIFICATION_TONE = stringPreferencesKey("notification_tone")
        val KEY_BLUETOOTH_NOTIFY = booleanPreferencesKey("bluetooth_notify")
    }

    val notificationsEnabledFlow: Flow<Boolean> = ds.data.map { prefs ->
        prefs[KEY_NOTIFICATIONS_ENABLED] ?: true
    }

    suspend fun setNotificationsEnabled(enabled: Boolean) {
        ds.edit { prefs -> prefs[KEY_NOTIFICATIONS_ENABLED] = enabled }
    }

    val bluetoothNotifyFlow: Flow<Boolean> = ds.data.map { it[KEY_BLUETOOTH_NOTIFY] ?: true }

    suspend fun setBluetoothNotify(enabled: Boolean) {
        ds.edit { it[KEY_BLUETOOTH_NOTIFY] = enabled }
    }

    suspend fun setNotificationTone(uri: String) {
        ds.edit { it[KEY_NOTIFICATION_TONE] = uri }
    }
}

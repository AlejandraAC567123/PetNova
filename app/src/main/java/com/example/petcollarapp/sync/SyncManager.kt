package com.example.petcollarapp.sync

import android.content.Context
import com.example.petcollarapp.data.repository.SyncRepository
import com.example.petcollarapp.utils.NetworkUtils
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SyncManager(
    private val context: Context,
    private val repo: SyncRepository
) {
    fun trySyncNow() {
        if (!NetworkUtils.isConnected(context)) return
        CoroutineScope(Dispatchers.IO).launch {
            repo.syncAll()
        }
    }

    // Optionally schedule periodic sync using WorkManager
}

package com.example.petcollarapp.ui.screens.notifications

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.petcollarapp.ui.viewmodels.SettingsViewModel

@Composable
fun NotificationSettingsScreen(vm: SettingsViewModel) {
    val enabled by vm.notificationsEnabled.collectAsState()
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Notificaciones", style = MaterialTheme.typography.h6)
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            Text("Activar notificaciones")
            Spacer(Modifier.weight(1f))
            Switch(checked = enabled, onCheckedChange = { vm.setNotificationsEnabled(it) })
        }
        // more preferences (tone, bluetooth notify) following similar flow-state approach...
    }
}

package com.example.petcollarapp.ui.screens

import android.Manifest
import android.app.TimePickerDialog
import android.content.Intent
import android.net.Uri
import android.provider.MediaStore
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.petcollarapp.data.Alarm
import com.example.petcollarapp.ui.viewmodel.AlarmViewModel
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlarmScreen(navController: NavController) {
    val context = LocalContext.current
    val vm = remember { AlarmViewModel(context) }
    val alarms by vm.alarmsFlow.collectAsState(initial = emptyList())

    var showEditor by remember { mutableStateOf(false) }
    var editingAlarm by remember { mutableStateOf<Alarm?>(null) }

    // Launcher to pick audio
    val pickAudioLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        // will be handled in editor dialog via state passed
        // we will use a mutable state - see editor below
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Alarmas") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                editingAlarm = null
                showEditor = true
            }) {
                Icon(Icons.Default.Add, contentDescription = "Agregar alarma")
            }
        }
    ) { padding ->
        if (alarms.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("No hay alarmas")
            }
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize().padding(padding).padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(alarms) { alarm ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Row(modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Column {
                                Text(alarm.name, style = MaterialTheme.typography.titleMedium)
                                Text(String.format("%02d:%02d", alarm.hour, alarm.minute), style = MaterialTheme.typography.bodyMedium)
                            }
                            Row {
                                Switch(checked = alarm.enabled, onCheckedChange = {
                                    val updated = alarm.copy(enabled = it)
                                    vm.updateAlarm(updated)
                                })
                                Spacer(modifier = Modifier.width(8.dp))
                                TextButton(onClick = { editingAlarm = alarm; showEditor = true }) { Text("Editar") }
                                TextButton(onClick = { vm.deleteAlarm(alarm) }) { Text("Eliminar") }
                            }
                        }
                    }
                }
            }
        }

        if (showEditor) {
            AlarmEditorDialog(
                initial = editingAlarm,
                onDismiss = { showEditor = false },
                onSave = { alarm ->
                    if (alarm.id == 0L) {
                        vm.createAlarm(alarm) { /* id*/ }
                    } else {
                        vm.updateAlarm(alarm)
                    }
                    showEditor = false
                }
            )
        }
    }
}

@Composable
fun AlarmEditorDialog(initial: Alarm?, onDismiss: ()->Unit, onSave: (Alarm)->Unit) {
    val context = LocalContext.current
    var name by remember { mutableStateOf(initial?.name ?: "") }
    var hour by remember { mutableStateOf(initial?.hour ?: 7) }
    var minute by remember { mutableStateOf(initial?.minute ?: 0) }
    var repeatMask by remember { mutableStateOf(initial?.repeatDaysMask ?: 0) }
    var audioUri by remember { mutableStateOf<Uri?>(initial?.audioUri?.let { Uri.parse(it) }) }
    var enabled by remember { mutableStateOf(initial?.enabled ?: true) }

    val pickAudio = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        if (uri != null) audioUri = uri
    }

    // Simple recorder omitted for brevity; recommend to implement MediaRecorder flow in production
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initial == null) "Crear alarma" else "Editar alarma") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nombre") })
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("Hora: ${String.format("%02d:%02d", hour, minute)}")
                    Spacer(Modifier.width(8.dp))
                    Button(onClick = {
                        // open TimePickerDialog
                        val cal = Calendar.getInstance()
                        TimePickerDialog(context, { _, h, m ->
                            hour = h; minute = m
                        }, hour, minute, true).show()
                    }) { Text("Seleccionar hora") }
                }
                Row {
                    Button(onClick = { pickAudio.launch("audio/*") }) { Text("Seleccionar audio") }
                    Spacer(Modifier.width(8.dp))
                    Text(audioUri?.lastPathSegment ?: "No audio")
                }
                // Simple repeat UI: show toggles for days
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    val days = listOf("D","L","M","X","J","V","S")
                    days.forEachIndexed { idx, d ->
                        val bit = 1 shl idx
                        val checked = (repeatMask and bit) != 0
                        FilterChip(selected = checked, onClick = {
                            repeatMask = if (checked) repeatMask and bit.inv() else repeatMask or bit
                        }, label = { Text(d) })
                    }
                }
                Row {
                    Text("Habilitada")
                    Switch(checked = enabled, onCheckedChange = { enabled = it })
                }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                if (name.isBlank()) return@TextButton
                val alarm = Alarm(
                    id = initial?.id ?: 0L,
                    owner = null,
                    name = name,
                    hour = hour,
                    minute = minute,
                    repeatDaysMask = repeatMask,
                    audioUri = audioUri?.toString(),
                    enabled = enabled
                )
                onSave(alarm)
            }) { Text("Guardar") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}

package com.example.petcollarapp.ui.screens.schedule

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.petcollarapp.data.local.entities.Routine
import com.example.petcollarapp.ui.viewmodels.ScheduleViewModel
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun ScheduleScreen(viewModel: ScheduleViewModel, onOpenRoutine: (Long) -> Unit, onCreate: () -> Unit) {
    val routines by viewModel.routinesFlow.collectAsState()
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Rutinas") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = { onCreate() }) { Text("+") }
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).fillMaxSize()) {
            items(routines.size) { idx ->
                val r = routines[idx]
                Card(modifier = Modifier.padding(8.dp).fillMaxWidth()) {
                    Row(modifier = Modifier.padding(16.dp)) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = r.title, style = MaterialTheme.typography.h6)
                            Text(text = r.description ?: "")
                            Text(text = SimpleDateFormat("HH:mm dd/MM", Locale.getDefault()).format(Date(r.timeMillis)))
                        }
                        Button(onClick = { onOpenRoutine(r.id) }) { Text("Editar") }
                    }
                }
            }
        }
    }
}

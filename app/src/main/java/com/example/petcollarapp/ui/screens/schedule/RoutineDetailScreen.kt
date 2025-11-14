package com.example.petcollarapp.ui.screens.schedule

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.petcollarapp.data.local.entities.Routine
import com.example.petcollarapp.ui.viewmodels.ScheduleViewModel
import kotlinx.coroutines.launch

@Composable
fun RoutineDetailScreen(viewModel: ScheduleViewModel, routineId: Long?, onDone: () -> Unit) {
    var title by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    var timeMillis by remember { mutableStateOf(System.currentTimeMillis()) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(routineId) {
        if (routineId != null) {
            val r = viewModel.getRoutineSync(routineId) // implement helper in VM if needed
            if (r != null) {
                title = r.title
                desc = r.description ?: ""
                timeMillis = r.timeMillis
            }
        }
    }

    Scaffold(topBar = { TopAppBar(title = { Text(if (routineId==null) "Nueva rutina" else "Editar rutina") })}) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Título") })
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = desc, onValueChange = { desc = it }, label = { Text("Descripción") })
            Spacer(modifier = Modifier.height(8.dp))
            // For time selection you can open a TimePickerDialog (platform-specific) - simplified for now:
            Button(onClick = {
                // set timeMillis to now + 1min for testing
                timeMillis = System.currentTimeMillis() + 60_000
            }) { Text("Seleccionar hora (demo)") }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = {
                val r = Routine(
                    petId = 1,
                    title = title,
                    description = if (desc.isBlank()) null else desc,
                    timeMillis = timeMillis,
                    repeatRule = "DAILY",
                    enabled = true
                )
                scope.launch {
                    viewModel.createRoutine(r)
                    onDone()
                }
            }) { Text("Guardar") }
        }
    }
}

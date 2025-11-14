package com.example.petcollarapp.ui.screens.profile

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.petcollarapp.ui.viewmodels.ProfileViewModel
import kotlinx.coroutines.launch

@Composable
fun EditProfileScreen(vm: ProfileViewModel, onDone: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        val user = vm.getUser()
        user?.let {
            name = it.name ?: ""
            email = it.email ?: ""
        }
    }

    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nombre") })
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") })
        Spacer(Modifier.height(16.dp))
        Button(onClick = {
            scope.launch {
                vm.updateUser(vm.getUserSync()?.copy(name = name, email = email) ?: com.example.petcollarapp.data.User(name = name, email = email))
                onDone()
            }
        }) { Text("Guardar") }
    }
}

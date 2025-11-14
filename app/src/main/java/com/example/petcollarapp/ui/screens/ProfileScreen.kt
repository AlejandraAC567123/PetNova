package com.example.petcollarapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.petcollarapp.data.SessionManager
import com.example.petcollarapp.data.User
import com.example.petcollarapp.data.UserDao
import kotlinx.coroutines.launch

@Composable
fun ProfileScreen(
    session: SessionManager,
    userDao: UserDao
) {
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    val username = session.getLogin()
    var user by remember { mutableStateOf<User?>(null) }

    LaunchedEffect(username) {
        username?.let {
            user = userDao.findByUsername(it)
        }
    }

    var usernameState by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    LaunchedEffect(user) {
        user?.let {
            usernameState = it.username
            password = it.password
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Perfil de Usuario",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = usernameState,
                onValueChange = { usernameState = it },
                label = { Text("Nombre de usuario") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    scope.launch {
                        user?.let {
                            val updatedUser = it.copy(
                                username = usernameState,
                                password = password
                            )
                            userDao.registerUser(updatedUser)
                            user = updatedUser
                            snackbarHostState.showSnackbar("Datos actualizados correctamente ✅")
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar cambios")
            }
        }
    }
}

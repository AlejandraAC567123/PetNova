package com.example.petcollarapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.petcollarapp.data.Pet
import com.example.petcollarapp.data.PetDao
import com.example.petcollarapp.data.SessionManager
import kotlinx.coroutines.launch

@Composable
fun DashboardScreen(
    navController: NavController,
    session: SessionManager,
    petDao: PetDao
) {
    val scope = rememberCoroutineScope()
    val username = session.getLogin()
    var pet by remember { mutableStateOf<Pet?>(null) }

    // Cargar la mascota del usuario actual
    LaunchedEffect(username) {
        scope.launch {
            val pets = petDao.getPetsByOwner(username ?: "")
            if (pets.isNotEmpty()) {
                pet = pets.first()
            }
        }
    }

    if (pet == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    } else {
        var name by remember { mutableStateOf(pet!!.name) }
        var species by remember { mutableStateOf(pet!!.species) }
        var breed by remember { mutableStateOf(pet!!.breed) }
        var age by remember { mutableStateOf(pet!!.age.toString()) }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Información de tu mascota", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Nombre") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = species,
                onValueChange = { species = it },
                label = { Text("Especie") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = breed,
                onValueChange = { breed = it },
                label = { Text("Raza") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = age,
                onValueChange = { age = it },
                label = { Text("Edad (en años)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(onClick = {
                scope.launch {
                    val updatedPet = pet!!.copy(
                        name = name,
                        species = species,
                        breed = breed,
                        age = age.toIntOrNull() ?: 0
                    )
                    petDao.updatePet(updatedPet)
                    pet = updatedPet
                    SnackbarHostState().showSnackbar("Datos de la mascota actualizados")
                }
            }) {
                Text("Guardar cambios")
            }
        }
    }
}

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
import kotlinx.coroutines.launch

@Composable
fun RegisterPetScreen(
    navController: NavController,
    username: String,
    petDao: PetDao,
    onPetRegistered: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var species by remember { mutableStateOf("") }
    var breed by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Text("Registro de Mascota", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nombre") })
        OutlinedTextField(value = species, onValueChange = { species = it }, label = { Text("Especie") })
        OutlinedTextField(value = breed, onValueChange = { breed = it }, label = { Text("Raza") })
        OutlinedTextField(value = age, onValueChange = { age = it }, label = { Text("Edad") })

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            scope.launch {
                if (name.isNotBlank() && species.isNotBlank() && breed.isNotBlank() && age.isNotBlank()) {
                    val pet = Pet(
                        ownerUsername = username,
                        name = name,
                        species = species,
                        breed = breed,
                        age = age.toInt(),
                        description = ""
                    )
                    petDao.insertPet(pet)
                    onPetRegistered() // 🔹 Aquí llamamos al callback en vez de navegar directamente
                }
            }
        }) {
            Text("Registrar Mascota")
        }
    }
}

package com.example.petcollarapp.ui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.petcollarapp.data.PetDao
import com.example.petcollarapp.data.SessionManager
import com.example.petcollarapp.data.UserDao
import com.example.petcollarapp.ui.components.BottomNavBar
import com.example.petcollarapp.ui.screens.AlarmScreen
import com.example.petcollarapp.ui.screens.ZoneScreen

@Composable
fun MainScreen(
    navController: NavController, // principal
    petDao: PetDao,
    session: SessionManager,
    userDao: UserDao // 👈 agregado aquí
) {
    val innerNavController: NavHostController = rememberNavController()

    Scaffold(
        bottomBar = { BottomNavBar(navController = innerNavController) }
    ) { innerPadding ->
        MainNavGraph(
            navController = navController,
            innerNavController = innerNavController,
            petDao = petDao,
            session = session,
            userDao = userDao, // 👈 y aquí también
            paddingValues = innerPadding
        )
    }
}

@Composable
fun MainNavGraph(
    navController: NavController,
    innerNavController: NavHostController,
    petDao: PetDao,
    session: SessionManager,
    userDao: UserDao, // 👈 agregado aquí
    paddingValues: PaddingValues
) {
    NavHost(
        navController = innerNavController,
        startDestination = "home",
        modifier = Modifier.padding(paddingValues)
    ) {
        composable("home") {
            HomeScreen(petDao = petDao)
        }
        composable("panel") {
            DashboardScreen(navController = innerNavController, session = session, petDao = petDao)
        }
        composable("collar") {
            CollarScreen(navController = innerNavController)
        }
        composable("profile") {
            ProfileScreen(session = session, userDao = userDao) // ✅ ya funciona
        }
        composable("settings") {
            SettingsScreen(navController = navController, session = session)
        }
        composable("alarms") {
            AlarmScreen(innerNavController)
        }
        composable("zones") {
            ZoneScreen(innerNavController)
        }
    }
}


package com.example.petcollarapp.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState

// Modelo de cada ítem de navegación
data class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
)

// Lista de ítems del menú inferior
val bottomNavItems = listOf(
    BottomNavItem("home", "Inicio", Icons.Default.Home),
    BottomNavItem("panel", "Panel", Icons.Default.Dashboard),
    BottomNavItem("collar", "Collar", Icons.Default.Watch),
    BottomNavItem("profile", "Perfil", Icons.Default.Person),
    BottomNavItem("settings", "Ajustes", Icons.Default.Settings)
)

@Composable
fun BottomNavBar(navController: NavController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar {
        bottomNavItems.forEach { item ->
            NavigationBarItem(
                selected = currentRoute == item.route,
                onClick = {
                    if (currentRoute != item.route) {
                        navController.navigate(item.route) {
                            launchSingleTop = true
                            restoreState = true
                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                        }
                    }
                },
                icon = { Icon(item.icon, contentDescription = item.title) },
                label = { Text(item.title) }
            )
        }
    }
}


package com.example.petcollarapp.navigation

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.NavHostController
import com.example.petcollarapp.data.AppDatabase
import com.example.petcollarapp.data.SessionManager
import com.example.petcollarapp.data_store.PreferenceManager
import com.example.petcollarapp.notifications.NotificationHelper
import com.example.petcollarapp.bluetooth.BluetoothManager
import com.example.petcollarapp.sync.SyncManager
import com.example.petcollarapp.ui.screens.schedule.ScheduleScreen
import com.example.petcollarapp.ui.screens.schedule.RoutineDetailScreen
import com.example.petcollarapp.ui.screens.help.HelpGuideScreen
import com.example.petcollarapp.ui.screens.help.DeviceConfigScreen
import com.example.petcollarapp.ui.screens.webview.WebViewScreen
import com.example.petcollarapp.ui.screens.recommendations.RecommendationsScreen
import com.example.petcollarapp.ui.screens.notifications.NotificationSettingsScreen
import com.example.petcollarapp.ui.screens.*
import com.example.petcollarapp.ui.viewmodels.ScheduleViewModel
import com.example.petcollarapp.data.repository.RoutineRepository

@Composable
fun AppNavGraph(
    navController: NavHostController,
    context: Context,
    preferenceManager: PreferenceManager,
    notificationHelper: NotificationHelper,
    bluetoothManager: BluetoothManager,
    syncManager: SyncManager
) {
    val db = AppDatabase.getDatabase(context)
    val userDao = db.userDao()
    val petDao = db.petDao()
    val routineDao = db.routineDao()
    val routineRepo = RoutineRepository(routineDao)
    val session = SessionManager(context)

    val startDestination = if (session.getLogin() != null) "main" else "welcome"

    NavHost(navController = navController, startDestination = startDestination) {

        composable("welcome") {
            WelcomeScreen(navController = navController)
        }

        composable("login") {
            LoginScreen(
                userDao = userDao,
                navController = navController,
                session = session,
                onLoginSuccess = { username ->
                    session.saveLogin(username)
                    navController.navigate("main") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }

        composable("register") {
            RegisterScreen(
                userDao = userDao,
                navController = navController,
                session = session,
                onRegisterSuccess = { username ->
                    navController.navigate("register_pet/$username") {
                        popUpTo("register") { inclusive = true }
                    }
                },
                onCancel = { navController.popBackStack() }
            )
        }

        composable(
            route = "register_pet/{username}",
            arguments = listOf(navArgument("username") { type = NavType.StringType })
        ) { backStackEntry ->
            val username = backStackEntry.arguments?.getString("username") ?: ""
            RegisterPetScreen(
                navController = navController,
                username = username,
                petDao = petDao,
                onPetRegistered = {
                    navController.navigate("main") {
                        popUpTo("register_pet/$username") { inclusive = true }
                    }
                }
            )
        }

        composable("main") {
            MainScreen(
                navController = navController,
                petDao = petDao,
                session = session,
                userDao = userDao
            )
        }

        // --- Rutinas (H.13, H.14, H.18)
        composable("schedule") {
            val vm = ScheduleViewModel(routineRepo)
            ScheduleScreen(
                viewModel = vm,
                onOpenRoutine = { id -> navController.navigate("routine/$id") },
                onCreate = { navController.navigate("routine/new") }
            )
        }

        composable(
            route = "routine/{id}",
            arguments = listOf(navArgument("id") { type = NavType.LongType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getLong("id")
            val vm = ScheduleViewModel(routineRepo)
            RoutineDetailScreen(
                viewModel = vm,
                routineId = id,
                onDone = { navController.popBackStack() }
            )
        }

        composable("routine/new") {
            val vm = ScheduleViewModel(routineRepo)
            RoutineDetailScreen(
                viewModel = vm,
                routineId = null,
                onDone = { navController.popBackStack() }
            )
        }

        // --- Ayuda y Configuración del dispositivo (H.41, H.42)
        composable("help/guide") { HelpGuideScreen() }
        composable("help/device") { DeviceConfigScreen(bluetoothManager = bluetoothManager) }

        // --- WebView (H.53, H.54)
        composable("webview") {
            WebViewScreen(url = "https://petnova.example.com")
        }

        // --- Recomendaciones (H.50)
        composable("recommendations") { RecommendationsScreen() }

        // --- Ajustes de Notificaciones (H.20)
        composable("settings/notifications") { NotificationSettingsScreen() }

        // --- Rutas básicas ya existentes ---
        composable("collar") { CollarScreen(navController = navController) }
        composable("alarms") { AlarmScreen(navController = navController) }
        composable("zones") { ZoneScreen(navController = navController) }
        composable("map") { MapScreen(navController = navController) }
    }
}

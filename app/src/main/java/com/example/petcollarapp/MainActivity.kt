package com.example.petcollarapp

import android.Manifest
import android.bluetooth.BluetoothAdapter
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.navigation.compose.rememberNavController
import com.example.petcollarapp.data.AppDatabase
import com.example.petcollarapp.data.SessionManager
import com.example.petcollarapp.data_store.PreferenceManager
import com.example.petcollarapp.navigation.AppNavGraph
import com.example.petcollarapp.notifications.NotificationHelper
import com.example.petcollarapp.bluetooth.BluetoothReceiver
import com.example.petcollarapp.bluetooth.BluetoothManager
import com.example.petcollarapp.sync.SyncManager
import com.example.petcollarapp.ui.theme.PetCollarAppTheme

class MainActivity : ComponentActivity() {

    // Launcher para pedir permiso de notificaciones (Android 13+)
    private val requestPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted: Boolean ->
            if (!isGranted) {
                android.util.Log.w("MainActivity", "🚫 Permiso de notificaciones no concedido")
            } else {
                android.util.Log.d("MainActivity", "✅ Permiso de notificaciones concedido")
            }
        }

    // Componentes manejados por la Activity
    private lateinit var notificationHelper: NotificationHelper
    private lateinit var preferenceManager: PreferenceManager
    private lateinit var bluetoothManager: BluetoothManager
    private lateinit var bluetoothReceiver: BluetoothReceiver
    private lateinit var syncManager: SyncManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Pedir permiso en Android 13+ (API 33 o superior)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            when (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)) {
                PackageManager.PERMISSION_GRANTED -> {
                    android.util.Log.d("MainActivity", "✅ Ya tiene permiso de notificaciones")
                }
                else -> {
                    requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                }
            }
        }

        // Inicializar singletons / helpers sencillos
        notificationHelper = NotificationHelper(applicationContext)
        notificationHelper.createChannel() // crea canal de notificaciones

        preferenceManager = PreferenceManager(applicationContext)

        // Bluetooth
        bluetoothReceiver = BluetoothReceiver(notificationHelper)
        bluetoothManager = BluetoothManager(applicationContext, bluetoothReceiver)

        // DB + repos para SyncManager (retrofit dependerá de tu implementation; SyncManager usa SyncRepository)
        val db = AppDatabase.getDatabase(applicationContext)
        // Crea acá el SyncManager con un SyncRepository real cuando tengas Retrofit inicializado.
        syncManager = SyncManager(applicationContext, /* syncRepository: to be injected later */)

        setContent {
            PetCollarAppTheme {
                val navController = rememberNavController()
                AppNavGraph(
                    navController = navController,
                    context = this,
                    preferenceManager = preferenceManager,
                    notificationHelper = notificationHelper,
                    bluetoothManager = bluetoothManager,
                    syncManager = syncManager
                )
            }
        }
    }

    override fun onStart() {
        super.onStart()
        // Registrar receiver dinámico para detectar conexión Bluetooth
        bluetoothManager.register()
    }

    override fun onStop() {
        super.onStop()
        // Evitar leaks: desregistrar receiver
        bluetoothManager.unregister()
    }
}

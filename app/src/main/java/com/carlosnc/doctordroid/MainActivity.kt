package com.carlosnc.doctordroid

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.net.toUri
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.compose.rememberNavController
import com.carlosnc.doctordroid.services.FloatingMonitorService
import com.carlosnc.doctordroid.navigation.AppNavHost
import com.carlosnc.doctordroid.ui.theme.DoctordroidTheme

class MainActivity : ComponentActivity() {

    private var isMonitorActive by mutableStateOf(false)

    private val overlayPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) {
        if (Settings.canDrawOverlays(this)) {
            startFloatingMonitor()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        isMonitorActive = FloatingMonitorService.isRunning
        
        setContent {
            DoctordroidTheme {
                MainScreen(
                    isMonitorActive = isMonitorActive,
                    onToggleFloatingMonitor = {
                        if (isMonitorActive) {
                            stopFloatingMonitor()
                        } else {
                            checkOverlayPermissionAndStart()
                        }
                    }
                )
            }
        }
    }

    private fun checkOverlayPermissionAndStart() {
        if (!Settings.canDrawOverlays(this)) {
            val intent = Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                "package:$packageName".toUri()
            )
            overlayPermissionLauncher.launch(intent)
        } else {
            startFloatingMonitor()
        }
    }

    private fun startFloatingMonitor() {
        val intent = Intent(this, FloatingMonitorService::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(intent)
        } else {
            startService(intent)
        }
        isMonitorActive = true
    }

    private fun stopFloatingMonitor() {
        val intent = Intent(this, FloatingMonitorService::class.java)
        stopService(intent)
        isMonitorActive = false
    }
}

@Composable
fun MainScreen(
    isMonitorActive: Boolean,
    onToggleFloatingMonitor: () -> Unit
) {
    val navController = rememberNavController()
    Surface(
        modifier = androidx.compose.ui.Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        AppNavHost(
            navController = navController,
            isMonitorActive = isMonitorActive,
            onToggleFloatingMonitor = onToggleFloatingMonitor
        )
    }
}

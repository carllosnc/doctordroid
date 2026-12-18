package com.carlosnc.doctordroid.navigation

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.carlosnc.doctordroid.modules.audio.AudioScreen
import com.carlosnc.doctordroid.modules.battery.BatteryScreen
import com.carlosnc.doctordroid.modules.camera.CameraScreen
import com.carlosnc.doctordroid.modules.cpu.CpuScreen
import com.carlosnc.doctordroid.modules.device.DeviceScreen
import com.carlosnc.doctordroid.modules.gpu.GpuScreen
import com.carlosnc.doctordroid.modules.health.HealthCheckScreen
import com.carlosnc.doctordroid.modules.memory.MemoryScreen
import com.carlosnc.doctordroid.modules.network.NetworkScreen
import com.carlosnc.doctordroid.modules.storage.StorageScreen
import com.carlosnc.doctordroid.modules.temperature.TemperatureScreen
import com.carlosnc.doctordroid.modules.cleaner.FileAnalysisScreen
import com.carlosnc.doctordroid.screens.DeviceResumeScreen
import com.carlosnc.doctordroid.screens.HomeScreen
import com.carlosnc.doctordroid.screens.QuickControlScreen
import kotlinx.serialization.Serializable

private const val NAV_ANIM_DURATION = 350
private val IosEase = CubicBezierEasing(0.2833f, 0.99f, 0.31833f, 0.99f)

@Serializable
object Home

@Serializable
object Storage

@Serializable
object Memory

@Serializable
object Battery

@Serializable
object Cpu

@Serializable
object Gpu

@Serializable
object Camera

@Serializable
object Device

@Serializable
object Temperature

@Serializable
object Network

@Serializable
object Audio

@Serializable
object QuickControl

@Serializable
object HealthCheck

@Serializable
object DeviceResume

@Serializable
object FileAnalysis

@Composable
fun AppNavHost(
    navController: NavHostController,
    isMonitorActive: Boolean,
    onToggleFloatingMonitor: () -> Unit,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Home,
        modifier = modifier,
        enterTransition = {
            slideInHorizontally(
                initialOffsetX = { fullWidth -> fullWidth },
                animationSpec = tween(NAV_ANIM_DURATION, easing = IosEase)
            )
        },
        exitTransition = {
            slideOutHorizontally(
                targetOffsetX = { fullWidth -> -fullWidth / 4 },
                animationSpec = tween(NAV_ANIM_DURATION, easing = IosEase)
            ) + fadeOut(
                targetAlpha = 0.85f,
                animationSpec = tween(NAV_ANIM_DURATION, easing = IosEase)
            )
        },
        popEnterTransition = {
            slideInHorizontally(
                initialOffsetX = { fullWidth -> -fullWidth / 4 },
                animationSpec = tween(NAV_ANIM_DURATION, easing = IosEase)
            ) + fadeIn(
                initialAlpha = 0.85f,
                animationSpec = tween(NAV_ANIM_DURATION, easing = IosEase)
            )
        },
        popExitTransition = {
            slideOutHorizontally(
                targetOffsetX = { fullWidth -> fullWidth },
                animationSpec = tween(NAV_ANIM_DURATION, easing = IosEase)
            )
        }
    ) {
        composable<Home> {
            HomeScreen(
                isMonitorActive = isMonitorActive,
                onStorageClick = { navController.navigate(Storage) },
                onMemoryClick = { navController.navigate(Memory) },
                onBatteryClick = { navController.navigate(Battery) },
                onCpuClick = { navController.navigate(Cpu) },
                onGpuClick = { navController.navigate(Gpu) },
                onCameraClick = { navController.navigate(Camera) },
                onDeviceClick = { navController.navigate(Device) },
                onTemperatureClick = { navController.navigate(Temperature) },
                onNetworkClick = { navController.navigate(Network) },
                onAudioClick = { navController.navigate(Audio) },
                onQuickControlClick = { navController.navigate(QuickControl) },
                onHealthCheckClick = { navController.navigate(HealthCheck) },
                onDeviceResumeClick = { navController.navigate(DeviceResume) },
                onFileAnalysisClick = { navController.navigate(FileAnalysis) },
                onToggleFloatingMonitor = onToggleFloatingMonitor
            )
        }
        composable<QuickControl> {
            QuickControlScreen(onBackClick = { navController.popBackStack() })
        }
        composable<Storage> {
            StorageScreen(onBackClick = { navController.popBackStack() })
        }
        composable<Memory> {
            MemoryScreen(onBackClick = { navController.popBackStack() })
        }
        composable<Battery> {
            BatteryScreen(onBackClick = { navController.popBackStack() })
        }
        composable<Cpu> {
            CpuScreen(onBackClick = { navController.popBackStack() })
        }
        composable<Gpu> {
            GpuScreen(onBackClick = { navController.popBackStack() })
        }
        composable<Camera> {
            CameraScreen(onBackClick = { navController.popBackStack() })
        }
        composable<Device> {
            DeviceScreen(onBackClick = { navController.popBackStack() })
        }
        composable<Temperature> {
            TemperatureScreen(onBackClick = { navController.popBackStack() })
        }
        composable<Network> {
            NetworkScreen(onBackClick = { navController.popBackStack() })
        }
        composable<Audio> {
            AudioScreen(onBackClick = { navController.popBackStack() })
        }
        composable<HealthCheck> {
            HealthCheckScreen(onBackClick = { navController.popBackStack() })
        }
        composable<DeviceResume> {
            DeviceResumeScreen(onBackClick = { navController.popBackStack() })
        }
        composable<FileAnalysis> {
            FileAnalysisScreen(onBackClick = { navController.popBackStack() })
        }
    }
}

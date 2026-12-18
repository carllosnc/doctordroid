package com.carlosnc.doctordroid.modules.device

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class DeviceUiState(
    val deviceInfo: DeviceInfo = DeviceInfo("", "", ""),
    val hardwareInfo: HardwareInfo = HardwareInfo("—", "—", "—", "—", "—", "—", "—", "—"),
    val systemInfo: SystemInfo = SystemInfo("—", "—")
)

class DeviceViewModel(application: Application) : AndroidViewModel(application) {

    private val _uiState = MutableStateFlow(DeviceUiState())
    val uiState: StateFlow<DeviceUiState> = _uiState.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch(Dispatchers.IO) {
            _uiState.value = DeviceUiState(
                deviceInfo = getDeviceInfo(),
                hardwareInfo = getHardwareInfo(getApplication()),
                systemInfo = getSystemInfo()
            )
        }
    }
}

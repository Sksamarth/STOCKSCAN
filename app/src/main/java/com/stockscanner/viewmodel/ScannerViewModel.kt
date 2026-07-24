package com.stockscanner.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.stockscanner.notification.StockNotificationManager
import com.stockscanner.repository.ScanRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import java.io.IOException
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException

import java.time.LocalDate
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow

enum class ScanMode {
    PATTERN, CUSTOM_MOVEMENT
}

enum class MovementDirection(val label: String) {
    UPSIDE("📈 Upside"),
    DOWNSIDE("📉 Downside"),
    BOTH("↕️ Both")
}

data class ScannerUiState(
    val loading: Boolean = false,
    val message: String? = null,
    val selectedDate: LocalDate = LocalDate.now(),
    val activeTimeframe: String = "",
    val scanMode: ScanMode = ScanMode.PATTERN,
    val startDate: LocalDate = LocalDate.now().minusMonths(1),
    val endDate: LocalDate = LocalDate.now(),
    val percentage: String = "10",
    val movementDirection: MovementDirection = MovementDirection.UPSIDE,
    val stockUniverse: String = "NIFTY_50",
    val volumeEnabled: Boolean = false,
    val targetVolume: String = "100000",
    val movementEnabled: Boolean = true
)

sealed class ScannerUiEvent {
    data object NavigateToResults : ScannerUiEvent()
}

@HiltViewModel
class ScannerViewModel @Inject constructor(
    private val repository: ScanRepository,
    private val notificationManager: StockNotificationManager
) : ViewModel() {
    private val _state = MutableStateFlow(ScannerUiState())
    val state: StateFlow<ScannerUiState> = _state.asStateFlow()

    private val _events = MutableSharedFlow<ScannerUiEvent>()
    val events: SharedFlow<ScannerUiEvent> = _events.asSharedFlow()

    private var scanJob: kotlinx.coroutines.Job? = null

    init {
        viewModelScope.launch {
            repository.observeSettings().collect { settings ->
                _state.value = _state.value.copy(activeTimeframe = settings.timeframe.label)
            }
        }
        viewModelScope.launch {
            repository.scanMessage.collect { msg ->
                _state.value = _state.value.copy(message = msg)
            }
        }
    }

    fun onDateSelected(date: LocalDate) {
        _state.value = _state.value.copy(selectedDate = date)
    }

    fun setScanMode(mode: ScanMode) {
        _state.value = _state.value.copy(scanMode = mode)
    }

    fun setStartDate(date: LocalDate) {
        _state.value = _state.value.copy(startDate = date)
    }

    fun setEndDate(date: LocalDate) {
        _state.value = _state.value.copy(endDate = date)
    }

    fun setPercentage(pct: String) {
        _state.value = _state.value.copy(percentage = pct)
    }

    fun setMovementDirection(dir: MovementDirection) {
        _state.value = _state.value.copy(movementDirection = dir)
    }

    fun setStockUniverse(universe: String) {
        _state.value = _state.value.copy(stockUniverse = universe)
    }

    fun setVolumeEnabled(enabled: Boolean) {
        _state.value = _state.value.copy(volumeEnabled = enabled)
    }

    fun setTargetVolume(volume: String) {
        _state.value = _state.value.copy(targetVolume = volume)
    }

    fun setMovementEnabled(enabled: Boolean) {
        _state.value = _state.value.copy(movementEnabled = enabled)
    }

    fun runScan() {
        scanJob = viewModelScope.launch {
            val uiState = _state.value
            
            if (uiState.scanMode == ScanMode.PATTERN) {
                val scanDate = uiState.selectedDate
                // Validate: Cannot scan future dates
                if (scanDate.isAfter(com.stockscanner.utils.DateTimeUtils.todayIst())) {
                    _state.value = _state.value.copy(
                        loading = false, 
                        message = "Error: Future dates cannot be scanned."
                    )
                    return@launch
                }
            } else {
                if (uiState.endDate.isBefore(uiState.startDate)) {
                    _state.value = _state.value.copy(
                        loading = false,
                        message = "Error: End date cannot be before start date."
                    )
                    return@launch
                }
            }

            _state.value = _state.value.copy(loading = true, message = null)
            try {
                val settings = repository.getSettings()
                val results = if (uiState.scanMode == ScanMode.PATTERN) {
                    repository.runScan(uiState.selectedDate)
                } else {
                    repository.runCustomScan(
                        startDate = uiState.startDate,
                        endDate = uiState.endDate,
                        targetPercentage = uiState.percentage.toDoubleOrNull() ?: 0.0,
                        direction = uiState.movementDirection,
                        universeType = uiState.stockUniverse,
                        volumeThreshold = if (uiState.volumeEnabled) uiState.targetVolume.toLongOrNull() else null,
                        movementEnabled = uiState.movementEnabled
                    )
                }
                
                if (settings.notificationsEnabled) {
                    notificationManager.notifyNewResults(
                        results = results,
                        sound = settings.soundEnabled,
                        vibration = settings.vibrationEnabled
                    )
                }
                
                val completedMsg = if (uiState.scanMode == ScanMode.PATTERN) {
                    "Scan complete for ${uiState.selectedDate}: ${results.size} result(s)"
                } else {
                    "Scan complete: ${results.size} result(s) found between ${uiState.startDate} and ${uiState.endDate}"
                }

                _state.value = _state.value.copy(loading = false, message = completedMsg)
                
                // Show completion message then emit navigation event
                kotlinx.coroutines.delay(1000)
                _events.emit(ScannerUiEvent.NavigateToResults)
            } catch (ce: kotlinx.coroutines.CancellationException) {
                _state.value = _state.value.copy(loading = false, message = "Scan stopped by user.")
            } catch (io: IOException) {
                _state.value = _state.value.copy(loading = false, message = "No internet connection.")
            } catch (http: HttpException) {
                val errorBody = http.response()?.errorBody()?.string()
                _state.value = _state.value.copy(loading = false, message = "Scan failed: $errorBody")
            } catch (e: Exception) {
                _state.value = _state.value.copy(loading = false, message = "Error: ${e.message}")
            } finally {
                scanJob = null
            }
        }
    }

    fun stopScan() {
        scanJob?.cancel()
    }
}

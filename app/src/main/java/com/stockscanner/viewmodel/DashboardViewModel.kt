package com.stockscanner.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.stockscanner.model.PatternType
import com.stockscanner.repository.AuthRepository
import com.stockscanner.repository.ScanRepository
import com.stockscanner.worker.ScannerWorkScheduler
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class DashboardUiState(
    val userName: String = "",
    val isConnected: Boolean = true,
    val today: String = "",
    val lastScanTime: String = "Never",
    val hammerCount: Int = 0,
    val invertedHammerCount: Int = 0,
    val pinBarCount: Int = 0,
    val shootingStarCount: Int = 0,
    val emaCrossoverCount: Int = 0,
    val macdCrossoverCount: Int = 0,
    val breakoutCount: Int = 0,
    val gapCount: Int = 0,
    val volumeSpikeCount: Int = 0,
    val firstFiveRedCount: Int = 0,
    val updateUrl: String? = null
)

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val scanRepository: ScanRepository,
    private val scheduler: ScannerWorkScheduler,
    private val updateManager: com.stockscanner.utils.UpdateManager
) : ViewModel() {
    private val _state = MutableStateFlow(DashboardUiState())
    val state: StateFlow<DashboardUiState> = _state.asStateFlow()

    init {
        scheduler.scheduleDefaultWorkers()
        refresh()
        checkForUpdates()
    }

    private fun checkForUpdates() {
        viewModelScope.launch {
            val url = updateManager.checkForUpdates()
            _state.value = _state.value.copy(updateUrl = url)
        }
    }

    fun openUpdateLink() {
        _state.value.updateUrl?.let {
            updateManager.openUpdateLink(it)
        }
    }

    fun refresh() {
        viewModelScope.launch {
            val settings = scanRepository.getSettings()
            _state.value = DashboardUiState(
                userName = authRepository.getUserNameOrFallback(),
                isConnected = authRepository.hasValidSession(),
                today = java.time.LocalDate.now().toString(),
                lastScanTime = settings.lastScanTimeMillis?.let { com.stockscanner.utils.DateTimeUtils.formatUiDateTime(it) } ?: "Never",
                hammerCount = scanRepository.countTodayByPattern(PatternType.HAMMER),
                invertedHammerCount = scanRepository.countTodayByPattern(PatternType.INVERTED_HAMMER),
                pinBarCount = scanRepository.countTodayByPattern(PatternType.PIN_BAR),
                shootingStarCount = scanRepository.countTodayByPattern(PatternType.SHOOTING_STAR),
                emaCrossoverCount = scanRepository.countTodayByPattern(PatternType.EMA_CROSSOVER),
                macdCrossoverCount = scanRepository.countTodayByPattern(PatternType.MACD_CROSSOVER),
                breakoutCount = scanRepository.countTodayByPattern(PatternType.RANGE_BREAKOUT),
                gapCount = scanRepository.countTodayByPattern(PatternType.GAP_DETECTION),
                volumeSpikeCount = scanRepository.countTodayByPattern(PatternType.VOLUME_SPIKE),
                firstFiveRedCount = scanRepository.countTodayByPattern(PatternType.RED_CANDLE)
            )
        }
    }

    fun logout(onDone: () -> Unit) {
        viewModelScope.launch {
            authRepository.clearSession()
            onDone()
        }
    }
}

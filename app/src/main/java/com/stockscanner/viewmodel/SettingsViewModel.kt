package com.stockscanner.viewmodel

import com.stockscanner.repository.PredefinedWatchlists
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.stockscanner.entity.WatchlistStockEntity
import com.stockscanner.model.ScannerSettings
import com.stockscanner.model.Timeframe
import com.stockscanner.repository.ScanRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

data class SettingsUiState(
    val settings: ScannerSettings = ScannerSettings(),
    val watchlist: List<WatchlistStockEntity> = emptyList(),
    val customWatchlists: List<String> = emptyList(),
    val searchQuery: String = "",
    val searchResults: List<Triple<String, String, String>> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val repository: ScanRepository
) : ViewModel() {
    private val _state = MutableStateFlow(SettingsUiState())
    val state: StateFlow<SettingsUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            repository.observeSettings().collectLatest { s ->
                _state.value = _state.value.copy(settings = s, isLoading = false)
                repository.ensureWatchlistLoaded(s.watchlistType)
            }
        }
        viewModelScope.launch {
            repository.observeWatchlist().collectLatest { stocks ->
                _state.value = _state.value.copy(watchlist = stocks)
            }
        }
        viewModelScope.launch {
            repository.observeCustomGroupNames().collectLatest { groups ->
                _state.value = _state.value.copy(customWatchlists = groups)
            }
        }
    }

    fun setPatternEnabled(
        hammer: Boolean = _state.value.settings.hammerEnabled,
        inverted: Boolean = _state.value.settings.invertedHammerEnabled,
        pin: Boolean = _state.value.settings.pinBarEnabled,
        doji: Boolean = _state.value.settings.dojiEnabled,
        shootingStar: Boolean = _state.value.settings.shootingStarEnabled,
        emaCross: Boolean = _state.value.settings.emaCrossoverEnabled,
        macdCross: Boolean = _state.value.settings.macdCrossoverEnabled,
        breakout: Boolean = _state.value.settings.breakoutEnabled,
        gap: Boolean = _state.value.settings.gapEnabled,
        volSpike: Boolean = _state.value.settings.volumeSpikeEnabled,
        red: Boolean = _state.value.settings.redCandleEnabled
    ) {
        viewModelScope.launch {
            repository.updateSettings(
                _state.value.settings.copy(
                    hammerEnabled = hammer,
                    invertedHammerEnabled = inverted,
                    pinBarEnabled = pin,
                    dojiEnabled = doji,
                    shootingStarEnabled = shootingStar,
                    emaCrossoverEnabled = emaCross,
                    macdCrossoverEnabled = macdCross,
                    breakoutEnabled = breakout,
                    gapEnabled = gap,
                    volumeSpikeEnabled = volSpike,
                    redCandleEnabled = red
                )
            )
        }
    }

    fun setEmaPeriods(fast: Int, slow: Int) {
        viewModelScope.launch {
            repository.updateSettings(
                _state.value.settings.copy(
                    fastEmaPeriod = fast,
                    slowEmaPeriod = slow
                )
            )
        }
    }

    fun setMacdPeriods(fast: Int, slow: Int, signal: Int) {
        viewModelScope.launch {
            repository.updateSettings(
                _state.value.settings.copy(
                    macdFastPeriod = fast,
                    macdSlowPeriod = slow,
                    macdSignalPeriod = signal
                )
            )
        }
    }

    fun setBreakoutSettings(start: String, end: String, type: String) {
        viewModelScope.launch {
            repository.updateSettings(
                _state.value.settings.copy(
                    breakoutStartTime = start,
                    breakoutEndTime = end,
                    breakoutType = type
                )
            )
        }
    }

    fun setGapSettings(percentage: Double, direction: String) {
        viewModelScope.launch {
            repository.updateSettings(
                _state.value.settings.copy(
                    gapPercentage = percentage,
                    gapDirection = direction
                )
            )
        }
    }

    fun setVolumeSpikeSettings(multiplier: Double, period: Int) {
        viewModelScope.launch {
            repository.updateSettings(
                _state.value.settings.copy(
                    volumeSpikeMultiplier = multiplier,
                    volumeSpikePeriod = period
                )
            )
        }
    }

    fun setTimeframe(timeframe: Timeframe) {
        viewModelScope.launch {
            repository.updateSettings(_state.value.settings.copy(timeframe = timeframe))
        }
    }

    fun setNotifications(enabled: Boolean, sound: Boolean, vibration: Boolean) {
        viewModelScope.launch {
            repository.updateSettings(
                _state.value.settings.copy(
                    notificationsEnabled = enabled,
                    soundEnabled = sound,
                    vibrationEnabled = vibration
                )
            )
        }
    }

    fun setWatchlistType(type: String) {
        viewModelScope.launch {
            repository.setWatchlistType(type)
        }
    }

    fun onSearchQueryChange(query: String) {
        val filtered = if (query.isBlank()) {
            emptyList()
        } else {
            PredefinedWatchlists.masterList.filter {
                it.second.contains(query, ignoreCase = true) || it.third.contains(query, ignoreCase = true)
            }
        }
        _state.value = _state.value.copy(searchQuery = query, searchResults = filtered)
    }

    fun addStockFromSearch(symbol: String, instrumentKey: String) {
        viewModelScope.launch {
            val companyName = PredefinedWatchlists.masterList.find { it.second == symbol }?.third ?: ""
            repository.addCustomStock(symbol, instrumentKey, "My List", companyName)
            _state.value = _state.value.copy(searchQuery = "", searchResults = emptyList())
        }
    }

    fun removeStock(symbol: String, groupName: String) {
        viewModelScope.launch {
            repository.removeStock(symbol, groupName)
        }
    }
}

package com.stockscanner.viewmodel

import com.stockscanner.repository.PredefinedWatchlists
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.stockscanner.model.ScanResult
import com.stockscanner.repository.ScanRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import java.io.IOException
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import retrofit2.HttpException

enum class ResultSort {
    ALPHABETICAL,
    PRICE,
    PATTERN,
    DETECTION_TIME
}

data class ResultsUiState(
    val query: String = "",
    val sort: ResultSort = ResultSort.DETECTION_TIME,
    val items: List<ScanResult> = emptyList(),
    val loading: Boolean = true,
    val error: String? = null,
    val successMessage: String? = null,
    val showAddDialog: Boolean = false,
    val showBulkAddDialog: Boolean = false,
    val pendingStock: ScanResult? = null
)

@HiltViewModel
class ResultsViewModel @Inject constructor(
    private val repository: ScanRepository
) : ViewModel() {
    private val query = MutableStateFlow("")
    private val sort = MutableStateFlow(ResultSort.DETECTION_TIME)
    private val refreshing = MutableStateFlow(false)
    private val refreshError = MutableStateFlow<String?>(null)
    private val successMessage = MutableStateFlow<String?>(null)
    
    private var rawResults: List<ScanResult> = emptyList()
    
    private val _state = MutableStateFlow(ResultsUiState())
    val state: StateFlow<ResultsUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            combine(
                repository.observeResults(),
                query,
                sort,
                refreshing,
                refreshError,
                successMessage
            ) { array ->
                val results = array[0] as List<ScanResult>
                val q = array[1] as String
                val s = array[2] as ResultSort
                val loading = array[3] as Boolean
                val err = array[4] as String?
                val msg = array[5] as String?

                rawResults = results // Store full list for bulk operations

                ResultsUiState(
                    query = q,
                    sort = s,
                    items = applySortAndFilter(results, q, s),
                    loading = loading,
                    error = err,
                    successMessage = msg
                )
            }.collect {
                _state.value = it
            }
        }
    }

    fun setQuery(value: String) {
        query.value = value
    }

    fun setSort(value: ResultSort) {
        sort.value = value
    }

    fun showAddDialog(item: ScanResult) {
        _state.value = _state.value.copy(showAddDialog = true, pendingStock = item)
    }

    fun hideAddDialog() {
        _state.value = _state.value.copy(showAddDialog = false, showBulkAddDialog = false, pendingStock = null)
    }

    fun showBulkAddDialog() {
        _state.value = _state.value.copy(showBulkAddDialog = true)
    }

    fun addSingleToWatchlist(symbol: String, groupName: String) {
        viewModelScope.launch {
            val instrument = PredefinedWatchlists.masterList.find { it.second == symbol }
            val instrumentKey = instrument?.first ?: "NSE_EQ|$symbol"
            val companyName = instrument?.third ?: ""
            repository.addCustomStock(symbol, instrumentKey, groupName, companyName)
            successMessage.value = "Added $symbol to group '$groupName'"
            hideAddDialog()
            kotlinx.coroutines.delay(2000)
            successMessage.value = null
        }
    }

    fun confirmBulkAdd(groupName: String) {
        viewModelScope.launch {
            // Use the currently filtered items if search is active, 
            // otherwise use everything in rawResults
            val itemsToSave = if (_state.value.query.isNotBlank()) _state.value.items else rawResults

            if (itemsToSave.isEmpty()) {
                hideAddDialog()
                return@launch
            }
            
            var addedCount = 0
            itemsToSave.distinctBy { it.symbol }.forEach { item ->
                val instrument = PredefinedWatchlists.masterList.find { it.second == item.symbol }
                val instrumentKey = instrument?.first ?: "NSE_EQ|${item.symbol}"
                val companyName = instrument?.third ?: ""
                repository.addCustomStock(item.symbol, instrumentKey, groupName, companyName)
                addedCount++
            }
            
            if (addedCount > 0) {
                successMessage.value = "Added $addedCount stocks to Watchlist under '$groupName'"
                hideAddDialog()
                kotlinx.coroutines.delay(3000)
                successMessage.value = null
            }
        }
    }

    fun addAllToWatchlist() {
        showBulkAddDialog()
    }

    fun refresh() {
        viewModelScope.launch {
            refreshing.value = true
            refreshError.value = null
            try {
                repository.runScan()
            } catch (_: IOException) {
                refreshError.value = "No internet connection."
            } catch (http: HttpException) {
                refreshError.value = if (http.code() == 429) "API limit reached." else "API error: ${http.code()}"
            } catch (_: IllegalStateException) {
                refreshError.value = "Session expired. Reconnect Upstox."
            } finally {
                refreshing.value = false
            }
        }
    }

    private fun applySortAndFilter(
        data: List<ScanResult>,
        q: String,
        s: ResultSort
    ): List<ScanResult> {
        val filtered = data.filter {
            it.symbol.contains(q, ignoreCase = true) || it.pattern.label.contains(q, ignoreCase = true)
        }
        return when (s) {
            ResultSort.ALPHABETICAL -> filtered.sortedBy { it.symbol }
            ResultSort.PRICE -> filtered.sortedByDescending { it.currentPrice }
            ResultSort.PATTERN -> filtered.sortedBy { it.pattern.label }
            ResultSort.DETECTION_TIME -> filtered.sortedByDescending { it.detectionTimeMillis }
        }
    }
}

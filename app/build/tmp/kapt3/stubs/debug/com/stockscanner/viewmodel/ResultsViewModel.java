package com.stockscanner.viewmodel;

import com.stockscanner.repository.PredefinedWatchlists;
import androidx.lifecycle.ViewModel;
import com.stockscanner.model.ScanResult;
import com.stockscanner.repository.ScanRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.io.IOException;
import javax.inject.Inject;
import kotlinx.coroutines.flow.StateFlow;
import retrofit2.HttpException;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\tJ,\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0011H\u0002J\u000e\u0010 \u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\tJ\u0006\u0010!\u001a\u00020\u0018J\u0006\u0010\"\u001a\u00020\u0018J\u000e\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\tJ\u000e\u0010%\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u0011J\u000e\u0010&\u001a\u00020\u00182\u0006\u0010\'\u001a\u00020\fJ\u0006\u0010(\u001a\u00020\u0018R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006)"}, d2 = {"Lcom/stockscanner/viewmodel/ResultsViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/stockscanner/repository/ScanRepository;", "(Lcom/stockscanner/repository/ScanRepository;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/stockscanner/viewmodel/ResultsUiState;", "query", "", "rawResults", "", "Lcom/stockscanner/model/ScanResult;", "refreshError", "refreshing", "", "sort", "Lcom/stockscanner/viewmodel/ResultSort;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "successMessage", "addAllToWatchlist", "", "addSingleToWatchlist", "symbol", "groupName", "applySortAndFilter", "data", "q", "s", "confirmBulkAdd", "hideAddDialog", "refresh", "setQuery", "value", "setSort", "showAddDialog", "item", "showBulkAddDialog", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ResultsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.repository.ScanRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> query = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.stockscanner.viewmodel.ResultSort> sort = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> refreshing = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> refreshError = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> successMessage = null;
    @org.jetbrains.annotations.NotNull()
    private java.util.List<com.stockscanner.model.ScanResult> rawResults;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.stockscanner.viewmodel.ResultsUiState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.stockscanner.viewmodel.ResultsUiState> state = null;
    
    @javax.inject.Inject()
    public ResultsViewModel(@org.jetbrains.annotations.NotNull()
    com.stockscanner.repository.ScanRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.stockscanner.viewmodel.ResultsUiState> getState() {
        return null;
    }
    
    public final void setQuery(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    public final void setSort(@org.jetbrains.annotations.NotNull()
    com.stockscanner.viewmodel.ResultSort value) {
    }
    
    public final void showAddDialog(@org.jetbrains.annotations.NotNull()
    com.stockscanner.model.ScanResult item) {
    }
    
    public final void hideAddDialog() {
    }
    
    public final void showBulkAddDialog() {
    }
    
    public final void addSingleToWatchlist(@org.jetbrains.annotations.NotNull()
    java.lang.String symbol, @org.jetbrains.annotations.NotNull()
    java.lang.String groupName) {
    }
    
    public final void confirmBulkAdd(@org.jetbrains.annotations.NotNull()
    java.lang.String groupName) {
    }
    
    public final void addAllToWatchlist() {
    }
    
    public final void refresh() {
    }
    
    private final java.util.List<com.stockscanner.model.ScanResult> applySortAndFilter(java.util.List<com.stockscanner.model.ScanResult> data, java.lang.String q, com.stockscanner.viewmodel.ResultSort s) {
        return null;
    }
}
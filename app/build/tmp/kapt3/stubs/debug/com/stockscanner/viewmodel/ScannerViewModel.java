package com.stockscanner.viewmodel;

import androidx.lifecycle.ViewModel;
import com.stockscanner.notification.StockNotificationManager;
import com.stockscanner.repository.ScanRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.io.IOException;
import javax.inject.Inject;
import kotlinx.coroutines.flow.StateFlow;
import retrofit2.HttpException;
import java.time.LocalDate;
import kotlinx.coroutines.flow.SharedFlow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u0018J\u000e\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020%J\u000e\u0010&\u001a\u00020\u00182\u0006\u0010\'\u001a\u00020(J\u000e\u0010)\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010*\u001a\u00020\u00182\u0006\u0010+\u001a\u00020%J\u000e\u0010,\u001a\u00020\u00182\u0006\u0010-\u001a\u00020%J\u000e\u0010.\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\"J\u0006\u0010/\u001a\u00020\u0018R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u00060"}, d2 = {"Lcom/stockscanner/viewmodel/ScannerViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/stockscanner/repository/ScanRepository;", "notificationManager", "Lcom/stockscanner/notification/StockNotificationManager;", "(Lcom/stockscanner/repository/ScanRepository;Lcom/stockscanner/notification/StockNotificationManager;)V", "_events", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/stockscanner/viewmodel/ScannerUiEvent;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/stockscanner/viewmodel/ScannerUiState;", "events", "Lkotlinx/coroutines/flow/SharedFlow;", "getEvents", "()Lkotlinx/coroutines/flow/SharedFlow;", "scanJob", "Lkotlinx/coroutines/Job;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "onDateSelected", "", "date", "Ljava/time/LocalDate;", "runScan", "setEndDate", "setMovementDirection", "dir", "Lcom/stockscanner/viewmodel/MovementDirection;", "setMovementEnabled", "enabled", "", "setPercentage", "pct", "", "setScanMode", "mode", "Lcom/stockscanner/viewmodel/ScanMode;", "setStartDate", "setStockUniverse", "universe", "setTargetVolume", "volume", "setVolumeEnabled", "stopScan", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ScannerViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.repository.ScanRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.notification.StockNotificationManager notificationManager = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.stockscanner.viewmodel.ScannerUiState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.stockscanner.viewmodel.ScannerUiState> state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableSharedFlow<com.stockscanner.viewmodel.ScannerUiEvent> _events = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.SharedFlow<com.stockscanner.viewmodel.ScannerUiEvent> events = null;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job scanJob;
    
    @javax.inject.Inject()
    public ScannerViewModel(@org.jetbrains.annotations.NotNull()
    com.stockscanner.repository.ScanRepository repository, @org.jetbrains.annotations.NotNull()
    com.stockscanner.notification.StockNotificationManager notificationManager) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.stockscanner.viewmodel.ScannerUiState> getState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.SharedFlow<com.stockscanner.viewmodel.ScannerUiEvent> getEvents() {
        return null;
    }
    
    public final void onDateSelected(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate date) {
    }
    
    public final void setScanMode(@org.jetbrains.annotations.NotNull()
    com.stockscanner.viewmodel.ScanMode mode) {
    }
    
    public final void setStartDate(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate date) {
    }
    
    public final void setEndDate(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate date) {
    }
    
    public final void setPercentage(@org.jetbrains.annotations.NotNull()
    java.lang.String pct) {
    }
    
    public final void setMovementDirection(@org.jetbrains.annotations.NotNull()
    com.stockscanner.viewmodel.MovementDirection dir) {
    }
    
    public final void setStockUniverse(@org.jetbrains.annotations.NotNull()
    java.lang.String universe) {
    }
    
    public final void setVolumeEnabled(boolean enabled) {
    }
    
    public final void setTargetVolume(@org.jetbrains.annotations.NotNull()
    java.lang.String volume) {
    }
    
    public final void setMovementEnabled(boolean enabled) {
    }
    
    public final void runScan() {
    }
    
    public final void stopScan() {
    }
}
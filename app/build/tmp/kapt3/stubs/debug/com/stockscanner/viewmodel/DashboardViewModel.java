package com.stockscanner.viewmodel;

import androidx.lifecycle.ViewModel;
import com.stockscanner.model.PatternType;
import com.stockscanner.repository.AuthRepository;
import com.stockscanner.repository.ScanRepository;
import com.stockscanner.worker.ScannerWorkScheduler;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;
import kotlinx.coroutines.flow.StateFlow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0014\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013J\u0006\u0010\u0014\u001a\u00020\u0011R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0015"}, d2 = {"Lcom/stockscanner/viewmodel/DashboardViewModel;", "Landroidx/lifecycle/ViewModel;", "authRepository", "Lcom/stockscanner/repository/AuthRepository;", "scanRepository", "Lcom/stockscanner/repository/ScanRepository;", "scheduler", "Lcom/stockscanner/worker/ScannerWorkScheduler;", "(Lcom/stockscanner/repository/AuthRepository;Lcom/stockscanner/repository/ScanRepository;Lcom/stockscanner/worker/ScannerWorkScheduler;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/stockscanner/viewmodel/DashboardUiState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "logout", "", "onDone", "Lkotlin/Function0;", "refresh", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class DashboardViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.repository.ScanRepository scanRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.worker.ScannerWorkScheduler scheduler = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.stockscanner.viewmodel.DashboardUiState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.stockscanner.viewmodel.DashboardUiState> state = null;
    
    @javax.inject.Inject()
    public DashboardViewModel(@org.jetbrains.annotations.NotNull()
    com.stockscanner.repository.AuthRepository authRepository, @org.jetbrains.annotations.NotNull()
    com.stockscanner.repository.ScanRepository scanRepository, @org.jetbrains.annotations.NotNull()
    com.stockscanner.worker.ScannerWorkScheduler scheduler) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.stockscanner.viewmodel.DashboardUiState> getState() {
        return null;
    }
    
    public final void refresh() {
    }
    
    public final void logout(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onDone) {
    }
}
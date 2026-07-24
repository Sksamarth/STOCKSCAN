package com.stockscanner.viewmodel;

import androidx.lifecycle.ViewModel;
import com.stockscanner.model.PatternType;
import com.stockscanner.repository.AuthRepository;
import com.stockscanner.repository.ScanRepository;
import com.stockscanner.worker.ScannerWorkScheduler;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;
import kotlinx.coroutines.flow.StateFlow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0014\u0010\u0014\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u0016J\u0006\u0010\u0017\u001a\u00020\u0013J\u0006\u0010\u0018\u001a\u00020\u0013R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2 = {"Lcom/stockscanner/viewmodel/DashboardViewModel;", "Landroidx/lifecycle/ViewModel;", "authRepository", "Lcom/stockscanner/repository/AuthRepository;", "scanRepository", "Lcom/stockscanner/repository/ScanRepository;", "scheduler", "Lcom/stockscanner/worker/ScannerWorkScheduler;", "updateManager", "Lcom/stockscanner/utils/UpdateManager;", "(Lcom/stockscanner/repository/AuthRepository;Lcom/stockscanner/repository/ScanRepository;Lcom/stockscanner/worker/ScannerWorkScheduler;Lcom/stockscanner/utils/UpdateManager;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/stockscanner/viewmodel/DashboardUiState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "checkForUpdates", "", "logout", "onDone", "Lkotlin/Function0;", "openUpdateLink", "refresh", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class DashboardViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.repository.ScanRepository scanRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.worker.ScannerWorkScheduler scheduler = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.utils.UpdateManager updateManager = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.stockscanner.viewmodel.DashboardUiState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.stockscanner.viewmodel.DashboardUiState> state = null;
    
    @javax.inject.Inject()
    public DashboardViewModel(@org.jetbrains.annotations.NotNull()
    com.stockscanner.repository.AuthRepository authRepository, @org.jetbrains.annotations.NotNull()
    com.stockscanner.repository.ScanRepository scanRepository, @org.jetbrains.annotations.NotNull()
    com.stockscanner.worker.ScannerWorkScheduler scheduler, @org.jetbrains.annotations.NotNull()
    com.stockscanner.utils.UpdateManager updateManager) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.stockscanner.viewmodel.DashboardUiState> getState() {
        return null;
    }
    
    private final void checkForUpdates() {
    }
    
    public final void openUpdateLink() {
    }
    
    public final void refresh() {
    }
    
    public final void logout(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onDone) {
    }
}
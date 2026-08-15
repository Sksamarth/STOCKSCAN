package com.stockscanner.viewmodel;

import com.stockscanner.repository.PredefinedWatchlists;
import androidx.lifecycle.ViewModel;
import com.stockscanner.entity.WatchlistStockEntity;
import com.stockscanner.model.ScannerSettings;
import com.stockscanner.model.Timeframe;
import com.stockscanner.repository.ScanRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;
import kotlinx.coroutines.flow.StateFlow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000fJ\u0016\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fJ\u001e\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000fJ\u0016\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bJ\u0016\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000fJ\u001e\u0010!\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001bJ\u001e\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\u0006\u0010\'\u001a\u00020%Jt\u0010(\u001a\u00020\r2\b\b\u0002\u0010)\u001a\u00020%2\b\b\u0002\u0010*\u001a\u00020%2\b\b\u0002\u0010+\u001a\u00020%2\b\b\u0002\u0010,\u001a\u00020%2\b\b\u0002\u0010-\u001a\u00020%2\b\b\u0002\u0010.\u001a\u00020%2\b\b\u0002\u0010/\u001a\u00020%2\b\b\u0002\u00100\u001a\u00020%2\b\b\u0002\u00101\u001a\u00020%2\b\b\u0002\u00102\u001a\u00020%2\b\b\u0002\u00103\u001a\u00020%J\u000e\u00104\u001a\u00020\r2\u0006\u00105\u001a\u000206J\u0016\u00107\u001a\u00020\r2\u0006\u00108\u001a\u00020\u001f2\u0006\u00109\u001a\u00020\u001bJ\u000e\u0010:\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u000fR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006;"}, d2 = {"Lcom/stockscanner/viewmodel/SettingsViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/stockscanner/repository/ScanRepository;", "(Lcom/stockscanner/repository/ScanRepository;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/stockscanner/viewmodel/SettingsUiState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "addStockFromSearch", "", "symbol", "", "instrumentKey", "onSearchQueryChange", "query", "removeStock", "groupName", "setBreakoutSettings", "start", "end", "type", "setEmaPeriods", "fast", "", "slow", "setGapSettings", "percentage", "", "direction", "setMacdPeriods", "signal", "setNotifications", "enabled", "", "sound", "vibration", "setPatternEnabled", "hammer", "inverted", "pin", "doji", "shootingStar", "emaCross", "macdCross", "breakout", "gap", "volSpike", "red", "setTimeframe", "timeframe", "Lcom/stockscanner/model/Timeframe;", "setVolumeSpikeSettings", "multiplier", "period", "setWatchlistType", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class SettingsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.repository.ScanRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.stockscanner.viewmodel.SettingsUiState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.stockscanner.viewmodel.SettingsUiState> state = null;
    
    @javax.inject.Inject()
    public SettingsViewModel(@org.jetbrains.annotations.NotNull()
    com.stockscanner.repository.ScanRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.stockscanner.viewmodel.SettingsUiState> getState() {
        return null;
    }
    
    public final void setPatternEnabled(boolean hammer, boolean inverted, boolean pin, boolean doji, boolean shootingStar, boolean emaCross, boolean macdCross, boolean breakout, boolean gap, boolean volSpike, boolean red) {
    }
    
    public final void setEmaPeriods(int fast, int slow) {
    }
    
    public final void setMacdPeriods(int fast, int slow, int signal) {
    }
    
    public final void setBreakoutSettings(@org.jetbrains.annotations.NotNull()
    java.lang.String start, @org.jetbrains.annotations.NotNull()
    java.lang.String end, @org.jetbrains.annotations.NotNull()
    java.lang.String type) {
    }
    
    public final void setGapSettings(double percentage, @org.jetbrains.annotations.NotNull()
    java.lang.String direction) {
    }
    
    public final void setVolumeSpikeSettings(double multiplier, int period) {
    }
    
    public final void setTimeframe(@org.jetbrains.annotations.NotNull()
    com.stockscanner.model.Timeframe timeframe) {
    }
    
    public final void setNotifications(boolean enabled, boolean sound, boolean vibration) {
    }
    
    public final void setWatchlistType(@org.jetbrains.annotations.NotNull()
    java.lang.String type) {
    }
    
    public final void onSearchQueryChange(@org.jetbrains.annotations.NotNull()
    java.lang.String query) {
    }
    
    public final void addStockFromSearch(@org.jetbrains.annotations.NotNull()
    java.lang.String symbol, @org.jetbrains.annotations.NotNull()
    java.lang.String instrumentKey) {
    }
    
    public final void removeStock(@org.jetbrains.annotations.NotNull()
    java.lang.String symbol, @org.jetbrains.annotations.NotNull()
    java.lang.String groupName) {
    }
}
package com.stockscanner.repository;

import com.stockscanner.dao.ScanResultDao;
import com.stockscanner.dao.UserPreferenceDao;
import com.stockscanner.dao.WatchlistDao;
import com.stockscanner.entity.ScanResultEntity;
import com.stockscanner.entity.UserPreferenceEntity;
import com.stockscanner.entity.WatchlistStockEntity;
import com.stockscanner.model.PatternType;
import com.stockscanner.model.ScanResult;
import com.stockscanner.model.ScannerSettings;
import com.stockscanner.model.Timeframe;
import com.stockscanner.scanner.DojiScanner;
import com.stockscanner.scanner.HammerScanner;
import com.stockscanner.scanner.InvertedHammerScanner;
import com.stockscanner.scanner.PinBarScanner;
import com.stockscanner.scanner.ShootingStarScanner;
import com.stockscanner.utils.DateTimeUtils;
import com.stockscanner.utils.IndicatorUtils;
import kotlinx.coroutines.flow.Flow;
import java.time.LocalDate;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlinx.coroutines.*;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u00ba\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ0\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\r2\b\b\u0002\u0010!\u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u0010\"J\u0018\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010\'\u001a\u00020(H\u0002J\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0086@\u00a2\u0006\u0002\u0010-J\u0016\u0010.\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u00100J\u000e\u00101\u001a\u000202H\u0086@\u00a2\u0006\u0002\u00103J}\u00104\u001a\u0002052\u0006\u0010\u001e\u001a\u00020\r2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020,2\u0006\u0010\'\u001a\u00020(2\u0006\u00109\u001a\u00020:2\n\b\u0002\u0010;\u001a\u0004\u0018\u0001072\n\b\u0002\u0010<\u001a\u0004\u0018\u0001072\n\b\u0002\u0010=\u001a\u0004\u0018\u0001072\n\b\u0002\u0010>\u001a\u0004\u0018\u0001072\n\b\u0002\u0010?\u001a\u0004\u0018\u00010:2\n\b\u0002\u0010@\u001a\u0004\u0018\u000107H\u0002\u00a2\u0006\u0002\u0010AJ\u0012\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0C0\u0017J\u0012\u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002050C0\u0017J\f\u0010E\u001a\b\u0012\u0004\u0012\u0002020\u0017J\u0012\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020G0C0\u0017J\u001c\u0010H\u001a\u00020\u001d2\f\u0010I\u001a\b\u0012\u0004\u0012\u0002050CH\u0082@\u00a2\u0006\u0002\u0010JJJ\u0010K\u001a\u0004\u0018\u0001052\u0006\u0010L\u001a\u00020G2\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020N2\u0006\u0010P\u001a\u0002072\u0006\u0010Q\u001a\u00020R2\b\u0010S\u001a\u0004\u0018\u00010:2\u0006\u0010T\u001a\u00020$H\u0082@\u00a2\u0006\u0002\u0010UJ.\u0010V\u001a\n\u0012\u0004\u0012\u000205\u0018\u00010C2\u0006\u0010L\u001a\u00020G2\u0006\u0010W\u001a\u0002022\u0006\u0010X\u001a\u00020NH\u0082@\u00a2\u0006\u0002\u0010YJ\u001e\u0010Z\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010 \u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u0010[JR\u0010\\\u001a\b\u0012\u0004\u0012\u0002050C2\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020N2\u0006\u0010P\u001a\u0002072\u0006\u0010Q\u001a\u00020R2\u0006\u0010]\u001a\u00020\r2\n\b\u0002\u0010S\u001a\u0004\u0018\u00010:2\b\b\u0002\u0010T\u001a\u00020$H\u0086@\u00a2\u0006\u0002\u0010^J\u001e\u0010_\u001a\b\u0012\u0004\u0012\u0002050C2\b\b\u0002\u0010X\u001a\u00020NH\u0086@\u00a2\u0006\u0002\u0010`J\u0016\u0010a\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u00100J\u0010\u0010b\u001a\u00020\u001d2\u0006\u0010c\u001a\u00020\rH\u0002J\u0016\u0010d\u001a\u00020\u001d2\u0006\u0010e\u001a\u000202H\u0086@\u00a2\u0006\u0002\u0010fR\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006g"}, d2 = {"Lcom/stockscanner/repository/ScanRepository;", "", "watchlistDao", "Lcom/stockscanner/dao/WatchlistDao;", "resultDao", "Lcom/stockscanner/dao/ScanResultDao;", "preferenceDao", "Lcom/stockscanner/dao/UserPreferenceDao;", "marketRepository", "Lcom/stockscanner/repository/MarketRepository;", "(Lcom/stockscanner/dao/WatchlistDao;Lcom/stockscanner/dao/ScanResultDao;Lcom/stockscanner/dao/UserPreferenceDao;Lcom/stockscanner/repository/MarketRepository;)V", "_scanMessage", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "dojiScanner", "Lcom/stockscanner/scanner/DojiScanner;", "hammerScanner", "Lcom/stockscanner/scanner/HammerScanner;", "invertedHammerScanner", "Lcom/stockscanner/scanner/InvertedHammerScanner;", "pinBarScanner", "Lcom/stockscanner/scanner/PinBarScanner;", "scanMessage", "Lkotlinx/coroutines/flow/Flow;", "getScanMessage", "()Lkotlinx/coroutines/flow/Flow;", "shootingStarScanner", "Lcom/stockscanner/scanner/ShootingStarScanner;", "addCustomStock", "", "symbol", "instrumentKey", "groupName", "companyName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkIfLive", "", "candle", "Lcom/stockscanner/model/Candle;", "timeframe", "Lcom/stockscanner/model/Timeframe;", "countTodayByPattern", "", "patternType", "Lcom/stockscanner/model/PatternType;", "(Lcom/stockscanner/model/PatternType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensureWatchlistLoaded", "type", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSettings", "Lcom/stockscanner/model/ScannerSettings;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "makeResult", "Lcom/stockscanner/model/ScanResult;", "ltp", "", "pattern", "candleTime", "", "open", "close", "fastEma", "slowEma", "volume", "avgVolume", "(Ljava/lang/String;DLcom/stockscanner/model/PatternType;Lcom/stockscanner/model/Timeframe;JLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Double;)Lcom/stockscanner/model/ScanResult;", "observeCustomGroupNames", "", "observeResults", "observeSettings", "observeWatchlist", "Lcom/stockscanner/entity/WatchlistStockEntity;", "persistResults", "results", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processCustomSingleStock", "stock", "startDate", "Ljava/time/LocalDate;", "endDate", "targetPercentage", "direction", "Lcom/stockscanner/viewmodel/MovementDirection;", "volumeThreshold", "movementEnabled", "(Lcom/stockscanner/entity/WatchlistStockEntity;Ljava/time/LocalDate;Ljava/time/LocalDate;DLcom/stockscanner/viewmodel/MovementDirection;Ljava/lang/Long;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processSingleStock", "settings", "targetDate", "(Lcom/stockscanner/entity/WatchlistStockEntity;Lcom/stockscanner/model/ScannerSettings;Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeStock", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runCustomScan", "universeType", "(Ljava/time/LocalDate;Ljava/time/LocalDate;DLcom/stockscanner/viewmodel/MovementDirection;Ljava/lang/String;Ljava/lang/Long;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runScan", "(Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setWatchlistType", "updateScanMessage", "msg", "updateSettings", "newSettings", "(Lcom/stockscanner/model/ScannerSettings;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class ScanRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.dao.WatchlistDao watchlistDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.dao.ScanResultDao resultDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.dao.UserPreferenceDao preferenceDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.repository.MarketRepository marketRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.scanner.HammerScanner hammerScanner = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.scanner.InvertedHammerScanner invertedHammerScanner = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.scanner.PinBarScanner pinBarScanner = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.scanner.DojiScanner dojiScanner = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.scanner.ShootingStarScanner shootingStarScanner = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _scanMessage = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.lang.String> scanMessage = null;
    
    @javax.inject.Inject()
    public ScanRepository(@org.jetbrains.annotations.NotNull()
    com.stockscanner.dao.WatchlistDao watchlistDao, @org.jetbrains.annotations.NotNull()
    com.stockscanner.dao.ScanResultDao resultDao, @org.jetbrains.annotations.NotNull()
    com.stockscanner.dao.UserPreferenceDao preferenceDao, @org.jetbrains.annotations.NotNull()
    com.stockscanner.repository.MarketRepository marketRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.stockscanner.model.ScanResult>> observeResults() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.stockscanner.model.ScannerSettings> observeSettings() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.stockscanner.entity.WatchlistStockEntity>> observeWatchlist() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<java.lang.String>> observeCustomGroupNames() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getSettings(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.stockscanner.model.ScannerSettings> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateSettings(@org.jetbrains.annotations.NotNull()
    com.stockscanner.model.ScannerSettings newSettings, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object ensureWatchlistLoaded(@org.jetbrains.annotations.NotNull()
    java.lang.String type, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object setWatchlistType(@org.jetbrains.annotations.NotNull()
    java.lang.String type, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addCustomStock(@org.jetbrains.annotations.NotNull()
    java.lang.String symbol, @org.jetbrains.annotations.NotNull()
    java.lang.String instrumentKey, @org.jetbrains.annotations.NotNull()
    java.lang.String groupName, @org.jetbrains.annotations.NotNull()
    java.lang.String companyName, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object removeStock(@org.jetbrains.annotations.NotNull()
    java.lang.String symbol, @org.jetbrains.annotations.NotNull()
    java.lang.String groupName, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object runScan(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate targetDate, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.stockscanner.model.ScanResult>> $completion) {
        return null;
    }
    
    private final java.lang.Object processSingleStock(com.stockscanner.entity.WatchlistStockEntity stock, com.stockscanner.model.ScannerSettings settings, java.time.LocalDate targetDate, kotlin.coroutines.Continuation<? super java.util.List<com.stockscanner.model.ScanResult>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object runCustomScan(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate startDate, @org.jetbrains.annotations.NotNull()
    java.time.LocalDate endDate, double targetPercentage, @org.jetbrains.annotations.NotNull()
    com.stockscanner.viewmodel.MovementDirection direction, @org.jetbrains.annotations.NotNull()
    java.lang.String universeType, @org.jetbrains.annotations.Nullable()
    java.lang.Long volumeThreshold, boolean movementEnabled, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.stockscanner.model.ScanResult>> $completion) {
        return null;
    }
    
    private final java.lang.Object processCustomSingleStock(com.stockscanner.entity.WatchlistStockEntity stock, java.time.LocalDate startDate, java.time.LocalDate endDate, double targetPercentage, com.stockscanner.viewmodel.MovementDirection direction, java.lang.Long volumeThreshold, boolean movementEnabled, kotlin.coroutines.Continuation<? super com.stockscanner.model.ScanResult> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.lang.String> getScanMessage() {
        return null;
    }
    
    private final void updateScanMessage(java.lang.String msg) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object countTodayByPattern(@org.jetbrains.annotations.NotNull()
    com.stockscanner.model.PatternType patternType, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion) {
        return null;
    }
    
    private final boolean checkIfLive(com.stockscanner.model.Candle candle, com.stockscanner.model.Timeframe timeframe) {
        return false;
    }
    
    private final java.lang.Object persistResults(java.util.List<com.stockscanner.model.ScanResult> results, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final com.stockscanner.model.ScanResult makeResult(java.lang.String symbol, double ltp, com.stockscanner.model.PatternType pattern, com.stockscanner.model.Timeframe timeframe, long candleTime, java.lang.Double open, java.lang.Double close, java.lang.Double fastEma, java.lang.Double slowEma, java.lang.Long volume, java.lang.Double avgVolume) {
        return null;
    }
}
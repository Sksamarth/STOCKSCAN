package com.stockscanner.repository;

import com.stockscanner.model.Candle;
import com.stockscanner.model.Timeframe;
import com.stockscanner.network.YahooFinanceApi;
import com.stockscanner.utils.DateTimeUtils;
import java.time.LocalDate;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J.\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\rJ \u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u0016J.\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00182\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2 = {"Lcom/stockscanner/repository/MarketRepository;", "", "api", "Lcom/stockscanner/network/YahooFinanceApi;", "(Lcom/stockscanner/network/YahooFinanceApi;)V", "getChartDataRaw", "Lcom/stockscanner/network/YfChartResponse;", "symbol", "", "interval", "period1", "", "period2", "(Ljava/lang/String;Ljava/lang/String;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFirstFiveMinuteCandle", "Lcom/stockscanner/model/Candle;", "instrumentKey", "day", "Ljava/time/LocalDate;", "(Ljava/lang/String;Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLastTradedPrice", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLatestCandles", "", "timeframe", "Lcom/stockscanner/model/Timeframe;", "targetDate", "(Ljava/lang/String;Lcom/stockscanner/model/Timeframe;Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class MarketRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.network.YahooFinanceApi api = null;
    
    @javax.inject.Inject()
    public MarketRepository(@org.jetbrains.annotations.NotNull()
    com.stockscanner.network.YahooFinanceApi api) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getLatestCandles(@org.jetbrains.annotations.NotNull()
    java.lang.String instrumentKey, @org.jetbrains.annotations.NotNull()
    com.stockscanner.model.Timeframe timeframe, @org.jetbrains.annotations.NotNull()
    java.time.LocalDate targetDate, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.stockscanner.model.Candle>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getFirstFiveMinuteCandle(@org.jetbrains.annotations.NotNull()
    java.lang.String instrumentKey, @org.jetbrains.annotations.NotNull()
    java.time.LocalDate day, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.stockscanner.model.Candle> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getLastTradedPrice(@org.jetbrains.annotations.NotNull()
    java.lang.String instrumentKey, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Double> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getChartDataRaw(@org.jetbrains.annotations.NotNull()
    java.lang.String symbol, @org.jetbrains.annotations.NotNull()
    java.lang.String interval, long period1, long period2, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.stockscanner.network.YfChartResponse> $completion) {
        return null;
    }
}
package com.stockscanner.network;

import com.google.gson.annotations.SerializedName;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JP\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0003\u0010\u000b\u001a\u00020\fH\u00a7@\u00a2\u0006\u0002\u0010\r\u00a8\u0006\u000e"}, d2 = {"Lcom/stockscanner/network/YahooFinanceApi;", "", "getChartData", "Lcom/stockscanner/network/YfChartResponse;", "symbol", "", "interval", "range", "period1", "", "period2", "includePrePost", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface YahooFinanceApi {
    
    @retrofit2.http.GET(value = "v8/finance/chart/{symbol}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getChartData(@retrofit2.http.Path(value = "symbol")
    @org.jetbrains.annotations.NotNull()
    java.lang.String symbol, @retrofit2.http.Query(value = "interval")
    @org.jetbrains.annotations.NotNull()
    java.lang.String interval, @retrofit2.http.Query(value = "range")
    @org.jetbrains.annotations.Nullable()
    java.lang.String range, @retrofit2.http.Query(value = "period1")
    @org.jetbrains.annotations.Nullable()
    java.lang.Long period1, @retrofit2.http.Query(value = "period2")
    @org.jetbrains.annotations.Nullable()
    java.lang.Long period2, @retrofit2.http.Query(value = "includePrePost")
    boolean includePrePost, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.stockscanner.network.YfChartResponse> $completion);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}
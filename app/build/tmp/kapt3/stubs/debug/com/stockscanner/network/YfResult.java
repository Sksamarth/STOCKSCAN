package com.stockscanner.network;

import com.google.gson.annotations.SerializedName;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\bH\u00c6\u0003J/\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001b"}, d2 = {"Lcom/stockscanner/network/YfResult;", "", "meta", "Lcom/stockscanner/network/YfMeta;", "timestamps", "", "", "indicators", "Lcom/stockscanner/network/YfIndicators;", "(Lcom/stockscanner/network/YfMeta;Ljava/util/List;Lcom/stockscanner/network/YfIndicators;)V", "getIndicators", "()Lcom/stockscanner/network/YfIndicators;", "getMeta", "()Lcom/stockscanner/network/YfMeta;", "getTimestamps", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"})
public final class YfResult {
    @com.google.gson.annotations.SerializedName(value = "meta")
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.network.YfMeta meta = null;
    @com.google.gson.annotations.SerializedName(value = "timestamp")
    @org.jetbrains.annotations.Nullable()
    private final java.util.List<java.lang.Long> timestamps = null;
    @com.google.gson.annotations.SerializedName(value = "indicators")
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.network.YfIndicators indicators = null;
    
    public YfResult(@org.jetbrains.annotations.NotNull()
    com.stockscanner.network.YfMeta meta, @org.jetbrains.annotations.Nullable()
    java.util.List<java.lang.Long> timestamps, @org.jetbrains.annotations.NotNull()
    com.stockscanner.network.YfIndicators indicators) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stockscanner.network.YfMeta getMeta() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<java.lang.Long> getTimestamps() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stockscanner.network.YfIndicators getIndicators() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stockscanner.network.YfMeta component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<java.lang.Long> component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stockscanner.network.YfIndicators component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stockscanner.network.YfResult copy(@org.jetbrains.annotations.NotNull()
    com.stockscanner.network.YfMeta meta, @org.jetbrains.annotations.Nullable()
    java.util.List<java.lang.Long> timestamps, @org.jetbrains.annotations.NotNull()
    com.stockscanner.network.YfIndicators indicators) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}
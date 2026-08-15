package com.stockscanner.utils;

import com.stockscanner.model.Candle;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u00c7\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u0006\u0010\b\u001a\u00020\tJ&\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\tH\u0002J,\u0010\f\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tJ$\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\t\u00a8\u0006\u0014"}, d2 = {"Lcom/stockscanner/utils/IndicatorUtils;", "", "()V", "calculateEMA", "", "", "candles", "Lcom/stockscanner/model/Candle;", "period", "", "calculateEMAFromPrices", "prices", "calculateMACD", "Lcom/stockscanner/utils/IndicatorUtils$MACDResult;", "fast", "slow", "signal", "calculateSMA", "values", "MACDResult", "app_debug"})
public final class IndicatorUtils {
    @org.jetbrains.annotations.NotNull()
    public static final com.stockscanner.utils.IndicatorUtils INSTANCE = null;
    
    private IndicatorUtils() {
        super();
    }
    
    /**
     * Calculates Exponential Moving Average (EMA) for a list of candles.
     * Returns a list of the same size as input, with nulls for values that couldn't be calculated.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.Double> calculateEMA(@org.jetbrains.annotations.NotNull()
    java.util.List<com.stockscanner.model.Candle> candles, int period) {
        return null;
    }
    
    private final java.util.List<java.lang.Double> calculateEMAFromPrices(java.util.List<java.lang.Double> prices, int period) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stockscanner.utils.IndicatorUtils.MACDResult calculateMACD(@org.jetbrains.annotations.NotNull()
    java.util.List<com.stockscanner.model.Candle> candles, int fast, int slow, int signal) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.Double> calculateSMA(@org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.Double> values, int period) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u00a2\u0006\u0002\u0010\u0007J\u0011\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u00c6\u0003J\u0011\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u00c6\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u00c6\u0003J?\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u00c6\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0019\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0019\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t\u00a8\u0006\u0017"}, d2 = {"Lcom/stockscanner/utils/IndicatorUtils$MACDResult;", "", "macdLine", "", "", "signalLine", "histogram", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getHistogram", "()Ljava/util/List;", "getMacdLine", "getSignalLine", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"})
    public static final class MACDResult {
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<java.lang.Double> macdLine = null;
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<java.lang.Double> signalLine = null;
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<java.lang.Double> histogram = null;
        
        public MACDResult(@org.jetbrains.annotations.NotNull()
        java.util.List<java.lang.Double> macdLine, @org.jetbrains.annotations.NotNull()
        java.util.List<java.lang.Double> signalLine, @org.jetbrains.annotations.NotNull()
        java.util.List<java.lang.Double> histogram) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<java.lang.Double> getMacdLine() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<java.lang.Double> getSignalLine() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<java.lang.Double> getHistogram() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<java.lang.Double> component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<java.lang.Double> component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<java.lang.Double> component3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.stockscanner.utils.IndicatorUtils.MACDResult copy(@org.jetbrains.annotations.NotNull()
        java.util.List<java.lang.Double> macdLine, @org.jetbrains.annotations.NotNull()
        java.util.List<java.lang.Double> signalLine, @org.jetbrains.annotations.NotNull()
        java.util.List<java.lang.Double> histogram) {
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
}
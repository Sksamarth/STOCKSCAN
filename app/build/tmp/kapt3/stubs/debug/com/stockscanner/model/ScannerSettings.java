package com.stockscanner.model;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0002\u0010\u0012J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\t\u0010%\u001a\u00020\u000eH\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003J\u0010\u0010\'\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001aJ\t\u0010(\u001a\u00020\u0003H\u00c6\u0003J\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\u0003H\u00c6\u0003J\t\u0010+\u001a\u00020\u0003H\u00c6\u0003J\t\u0010,\u001a\u00020\tH\u00c6\u0003J\t\u0010-\u001a\u00020\u0003H\u00c6\u0003J\t\u0010.\u001a\u00020\u0003H\u00c6\u0003J\t\u0010/\u001a\u00020\u0003H\u00c6\u0003J\u008a\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u00c6\u0001\u00a2\u0006\u0002\u00101J\u0013\u00102\u001a\u00020\u00032\b\u00103\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00104\u001a\u000205H\u00d6\u0001J\t\u00106\u001a\u00020\u000eH\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018\u00a8\u00067"}, d2 = {"Lcom/stockscanner/model/ScannerSettings;", "", "hammerEnabled", "", "invertedHammerEnabled", "pinBarEnabled", "dojiEnabled", "redCandleEnabled", "timeframe", "Lcom/stockscanner/model/Timeframe;", "notificationsEnabled", "soundEnabled", "vibrationEnabled", "watchlistType", "", "lastFirstFiveScanDate", "lastScanTimeMillis", "", "(ZZZZZLcom/stockscanner/model/Timeframe;ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getDojiEnabled", "()Z", "getHammerEnabled", "getInvertedHammerEnabled", "getLastFirstFiveScanDate", "()Ljava/lang/String;", "getLastScanTimeMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getNotificationsEnabled", "getPinBarEnabled", "getRedCandleEnabled", "getSoundEnabled", "getTimeframe", "()Lcom/stockscanner/model/Timeframe;", "getVibrationEnabled", "getWatchlistType", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ZZZZZLcom/stockscanner/model/Timeframe;ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/stockscanner/model/ScannerSettings;", "equals", "other", "hashCode", "", "toString", "app_debug"})
public final class ScannerSettings {
    private final boolean hammerEnabled = false;
    private final boolean invertedHammerEnabled = false;
    private final boolean pinBarEnabled = false;
    private final boolean dojiEnabled = false;
    private final boolean redCandleEnabled = false;
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.model.Timeframe timeframe = null;
    private final boolean notificationsEnabled = false;
    private final boolean soundEnabled = false;
    private final boolean vibrationEnabled = false;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String watchlistType = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String lastFirstFiveScanDate = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long lastScanTimeMillis = null;
    
    public ScannerSettings(boolean hammerEnabled, boolean invertedHammerEnabled, boolean pinBarEnabled, boolean dojiEnabled, boolean redCandleEnabled, @org.jetbrains.annotations.NotNull()
    com.stockscanner.model.Timeframe timeframe, boolean notificationsEnabled, boolean soundEnabled, boolean vibrationEnabled, @org.jetbrains.annotations.NotNull()
    java.lang.String watchlistType, @org.jetbrains.annotations.Nullable()
    java.lang.String lastFirstFiveScanDate, @org.jetbrains.annotations.Nullable()
    java.lang.Long lastScanTimeMillis) {
        super();
    }
    
    public final boolean getHammerEnabled() {
        return false;
    }
    
    public final boolean getInvertedHammerEnabled() {
        return false;
    }
    
    public final boolean getPinBarEnabled() {
        return false;
    }
    
    public final boolean getDojiEnabled() {
        return false;
    }
    
    public final boolean getRedCandleEnabled() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stockscanner.model.Timeframe getTimeframe() {
        return null;
    }
    
    public final boolean getNotificationsEnabled() {
        return false;
    }
    
    public final boolean getSoundEnabled() {
        return false;
    }
    
    public final boolean getVibrationEnabled() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getWatchlistType() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getLastFirstFiveScanDate() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getLastScanTimeMillis() {
        return null;
    }
    
    public ScannerSettings() {
        super();
    }
    
    public final boolean component1() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component10() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component11() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component12() {
        return null;
    }
    
    public final boolean component2() {
        return false;
    }
    
    public final boolean component3() {
        return false;
    }
    
    public final boolean component4() {
        return false;
    }
    
    public final boolean component5() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stockscanner.model.Timeframe component6() {
        return null;
    }
    
    public final boolean component7() {
        return false;
    }
    
    public final boolean component8() {
        return false;
    }
    
    public final boolean component9() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stockscanner.model.ScannerSettings copy(boolean hammerEnabled, boolean invertedHammerEnabled, boolean pinBarEnabled, boolean dojiEnabled, boolean redCandleEnabled, @org.jetbrains.annotations.NotNull()
    com.stockscanner.model.Timeframe timeframe, boolean notificationsEnabled, boolean soundEnabled, boolean vibrationEnabled, @org.jetbrains.annotations.NotNull()
    java.lang.String watchlistType, @org.jetbrains.annotations.Nullable()
    java.lang.String lastFirstFiveScanDate, @org.jetbrains.annotations.Nullable()
    java.lang.Long lastScanTimeMillis) {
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
package com.stockscanner.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\t\n\u0002\bL\b\u0087\b\u0018\u00002\u00020\u0001B\u00bf\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0005\u0012\b\b\u0002\u0010 \u001a\u00020\u0005\u0012\b\b\u0002\u0010!\u001a\u00020\u0005\u0012\b\b\u0002\u0010\"\u001a\u00020\u0013\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%\u00a2\u0006\u0002\u0010&J\t\u0010L\u001a\u00020\u0003H\u00c6\u0003J\t\u0010M\u001a\u00020\u0005H\u00c6\u0003J\t\u0010N\u001a\u00020\u0003H\u00c6\u0003J\t\u0010O\u001a\u00020\u0003H\u00c6\u0003J\t\u0010P\u001a\u00020\u0003H\u00c6\u0003J\t\u0010Q\u001a\u00020\u0005H\u00c6\u0003J\t\u0010R\u001a\u00020\u0013H\u00c6\u0003J\t\u0010S\u001a\u00020\u0013H\u00c6\u0003J\t\u0010T\u001a\u00020\u0013H\u00c6\u0003J\t\u0010U\u001a\u00020\u0005H\u00c6\u0003J\t\u0010V\u001a\u00020\u0018H\u00c6\u0003J\t\u0010W\u001a\u00020\u0005H\u00c6\u0003J\t\u0010X\u001a\u00020\u0013H\u00c6\u0003J\t\u0010Y\u001a\u00020\u0005H\u00c6\u0003J\t\u0010Z\u001a\u00020\u0018H\u00c6\u0003J\t\u0010[\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\\\u001a\u00020\u0005H\u00c6\u0003J\t\u0010]\u001a\u00020\u0013H\u00c6\u0003J\t\u0010^\u001a\u00020\u0005H\u00c6\u0003J\t\u0010_\u001a\u00020\u0005H\u00c6\u0003J\t\u0010`\u001a\u00020\u0005H\u00c6\u0003J\t\u0010a\u001a\u00020\u0013H\u00c6\u0003J\t\u0010b\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0013H\u00c6\u0003J\u0010\u0010d\u001a\u0004\u0018\u00010%H\u00c6\u0003\u00a2\u0006\u0002\u0010:J\t\u0010e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010f\u001a\u00020\u0005H\u00c6\u0003J\t\u0010g\u001a\u00020\u0005H\u00c6\u0003J\t\u0010h\u001a\u00020\u0005H\u00c6\u0003J\t\u0010i\u001a\u00020\u0003H\u00c6\u0003J\t\u0010j\u001a\u00020\u0003H\u00c6\u0003J\u00c8\u0002\u0010k\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u00132\b\b\u0002\u0010\u001f\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\u00052\b\b\u0002\u0010\"\u001a\u00020\u00132\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%H\u00c6\u0001\u00a2\u0006\u0002\u0010lJ\u0013\u0010m\u001a\u00020\u00052\b\u0010n\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010o\u001a\u00020\u0003H\u00d6\u0001J\t\u0010p\u001a\u00020\u0013H\u00d6\u0001R\u0011\u0010\u0011\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010(R\u0011\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0011\u0010\u0015\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010*R\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010(R\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010(R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0019\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010*R\u0011\u0010\u0016\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010(R\u0011\u0010\u0017\u001a\u00020\u0018\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u0010(R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u00100R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u0010(R\u0013\u0010#\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u0010*R\u0015\u0010$\u001a\u0004\u0018\u00010%\u00a2\u0006\n\n\u0002\u0010;\u001a\u0004\b9\u0010:R\u0011\u0010\r\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u0010(R\u0011\u0010\u000e\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b=\u00100R\u0011\u0010\u0010\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u00100R\u0011\u0010\u000f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u00100R\u0011\u0010\u001f\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b@\u0010(R\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\bA\u0010(R\u0011\u0010\u001d\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\bB\u0010(R\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\bC\u0010(R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bD\u00100R\u0011\u0010 \u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\bE\u0010(R\u0011\u0010\u001e\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\bF\u0010*R\u0011\u0010!\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\bG\u0010(R\u0011\u0010\u001a\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\bH\u0010(R\u0011\u0010\u001b\u001a\u00020\u0018\u00a2\u0006\b\n\u0000\u001a\u0004\bI\u00104R\u0011\u0010\u001c\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bJ\u00100R\u0011\u0010\"\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\bK\u0010*\u00a8\u0006q"}, d2 = {"Lcom/stockscanner/entity/UserPreferenceEntity;", "", "id", "", "hammerEnabled", "", "invertedHammerEnabled", "pinBarEnabled", "dojiEnabled", "shootingStarEnabled", "emaCrossoverEnabled", "fastEmaPeriod", "slowEmaPeriod", "macdCrossoverEnabled", "macdFastPeriod", "macdSlowPeriod", "macdSignalPeriod", "breakoutEnabled", "breakoutStartTime", "", "breakoutEndTime", "breakoutType", "gapEnabled", "gapPercentage", "", "gapDirection", "volumeSpikeEnabled", "volumeSpikeMultiplier", "volumeSpikePeriod", "redCandleEnabled", "timeframe", "notificationsEnabled", "soundEnabled", "vibrationEnabled", "watchlistType", "lastFirstFiveScanDate", "lastScanTimeMillis", "", "(IZZZZZZIIZIIIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZDLjava/lang/String;ZDIZLjava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getBreakoutEnabled", "()Z", "getBreakoutEndTime", "()Ljava/lang/String;", "getBreakoutStartTime", "getBreakoutType", "getDojiEnabled", "getEmaCrossoverEnabled", "getFastEmaPeriod", "()I", "getGapDirection", "getGapEnabled", "getGapPercentage", "()D", "getHammerEnabled", "getId", "getInvertedHammerEnabled", "getLastFirstFiveScanDate", "getLastScanTimeMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getMacdCrossoverEnabled", "getMacdFastPeriod", "getMacdSignalPeriod", "getMacdSlowPeriod", "getNotificationsEnabled", "getPinBarEnabled", "getRedCandleEnabled", "getShootingStarEnabled", "getSlowEmaPeriod", "getSoundEnabled", "getTimeframe", "getVibrationEnabled", "getVolumeSpikeEnabled", "getVolumeSpikeMultiplier", "getVolumeSpikePeriod", "getWatchlistType", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IZZZZZZIIZIIIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZDLjava/lang/String;ZDIZLjava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/stockscanner/entity/UserPreferenceEntity;", "equals", "other", "hashCode", "toString", "app_debug"})
@androidx.room.Entity(tableName = "user_preferences")
public final class UserPreferenceEntity {
    @androidx.room.PrimaryKey()
    private final int id = 0;
    private final boolean hammerEnabled = false;
    private final boolean invertedHammerEnabled = false;
    private final boolean pinBarEnabled = false;
    private final boolean dojiEnabled = false;
    private final boolean shootingStarEnabled = false;
    private final boolean emaCrossoverEnabled = false;
    private final int fastEmaPeriod = 0;
    private final int slowEmaPeriod = 0;
    private final boolean macdCrossoverEnabled = false;
    private final int macdFastPeriod = 0;
    private final int macdSlowPeriod = 0;
    private final int macdSignalPeriod = 0;
    private final boolean breakoutEnabled = false;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String breakoutStartTime = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String breakoutEndTime = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String breakoutType = null;
    private final boolean gapEnabled = false;
    private final double gapPercentage = 0.0;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String gapDirection = null;
    private final boolean volumeSpikeEnabled = false;
    private final double volumeSpikeMultiplier = 0.0;
    private final int volumeSpikePeriod = 0;
    private final boolean redCandleEnabled = false;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String timeframe = null;
    private final boolean notificationsEnabled = false;
    private final boolean soundEnabled = false;
    private final boolean vibrationEnabled = false;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String watchlistType = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String lastFirstFiveScanDate = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long lastScanTimeMillis = null;
    
    public UserPreferenceEntity(int id, boolean hammerEnabled, boolean invertedHammerEnabled, boolean pinBarEnabled, boolean dojiEnabled, boolean shootingStarEnabled, boolean emaCrossoverEnabled, int fastEmaPeriod, int slowEmaPeriod, boolean macdCrossoverEnabled, int macdFastPeriod, int macdSlowPeriod, int macdSignalPeriod, boolean breakoutEnabled, @org.jetbrains.annotations.NotNull()
    java.lang.String breakoutStartTime, @org.jetbrains.annotations.NotNull()
    java.lang.String breakoutEndTime, @org.jetbrains.annotations.NotNull()
    java.lang.String breakoutType, boolean gapEnabled, double gapPercentage, @org.jetbrains.annotations.NotNull()
    java.lang.String gapDirection, boolean volumeSpikeEnabled, double volumeSpikeMultiplier, int volumeSpikePeriod, boolean redCandleEnabled, @org.jetbrains.annotations.NotNull()
    java.lang.String timeframe, boolean notificationsEnabled, boolean soundEnabled, boolean vibrationEnabled, @org.jetbrains.annotations.NotNull()
    java.lang.String watchlistType, @org.jetbrains.annotations.Nullable()
    java.lang.String lastFirstFiveScanDate, @org.jetbrains.annotations.Nullable()
    java.lang.Long lastScanTimeMillis) {
        super();
    }
    
    public final int getId() {
        return 0;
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
    
    public final boolean getShootingStarEnabled() {
        return false;
    }
    
    public final boolean getEmaCrossoverEnabled() {
        return false;
    }
    
    public final int getFastEmaPeriod() {
        return 0;
    }
    
    public final int getSlowEmaPeriod() {
        return 0;
    }
    
    public final boolean getMacdCrossoverEnabled() {
        return false;
    }
    
    public final int getMacdFastPeriod() {
        return 0;
    }
    
    public final int getMacdSlowPeriod() {
        return 0;
    }
    
    public final int getMacdSignalPeriod() {
        return 0;
    }
    
    public final boolean getBreakoutEnabled() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getBreakoutStartTime() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getBreakoutEndTime() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getBreakoutType() {
        return null;
    }
    
    public final boolean getGapEnabled() {
        return false;
    }
    
    public final double getGapPercentage() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getGapDirection() {
        return null;
    }
    
    public final boolean getVolumeSpikeEnabled() {
        return false;
    }
    
    public final double getVolumeSpikeMultiplier() {
        return 0.0;
    }
    
    public final int getVolumeSpikePeriod() {
        return 0;
    }
    
    public final boolean getRedCandleEnabled() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getTimeframe() {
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
    
    public UserPreferenceEntity() {
        super();
    }
    
    public final int component1() {
        return 0;
    }
    
    public final boolean component10() {
        return false;
    }
    
    public final int component11() {
        return 0;
    }
    
    public final int component12() {
        return 0;
    }
    
    public final int component13() {
        return 0;
    }
    
    public final boolean component14() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component15() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component16() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component17() {
        return null;
    }
    
    public final boolean component18() {
        return false;
    }
    
    public final double component19() {
        return 0.0;
    }
    
    public final boolean component2() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component20() {
        return null;
    }
    
    public final boolean component21() {
        return false;
    }
    
    public final double component22() {
        return 0.0;
    }
    
    public final int component23() {
        return 0;
    }
    
    public final boolean component24() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component25() {
        return null;
    }
    
    public final boolean component26() {
        return false;
    }
    
    public final boolean component27() {
        return false;
    }
    
    public final boolean component28() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component29() {
        return null;
    }
    
    public final boolean component3() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component30() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component31() {
        return null;
    }
    
    public final boolean component4() {
        return false;
    }
    
    public final boolean component5() {
        return false;
    }
    
    public final boolean component6() {
        return false;
    }
    
    public final boolean component7() {
        return false;
    }
    
    public final int component8() {
        return 0;
    }
    
    public final int component9() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stockscanner.entity.UserPreferenceEntity copy(int id, boolean hammerEnabled, boolean invertedHammerEnabled, boolean pinBarEnabled, boolean dojiEnabled, boolean shootingStarEnabled, boolean emaCrossoverEnabled, int fastEmaPeriod, int slowEmaPeriod, boolean macdCrossoverEnabled, int macdFastPeriod, int macdSlowPeriod, int macdSignalPeriod, boolean breakoutEnabled, @org.jetbrains.annotations.NotNull()
    java.lang.String breakoutStartTime, @org.jetbrains.annotations.NotNull()
    java.lang.String breakoutEndTime, @org.jetbrains.annotations.NotNull()
    java.lang.String breakoutType, boolean gapEnabled, double gapPercentage, @org.jetbrains.annotations.NotNull()
    java.lang.String gapDirection, boolean volumeSpikeEnabled, double volumeSpikeMultiplier, int volumeSpikePeriod, boolean redCandleEnabled, @org.jetbrains.annotations.NotNull()
    java.lang.String timeframe, boolean notificationsEnabled, boolean soundEnabled, boolean vibrationEnabled, @org.jetbrains.annotations.NotNull()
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
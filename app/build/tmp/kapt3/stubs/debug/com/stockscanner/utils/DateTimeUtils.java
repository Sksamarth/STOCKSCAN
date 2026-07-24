package com.stockscanner.utils;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0012R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/stockscanner/utils/DateTimeUtils;", "", "()V", "istZone", "Ljava/time/ZoneId;", "getIstZone", "()Ljava/time/ZoneId;", "uiDateTimeFormatter", "Ljava/time/format/DateTimeFormatter;", "upstoxDateFormatter", "formatUiDateTime", "", "epochMillis", "", "isAfterMarketHours", "", "isMarketOpen", "todayIst", "Ljava/time/LocalDate;", "upstoxDate", "date", "app_debug"})
public final class DateTimeUtils {
    @org.jetbrains.annotations.NotNull()
    private static final java.time.ZoneId istZone = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.time.format.DateTimeFormatter upstoxDateFormatter = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.time.format.DateTimeFormatter uiDateTimeFormatter = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.stockscanner.utils.DateTimeUtils INSTANCE = null;
    
    private DateTimeUtils() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.ZoneId getIstZone() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.LocalDate todayIst() {
        return null;
    }
    
    public final boolean isMarketOpen() {
        return false;
    }
    
    public final boolean isAfterMarketHours() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String upstoxDate(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate date) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String formatUiDateTime(long epochMillis) {
        return null;
    }
}
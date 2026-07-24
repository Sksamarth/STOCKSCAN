package com.stockscanner.scanner;

import com.stockscanner.model.Candle;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&\u00a8\u0006\u0006"}, d2 = {"Lcom/stockscanner/scanner/PatternScanner;", "", "matches", "", "candle", "Lcom/stockscanner/model/Candle;", "app_debug"})
public abstract interface PatternScanner {
    
    public abstract boolean matches(@org.jetbrains.annotations.NotNull()
    com.stockscanner.model.Candle candle);
}
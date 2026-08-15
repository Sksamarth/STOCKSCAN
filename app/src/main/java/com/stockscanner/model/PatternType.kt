package com.stockscanner.model

enum class PatternType(val label: String) {
    HAMMER("Hammer"),
    INVERTED_HAMMER("Inverted Hammer"),
    PIN_BAR("Pin Bar"),
    DOJI("Doji"),
    SHOOTING_STAR("Shooting Star"),
    EMA_CROSSOVER("EMA Crossover"),
    MACD_CROSSOVER("MACD Crossover"),
    RANGE_BREAKOUT("Range Breakout"),
    GAP_DETECTION("Gap Detection"),
    VOLUME_SPIKE("Volume Spike"),
    RED_CANDLE("Red Candle"),
    CUSTOM_MOVEMENT("Custom Movement")
}

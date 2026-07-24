package com.stockscanner.model

enum class PatternType(val label: String) {
    HAMMER("Hammer"),
    INVERTED_HAMMER("Inverted Hammer"),
    PIN_BAR("Pin Bar"),
    DOJI("Doji"),
    RED_CANDLE("Red Candle"),
    CUSTOM_MOVEMENT("Custom Movement")
}

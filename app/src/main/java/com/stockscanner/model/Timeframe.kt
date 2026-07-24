package com.stockscanner.model

enum class Timeframe(val label: String, val apiInterval: String) {
    FOUR_MINUTE("4 Minute", "4m"),
    FIVE_MINUTE("5 Minute", "5minute"),
    FIFTEEN_MINUTE("15 Minute", "15minute"),
    THIRTY_MINUTE("30 Minute", "30minute"),
    ONE_HOUR("1 Hour", "60minute"),
    ONE_DAY("Day Candle", "day")
}

package com.stockscanner.model

data class ScanResult(
    val symbol: String,
    val currentPrice: Double,
    val pattern: PatternType,
    val timeframe: Timeframe,
    val detectionTimeMillis: Long,
    val openPrice: Double? = null,
    val closePrice: Double? = null,
    val candleTimeMillis: Long,
    val companyName: String? = null,
    val isin: String? = null,
    val startDate: String? = null,
    val endDate: String? = null,
    val startClose: Double? = null,
    val endClose: Double? = null,
    val percentageChange: Double? = null,
    val direction: String? = null,
    val tradingDays: Int? = null,
    val fastEma: Double? = null,
    val slowEma: Double? = null,
    val volume: Long? = null,
    val avgVolume: Double? = null
)

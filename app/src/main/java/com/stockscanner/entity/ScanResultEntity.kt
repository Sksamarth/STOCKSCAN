package com.stockscanner.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "scan_results",
    indices = [Index(value = ["dedupeKey"], unique = true), Index(value = ["symbol"])]
)
data class ScanResultEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val symbol: String,
    val pattern: String,
    val timeframe: String,
    val detectedAtMillis: Long,
    val currentPrice: Double,
    val openPrice: Double?,
    val closePrice: Double?,
    val candleTimeMillis: Long,
    val dedupeKey: String,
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

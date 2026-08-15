package com.stockscanner.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_preferences")
data class UserPreferenceEntity(
    @PrimaryKey val id: Int = 1,
    val hammerEnabled: Boolean = true,
    val invertedHammerEnabled: Boolean = true,
    val pinBarEnabled: Boolean = true,
    val dojiEnabled: Boolean = true,
    val shootingStarEnabled: Boolean = true,
    val emaCrossoverEnabled: Boolean = true,
    val fastEmaPeriod: Int = 5,
    val slowEmaPeriod: Int = 21,
    val macdCrossoverEnabled: Boolean = true,
    val macdFastPeriod: Int = 12,
    val macdSlowPeriod: Int = 26,
    val macdSignalPeriod: Int = 9,
    val breakoutEnabled: Boolean = false,
    val breakoutStartTime: String = "09:15",
    val breakoutEndTime: String = "09:45",
    val breakoutType: String = "BOTH",
    val gapEnabled: Boolean = false,
    val gapPercentage: Double = 1.0,
    val gapDirection: String = "BOTH",
    val volumeSpikeEnabled: Boolean = false,
    val volumeSpikeMultiplier: Double = 2.0,
    val volumeSpikePeriod: Int = 20,
    val redCandleEnabled: Boolean = true,
    val timeframe: String = "FIFTEEN_MINUTE",
    val notificationsEnabled: Boolean = true,
    val soundEnabled: Boolean = true,
    val vibrationEnabled: Boolean = true,
    val watchlistType: String = "NIFTY_50",
    val lastFirstFiveScanDate: String? = null,
    val lastScanTimeMillis: Long? = null
)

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
    val redCandleEnabled: Boolean = true,
    val timeframe: String = "FIFTEEN_MINUTE",
    val notificationsEnabled: Boolean = true,
    val soundEnabled: Boolean = true,
    val vibrationEnabled: Boolean = true,
    val watchlistType: String = "NIFTY_50",
    val lastFirstFiveScanDate: String? = null,
    val lastScanTimeMillis: Long? = null
)

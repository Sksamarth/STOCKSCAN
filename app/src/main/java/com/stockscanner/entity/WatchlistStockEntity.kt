package com.stockscanner.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "watchlist",
    indices = [Index(value = ["symbol", "groupName"], unique = true)]
)
data class WatchlistStockEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val symbol: String,
    val companyName: String = "",
    val groupName: String = "",
    val instrumentKey: String,
    val sourceType: String,
    val isCustom: Boolean
)

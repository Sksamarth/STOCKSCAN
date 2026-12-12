package com.stockscanner.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "paper_positions")
data class PaperPositionEntity(
    @PrimaryKey val symbol: String,
    val companyName: String = "",
    val quantity: Int = 0,
    val averagePrice: Double = 0.0,
    val totalInvested: Double = 0.0,
    val lastUpdatedMillis: Long = System.currentTimeMillis()
)

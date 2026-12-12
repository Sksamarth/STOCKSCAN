package com.stockscanner.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "paper_trade_orders")
data class PaperTradeOrderEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val symbol: String,
    val companyName: String = "",
    val orderType: String, // "BUY" or "SELL"
    val quantity: Int,
    val price: Double,
    val totalAmount: Double,
    val timestampMillis: Long = System.currentTimeMillis()
)

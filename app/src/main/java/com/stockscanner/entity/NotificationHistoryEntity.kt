package com.stockscanner.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notification_history")
data class NotificationHistoryEntity(
    @PrimaryKey val dedupeKey: String,
    val createdAtMillis: Long
)

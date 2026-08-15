package com.stockscanner.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.stockscanner.dao.NotificationHistoryDao
import com.stockscanner.dao.ScanResultDao
import com.stockscanner.dao.UserPreferenceDao
import com.stockscanner.dao.WatchlistDao
import com.stockscanner.entity.NotificationHistoryEntity
import com.stockscanner.entity.ScanResultEntity
import com.stockscanner.entity.UserPreferenceEntity
import com.stockscanner.entity.WatchlistStockEntity

@Database(
    entities = [
        WatchlistStockEntity::class,
        ScanResultEntity::class,
        NotificationHistoryEntity::class,
        UserPreferenceEntity::class
    ],
    version = 14,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun watchlistDao(): WatchlistDao
    abstract fun scanResultDao(): ScanResultDao
    abstract fun notificationHistoryDao(): NotificationHistoryDao
    abstract fun userPreferenceDao(): UserPreferenceDao
}

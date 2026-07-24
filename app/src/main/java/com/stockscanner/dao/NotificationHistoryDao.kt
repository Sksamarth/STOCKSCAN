package com.stockscanner.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.stockscanner.entity.NotificationHistoryEntity

@Dao
interface NotificationHistoryDao {
    @Query("SELECT EXISTS(SELECT 1 FROM notification_history WHERE dedupeKey = :dedupeKey)")
    suspend fun exists(dedupeKey: String): Boolean

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(entry: NotificationHistoryEntity): Long
}

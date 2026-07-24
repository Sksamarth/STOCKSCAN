package com.stockscanner.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.stockscanner.entity.ScanResultEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ScanResultDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(items: List<ScanResultEntity>): List<Long>

    @Query("SELECT * FROM scan_results ORDER BY detectedAtMillis DESC")
    fun observeAll(): Flow<List<ScanResultEntity>>

    @Query("SELECT * FROM scan_results ORDER BY detectedAtMillis DESC")
    suspend fun getAll(): List<ScanResultEntity>

    @Query("SELECT COUNT(*) FROM scan_results WHERE pattern = :pattern AND detectedAtMillis >= :fromMillis")
    suspend fun countPatternSince(pattern: String, fromMillis: Long): Int

    @Query("DELETE FROM scan_results")
    suspend fun clearAll()
}

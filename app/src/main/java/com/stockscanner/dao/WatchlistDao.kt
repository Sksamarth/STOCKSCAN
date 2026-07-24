package com.stockscanner.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.stockscanner.entity.WatchlistStockEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WatchlistDao {
    @Query("SELECT * FROM watchlist ORDER BY symbol")
    fun observeAll(): Flow<List<WatchlistStockEntity>>

    @Query("SELECT * FROM watchlist ORDER BY symbol")
    suspend fun getAll(): List<WatchlistStockEntity>

    @Query("SELECT * FROM watchlist WHERE sourceType = :type ORDER BY symbol")
    suspend fun getBySourceType(type: String): List<WatchlistStockEntity>

    @Query("SELECT * FROM watchlist WHERE groupName = :name ORDER BY symbol")
    suspend fun getByGroupName(name: String): List<WatchlistStockEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<WatchlistStockEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: WatchlistStockEntity)

    @Query("SELECT DISTINCT groupName FROM watchlist WHERE sourceType = 'CUSTOM' AND groupName != ''")
    fun observeCustomGroupNames(): Flow<List<String>>

    @Query("DELETE FROM watchlist")
    suspend fun clearAll()

    @Query("DELETE FROM watchlist WHERE sourceType != 'CUSTOM'")
    suspend fun clearPredefined()

    @Query("DELETE FROM watchlist WHERE symbol = :symbol")
    suspend fun deleteBySymbol(symbol: String)

    @Query("DELETE FROM watchlist WHERE symbol = :symbol AND groupName = :group")
    suspend fun deleteFromGroup(symbol: String, group: String)
}

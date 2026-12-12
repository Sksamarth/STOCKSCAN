package com.stockscanner.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.stockscanner.entity.PaperPositionEntity
import com.stockscanner.entity.PaperTradeOrderEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PaperTradingDao {
    @Query("SELECT * FROM paper_positions ORDER BY symbol ASC")
    fun observeAllPositions(): Flow<List<PaperPositionEntity>>

    @Query("SELECT * FROM paper_positions ORDER BY symbol ASC")
    suspend fun getAllPositions(): List<PaperPositionEntity>

    @Query("SELECT * FROM paper_positions WHERE symbol = :symbol LIMIT 1")
    suspend fun getPositionBySymbol(symbol: String): PaperPositionEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertPosition(position: PaperPositionEntity)

    @Query("DELETE FROM paper_positions WHERE symbol = :symbol")
    suspend fun deletePosition(symbol: String)

    @Query("DELETE FROM paper_positions")
    suspend fun clearAllPositions()

    @Query("SELECT * FROM paper_trade_orders ORDER BY timestampMillis DESC")
    fun observeAllOrders(): Flow<List<PaperTradeOrderEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrder(order: PaperTradeOrderEntity)

    @Query("DELETE FROM paper_trade_orders")
    suspend fun clearAllOrders()
}

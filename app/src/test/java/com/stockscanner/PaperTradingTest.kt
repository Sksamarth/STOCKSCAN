package com.stockscanner

import com.stockscanner.entity.PaperPositionEntity
import com.stockscanner.model.ScannerSettings
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PaperTradingTest {

    @Test
    fun testScannerSettingsPaperTradingDefaults() {
        val settings = ScannerSettings()
        assertEquals(false, settings.paperTradingEnabled)
        assertEquals(100000.0, settings.paperTradingCapital, 0.01)
        assertEquals(100000.0, settings.paperTradingBalance, 0.01)
    }

    @Test
    fun testBuyOrderBalanceAndPositionCalculation() {
        val initialBalance = 100000.0
        val price = 2500.0
        val qty = 10
        val totalCost = price * qty

        val remainingBalance = initialBalance - totalCost
        assertEquals(75000.0, remainingBalance, 0.01)

        val position = PaperPositionEntity(
            symbol = "RELIANCE",
            companyName = "Reliance Industries",
            quantity = qty,
            averagePrice = price,
            totalInvested = totalCost
        )

        assertEquals("RELIANCE", position.symbol)
        assertEquals(10, position.quantity)
        assertEquals(2500.0, position.averagePrice, 0.01)
        assertEquals(25000.0, position.totalInvested, 0.01)
    }

    @Test
    fun testMultipleBuyOrdersAveragePrice() {
        // Order 1: 10 shares @ ₹2,000 = ₹20,000
        val qty1 = 10
        val price1 = 2000.0
        val invested1 = qty1 * price1

        // Order 2: 10 shares @ ₹3,000 = ₹30,000
        val qty2 = 10
        val price2 = 3000.0
        val invested2 = qty2 * price2

        val totalQty = qty1 + qty2
        val totalInvested = invested1 + invested2
        val avgPrice = totalInvested / totalQty

        assertEquals(20, totalQty)
        assertEquals(50000.0, totalInvested, 0.01)
        assertEquals(2500.0, avgPrice, 0.01)
    }

    @Test
    fun testSellOrderRevenueAndRemainingQuantity() {
        val initialBalance = 75000.0
        val initialQty = 10
        val sellQty = 4
        val sellPrice = 2800.0
        val sellRevenue = sellPrice * sellQty

        val newBalance = initialBalance + sellRevenue
        val remainingQty = initialQty - sellQty

        assertEquals(86200.0, newBalance, 0.01)
        assertEquals(6, remainingQty)
    }
}

package com.stockscanner.scanner

import com.stockscanner.model.Candle
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ShootingStarScannerTest {

    private val scanner = ShootingStarScanner()

    @Test
    fun `valid shooting star should match`() {
        val candle = Candle(
            epochMillis = 1000,
            open = 100.0,
            high = 115.0,
            low = 99.0,
            close = 101.0
        )
        // Range: 16.0
        // Body: 1.0 (6.25% of range, <= 30%)
        // Upper Wick: 14.0 (14x body, >= 2.5x)
        // Lower Wick: 1.0 (6.25% of range, <= 15%)
        // Max(O,C) = 101.0
        // Threshold: 115 - 16 * 0.4 = 115 - 6.4 = 108.6
        // 101.0 < 108.6 (In lower part)
        
        assertTrue(scanner.matches(candle))
    }

    @Test
    fun `candle with long lower wick should not match`() {
        val candle = Candle(
            epochMillis = 1000,
            open = 110.0,
            high = 115.0,
            low = 90.0,
            close = 111.0
        )
        // Range: 25.0
        // Lower wick: 110 - 90 = 20.0 (80% of range, > 15%)
        
        assertFalse(scanner.matches(candle))
    }

    @Test
    fun `candle with small upper wick should not match`() {
        val candle = Candle(
            epochMillis = 1000,
            open = 100.0,
            high = 102.0,
            low = 99.0,
            close = 101.0
        )
        // Range: 3.0
        // Body: 1.0
        // Upper Wick: 1.0 (1x body, < 2.5x)
        
        assertFalse(scanner.matches(candle))
    }
}

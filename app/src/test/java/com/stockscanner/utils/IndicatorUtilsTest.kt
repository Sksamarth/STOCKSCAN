package com.stockscanner.utils

import com.stockscanner.model.Candle
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class IndicatorUtilsTest {

    @Test
    fun `calculateEMA should return correct values`() {
        val candles = listOf(
            Candle(0, 0.0, 0.0, 0.0, 10.0),
            Candle(1, 0.0, 0.0, 0.0, 12.0),
            Candle(2, 0.0, 0.0, 0.0, 14.0),
            Candle(3, 0.0, 0.0, 0.0, 16.0),
            Candle(4, 0.0, 0.0, 0.0, 18.0)
        )
        
        // Period 3
        // SMA at index 2: (10+12+14)/3 = 12.0
        // Multiplier: 2/(3+1) = 0.5
        // EMA at index 3: (16 - 12) * 0.5 + 12 = 14.0
        // EMA at index 4: (18 - 14) * 0.5 + 14 = 16.0

        val emas = IndicatorUtils.calculateEMA(candles, 3)
        
        assertEquals(5, emas.size)
        assertNull(emas[0])
        assertNull(emas[1])
        assertEquals(12.0, emas[2]!!, 0.001)
        assertEquals(14.0, emas[3]!!, 0.001)
        assertEquals(16.0, emas[4]!!, 0.001)
    }

    @Test
    fun `crossover detection logic test`() {
        // Prev: fast=10, slow=11 (Fast < Slow)
        // Curr: fast=12, slow=11 (Fast > Slow)
        // Result: Crossed
        
        val prevFast = 10.0
        val prevSlow = 11.0
        val currFast = 12.0
        val currSlow = 11.0
        
        val crossed = (prevFast <= prevSlow && currFast > currSlow) || 
                      (prevFast >= prevSlow && currFast < currSlow)
        
        assertEquals(true, crossed)
    }

    @Test
    fun `gap percentage calculation test`() {
        val prevClose = 100.0
        val todayOpen = 102.5
        val gapPct = ((todayOpen - prevClose) / prevClose) * 100.0
        assertEquals(2.5, gapPct, 0.001)
        
        val todayOpenDown = 98.0
        val gapPctDown = ((todayOpenDown - prevClose) / prevClose) * 100.0
        assertEquals(-2.0, gapPctDown, 0.001)
    }

    @Test
    fun `calculateSMA should return correct average`() {
        val values = listOf(10.0, 20.0, 30.0, 40.0, 50.0)
        val period = 3
        
        // SMA at index 2: (10+20+30)/3 = 20.0
        // SMA at index 3: (20+30+40)/3 = 30.0
        // SMA at index 4: (30+40+50)/3 = 40.0
        
        val smas = IndicatorUtils.calculateSMA(values, period)
        
        assertEquals(5, smas.size)
        assertNull(smas[0])
        assertNull(smas[1])
        assertEquals(20.0, smas[2]!!, 0.001)
        assertEquals(30.0, smas[3]!!, 0.001)
        assertEquals(40.0, smas[4]!!, 0.001)
    }
}

package com.stockscanner.scanner

import com.stockscanner.model.Candle
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

class HammerScanner : PatternScanner {
    override fun matches(candle: Candle): Boolean {
        val totalRange = candle.high - candle.low
        if (totalRange <= 0.0) return false
        
        val body = abs(candle.close - candle.open)
        val upperWick = candle.high - max(candle.open, candle.close)
        val lowerWick = min(candle.open, candle.close) - candle.low
        
        // Updated Definition for Hammer:
        // 1. Lower wick is at least 2.5x the body size.
        // 2. Body is small, in the upper part of the range.
        // 3. Very small or no upper wick.
        
        val bodyIsSmall = body <= (totalRange * 0.3)
        val lowerWickIsLong = lowerWick >= (body * 2.5)
        val upperWickIsSmall = upperWick <= (totalRange * 0.15)
        val inUpperPart = min(candle.open, candle.close) > (candle.low + totalRange * 0.5)

        return bodyIsSmall && lowerWickIsLong && upperWickIsSmall && inUpperPart
    }
}

package com.stockscanner.scanner

import com.stockscanner.model.Candle
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

class ShootingStarScanner : PatternScanner {
    override fun matches(candle: Candle): Boolean {
        val totalRange = candle.high - candle.low
        if (totalRange <= 0.0) return false

        val body = abs(candle.close - candle.open)
        val upperWick = candle.high - max(candle.open, candle.close)
        val lowerWick = min(candle.open, candle.close) - candle.low

        // Definition for Shooting Star:
        // 1. Upper wick is at least 2.5x the body size.
        // 2. Body is small, in the lower part of the range (bottom 1/3 preferred).
        // 3. Very small or no lower wick.
        
        val bodyIsSmall = body <= (totalRange * 0.3)
        val upperWickIsLong = upperWick >= (body * 2.5)
        val lowerWickIsSmall = lowerWick <= (totalRange * 0.15)
        val inLowerPart = max(candle.open, candle.close) < (candle.high - totalRange * 0.4)

        return bodyIsSmall && upperWickIsLong && lowerWickIsSmall && inLowerPart
    }
}

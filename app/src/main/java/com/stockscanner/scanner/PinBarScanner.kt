package com.stockscanner.scanner

import com.stockscanner.model.Candle
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

class PinBarScanner : PatternScanner {
    override fun matches(candle: Candle): Boolean {
        val totalRange = candle.high - candle.low
        if (totalRange <= 0.0) return false

        val body = abs(candle.close - candle.open)
        val upperWick = candle.high - max(candle.open, candle.close)
        val lowerWick = min(candle.open, candle.close) - candle.low

        // Updated Definition for Pin Bar:
        // 1. One wick must be at least 2.5x the body size.
        // 2. The body must be relatively small (less than 25% of total range).
        // 3. The opposite wick must be small (less than 15% of total range).

        val bodyIsSmall = body <= (totalRange * 0.25)
        
        // Bullish Pin: Long lower tail, tiny body, small upper wick
        val bullishPin = (lowerWick >= body * 2.5) && bodyIsSmall && (upperWick <= totalRange * 0.15)
        
        // Bearish Pin: Long upper tail, tiny body, small lower wick
        val bearishPin = (upperWick >= body * 2.5) && bodyIsSmall && (lowerWick <= totalRange * 0.15)

        return bullishPin || bearishPin
    }
}

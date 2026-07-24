package com.stockscanner.scanner

import com.stockscanner.model.Candle
import kotlin.math.abs

class DojiScanner : PatternScanner {
    override fun matches(candle: Candle): Boolean {
        val totalRange = candle.high - candle.low
        if (totalRange <= 0.0) return false

        val body = abs(candle.close - candle.open)
        
        // Standard Doji Definition:
        // 1. Body is very small (less than 5% of total range)
        // 2. Open and Close are near the middle (not required for basic Doji, but ensures it's not a Pin Bar)
        
        return body <= (totalRange * 0.05)
    }
}

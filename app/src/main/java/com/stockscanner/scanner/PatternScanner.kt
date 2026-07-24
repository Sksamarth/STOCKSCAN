package com.stockscanner.scanner

import com.stockscanner.model.Candle

interface PatternScanner {
    fun matches(candle: Candle): Boolean
}

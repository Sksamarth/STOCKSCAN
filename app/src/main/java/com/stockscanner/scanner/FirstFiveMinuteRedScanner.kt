package com.stockscanner.scanner

import com.stockscanner.model.Candle

class FirstFiveMinuteRedScanner : PatternScanner {
    override fun matches(candle: Candle): Boolean = candle.open > candle.close
}

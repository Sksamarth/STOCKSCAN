package com.stockscanner.utils

import com.stockscanner.ui.components.formatTradingViewSymbol
import org.junit.Assert.assertEquals
import org.junit.Test

class TradingViewSymbolTest {

    @Test
    fun `test formatTradingViewSymbol strips suffix and normalizes exchange`() {
        assertEquals("NSE:RELIANCE", formatTradingViewSymbol("RELIANCE"))
        assertEquals("NSE:RELIANCE", formatTradingViewSymbol("RELIANCE.NS"))
        assertEquals("NSE:RELIANCE", formatTradingViewSymbol("NSE:RELIANCE.NS"))
        assertEquals("NSE:RELIANCE", formatTradingViewSymbol("NSE:RELIANCE"))
        assertEquals("NSE:INFY", formatTradingViewSymbol("INFY-EQ"))
    }

    @Test
    fun `test formatTradingViewSymbol handles BSE stocks correctly`() {
        assertEquals("BSE:TATAMOTORS", formatTradingViewSymbol("TATAMOTORS.BO"))
        assertEquals("BSE:TATAMOTORS", formatTradingViewSymbol("BSE:TATAMOTORS.BO"))
        assertEquals("BSE:TATAMOTORS", formatTradingViewSymbol("BSE:TATAMOTORS"))
    }
}

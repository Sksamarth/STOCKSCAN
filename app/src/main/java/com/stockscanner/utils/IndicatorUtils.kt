package com.stockscanner.utils

import com.stockscanner.model.Candle

object IndicatorUtils {
    /**
     * Calculates Exponential Moving Average (EMA) for a list of candles.
     * Returns a list of the same size as input, with nulls for values that couldn't be calculated.
     */
    fun calculateEMA(candles: List<Candle>, period: Int): List<Double?> {
        val prices = candles.map { it.close }
        return calculateEMAFromPrices(prices, period)
    }

    private fun calculateEMAFromPrices(prices: List<Double>, period: Int): List<Double?> {
        if (prices.size < period) {
            return List(prices.size) { null }
        }

        val results = mutableListOf<Double?>()
        val multiplier = 2.0 / (period + 1)

        var sma = 0.0
        for (i in 0 until period) {
            sma += prices[i]
            results.add(null)
        }
        sma /= period
        results[period - 1] = sma

        var previousEma = sma
        for (i in period until prices.size) {
            val currentEma = (prices[i] - previousEma) * multiplier + previousEma
            results.add(currentEma)
            previousEma = currentEma
        }

        return results
    }

    data class MACDResult(
        val macdLine: List<Double?>,
        val signalLine: List<Double?>,
        val histogram: List<Double?>
    )

    fun calculateMACD(candles: List<Candle>, fast: Int, slow: Int, signal: Int): MACDResult {
        val prices = candles.map { it.close }
        val fastEma = calculateEMAFromPrices(prices, fast)
        val slowEma = calculateEMAFromPrices(prices, slow)

        val macdLine = fastEma.zip(slowEma) { f, s ->
            if (f != null && s != null) f - s else null
        }

        val macdPricesForSignal = macdLine.map { it ?: 0.0 }
        val signalLine = calculateEMAFromPrices(macdPricesForSignal, signal)
        
        // Adjust signal line nulls based on macd line availability
        val adjustedSignalLine = signalLine.mapIndexed { index, s ->
            if (macdLine[index] == null) null else s
        }

        val histogram = macdLine.zip(adjustedSignalLine) { m, s ->
            if (m != null && s != null) m - s else null
        }

        return MACDResult(macdLine, adjustedSignalLine, histogram)
    }

    fun calculateSMA(values: List<Double>, period: Int): List<Double?> {
        if (values.size < period) {
            return List(values.size) { null }
        }

        val results = mutableListOf<Double?>()
        for (i in 0 until period - 1) {
            results.add(null)
        }

        for (i in period - 1 until values.size) {
            val sum = values.subList(i - period + 1, i + 1).sum()
            results.add(sum / period)
        }

        return results
    }
}

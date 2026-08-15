package com.stockscanner.repository

import com.stockscanner.model.Candle
import com.stockscanner.model.Timeframe
import com.stockscanner.network.YahooFinanceApi
import com.stockscanner.utils.DateTimeUtils
import java.time.LocalDate
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MarketRepository @Inject constructor(
    private val api: YahooFinanceApi
) {
    suspend fun getLatestCandles(instrumentKey: String, timeframe: Timeframe, targetDate: LocalDate = DateTimeUtils.todayIst()): List<Candle> {
        return try {
            val interval = when(timeframe) {
                Timeframe.FOUR_MINUTE -> "1m" // Yahoo doesn't support 4m, we aggregate 1m
                Timeframe.FIVE_MINUTE -> "5m"
                Timeframe.FIFTEEN_MINUTE -> "15m"
                Timeframe.THIRTY_MINUTE -> "30m"
                Timeframe.ONE_HOUR -> "60m"
                Timeframe.ONE_DAY -> "1d"
            }
            
            val isToday = targetDate == DateTimeUtils.todayIst()
            
            val response = if (isToday) {
                // For Today: Use 1d or 1mo range relative to now
                val range = if (timeframe == Timeframe.ONE_DAY) "6mo" else "5d"
                api.getChartData(symbol = instrumentKey, interval = interval, range = range)
            } else {
                // For Custom Date: Use specific period1 and period2
                // Ensure we get enough "back candles" for indicators (e.g. Volume SMA 20)
                // Fetching from 3 months back for Daily, or 5 days back for Intraday
                val startSecs = if (timeframe == Timeframe.ONE_DAY) {
                    targetDate.minusMonths(3).atStartOfDay(DateTimeUtils.istZone).toEpochSecond()
                } else {
                    targetDate.minusDays(5).atStartOfDay(DateTimeUtils.istZone).toEpochSecond()
                }
                val endSecs = targetDate.plusDays(1).atStartOfDay(DateTimeUtils.istZone).toEpochSecond()
                
                api.getChartData(
                    symbol = instrumentKey, 
                    interval = interval, 
                    period1 = startSecs, 
                    period2 = endSecs
                )
            }
            
            val result = response.chart.result?.firstOrNull() ?: return emptyList()
            val timestamps = result.timestamps ?: return emptyList()
            val quote = result.indicators.quote.firstOrNull() ?: return emptyList()
            
            val baseCandles = mutableListOf<Candle>()
            for (i in timestamps.indices) {
                val open = quote.open?.get(i) ?: continue
                val high = quote.high?.get(i) ?: continue
                val low = quote.low?.get(i) ?: continue
                val close = quote.close?.get(i) ?: continue
                val volume = result.indicators.quote.firstOrNull()?.volume?.get(i)
                
                baseCandles.add(Candle(
                    epochMillis = timestamps[i] * 1000,
                    open = open,
                    high = high,
                    low = low,
                    close = close,
                    volume = volume
                ))
            }
            
            var sorted = baseCandles.sortedBy { it.epochMillis }
            if (sorted.isEmpty()) return emptyList()

            // Handle 4m Aggregation
            if (timeframe == Timeframe.FOUR_MINUTE) {
                val aggregated = mutableListOf<Candle>()
                // Group by 4m windows
                val chunked = sorted.chunked(4)
                for (chunk in chunked) {
                    if (chunk.isEmpty()) continue
                    aggregated.add(Candle(
                        epochMillis = chunk.first().epochMillis,
                        open = chunk.first().open,
                        high = chunk.maxOf { it.high },
                        low = chunk.minOf { it.low },
                        close = chunk.last().close
                    ))
                }
                sorted = aggregated
            }

            // If scanning Today, strictly pick the last CLOSED candle
            if (isToday) {
                val last = sorted.last()
                
                val isLastCandleLive = if (timeframe == Timeframe.ONE_DAY) {
                    // For Day Candle: It is "Live" if the market is currently open
                    DateTimeUtils.isMarketOpen()
                } else {
                    // For Intraday: It is "Live" if current time is within the candle duration + buffer
                    val timeframeMillis = when(timeframe) {
                        Timeframe.FOUR_MINUTE -> 4 * 60 * 1000L
                        Timeframe.FIVE_MINUTE -> 5 * 60 * 1000L
                        Timeframe.FIFTEEN_MINUTE -> 15 * 60 * 1000L
                        Timeframe.THIRTY_MINUTE -> 30 * 60 * 1000L
                        Timeframe.ONE_HOUR -> 60 * 60 * 1000L
                        else -> 0L
                    }
                    (System.currentTimeMillis() - last.epochMillis) < (timeframeMillis + 60000L) // 1 min buffer
                }
                
                if (isLastCandleLive && sorted.size >= 2) {
                    sorted.dropLast(1)
                } else {
                    sorted
                }
            } else {
                // For past dates, all candles are closed
                sorted
            }
        } catch (e: Exception) {
            android.util.Log.e("Scanner", "YF Error for $instrumentKey: ${e.message}")
            emptyList()
        }
    }

    suspend fun getFirstFiveMinuteCandle(instrumentKey: String, day: LocalDate): Candle? {
        // For YF, we'll just fetch today's 5m data and take the first one
        val candles = getLatestCandles(instrumentKey, Timeframe.FIVE_MINUTE, day)
        return candles.firstOrNull()
    }

    suspend fun getLastTradedPrice(instrumentKey: String): Double {
        return try {
            val response = api.getChartData(symbol = instrumentKey, interval = "1m", range = "1d")
            response.chart.result?.firstOrNull()?.meta?.lastPrice ?: 0.0
        } catch (e: Exception) {
            0.0
        }
    }

    suspend fun getChartDataRaw(symbol: String, interval: String, period1: Long, period2: Long): com.stockscanner.network.YfChartResponse {
        return api.getChartData(symbol, interval, period1 = period1, period2 = period2)
    }
}

package com.stockscanner.repository

import com.stockscanner.dao.ScanResultDao
import com.stockscanner.dao.UserPreferenceDao
import com.stockscanner.dao.WatchlistDao
import com.stockscanner.entity.ScanResultEntity
import com.stockscanner.entity.UserPreferenceEntity
import com.stockscanner.entity.WatchlistStockEntity
import com.stockscanner.model.PatternType
import com.stockscanner.model.ScanResult
import com.stockscanner.model.ScannerSettings
import com.stockscanner.model.Timeframe
import com.stockscanner.scanner.DojiScanner
import com.stockscanner.scanner.HammerScanner
import com.stockscanner.scanner.InvertedHammerScanner
import com.stockscanner.scanner.PinBarScanner
import com.stockscanner.scanner.ShootingStarScanner
import com.stockscanner.utils.DateTimeUtils
import com.stockscanner.utils.IndicatorUtils
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.*

@Singleton
class ScanRepository @Inject constructor(
    private val watchlistDao: WatchlistDao,
    private val resultDao: ScanResultDao,
    private val preferenceDao: UserPreferenceDao,
    private val marketRepository: MarketRepository
) {
    private val hammerScanner = HammerScanner()
    private val invertedHammerScanner = InvertedHammerScanner()
    private val pinBarScanner = PinBarScanner()
    private val dojiScanner = DojiScanner()
    private val shootingStarScanner = ShootingStarScanner()

    fun observeResults(): Flow<List<ScanResult>> =
        resultDao.observeAll().map { items ->
            items.map { it.toDomain() }
        }

    fun observeSettings(): Flow<ScannerSettings> = preferenceDao.observe().map { it.toDomain() }

    fun observeWatchlist(): Flow<List<WatchlistStockEntity>> = watchlistDao.observeAll()

    fun observeCustomGroupNames(): Flow<List<String>> = watchlistDao.observeCustomGroupNames()

    suspend fun getSettings(): ScannerSettings = preferenceDao.get().toDomain()

    suspend fun updateSettings(newSettings: ScannerSettings) {
        preferenceDao.upsert(newSettings.toEntity())
    }

    suspend fun ensureWatchlistLoaded(type: String) {
        val predefinedTypes = listOf(
            "NIFTY_50", "NIFTY_NEXT_50", "NIFTY_100", "NIFTY_BANK", 
            "NIFTY_500", "NIFTY_1000", "FO_STOCKS", "ALL"
        )
        if (type == "CUSTOM" || !predefinedTypes.contains(type)) return
        val existing = watchlistDao.getAll()
        if (existing.any { it.sourceType == type }) return
        val predefined = PredefinedWatchlists.toEntities(type)
        watchlistDao.upsertAll(predefined)
    }

    suspend fun setWatchlistType(type: String) {
        val settings = getSettings().copy(watchlistType = type)
        updateSettings(settings)
        val predefinedTypes = listOf(
            "NIFTY_50", "NIFTY_NEXT_50", "NIFTY_100", "NIFTY_BANK", 
            "NIFTY_500", "NIFTY_1000", "FO_STOCKS", "ALL"
        )
        if (type == "CUSTOM" || !predefinedTypes.contains(type)) return
        watchlistDao.clearPredefined()
        watchlistDao.upsertAll(PredefinedWatchlists.toEntities(type))
    }

    suspend fun addCustomStock(symbol: String, instrumentKey: String, groupName: String, companyName: String = "") {
        watchlistDao.upsert(
            WatchlistStockEntity(
                symbol = symbol.uppercase(),
                companyName = companyName,
                groupName = groupName,
                instrumentKey = instrumentKey,
                sourceType = "CUSTOM",
                isCustom = true
            )
        )
    }

    suspend fun removeStock(symbol: String, groupName: String) {
        watchlistDao.deleteFromGroup(symbol.uppercase(), groupName)
    }

    suspend fun runScan(targetDate: LocalDate = DateTimeUtils.todayIst()): List<ScanResult> {
        val settings = getSettings()
        val type = settings.watchlistType
        ensureWatchlistLoaded(type)
        
        resultDao.clearAll()
        
        val watchlist = when {
            listOf(
                "NIFTY_50", "NIFTY_NEXT_50", "NIFTY_100", "NIFTY_BANK", 
                "NIFTY_500", "NIFTY_1000", "FO_STOCKS", "ALL"
            ).contains(type) -> {
                watchlistDao.getBySourceType(type)
            }
            type == "CUSTOM" -> {
                watchlistDao.getBySourceType("CUSTOM")
            }
            else -> {
                watchlistDao.getByGroupName(type)
            }
        }

        val matches = java.util.Collections.synchronizedList(mutableListOf<ScanResult>())
        var processedCount = 0
        var failedCount = 0
        val totalToProcess = watchlist.size

        coroutineScope {
            // Process in batches of 10 for massive speedup while respecting API limits
            watchlist.chunked(10).forEach { chunk ->
                val deferreds = chunk.map { stock ->
                    async {
                        processSingleStock(stock, settings, targetDate)
                    }
                }

                val resultsList = deferreds.awaitAll()
                resultsList.forEach { results ->
                    if (results != null) {
                        matches.addAll(results)
                    } else {
                        failedCount++
                    }
                }
                
                processedCount += chunk.size
                val latestSymbol = chunk.last().symbol
                updateScanMessage("Scanning $processedCount/$totalToProcess: $latestSymbol\nMatches: ${matches.size} | Failed: $failedCount")
            }
        }
        
        val finalResults = matches.toList()
        persistResults(finalResults)
        updateSettings(settings.copy(lastScanTimeMillis = System.currentTimeMillis()))
        return finalResults
    }

    private suspend fun processSingleStock(
        stock: WatchlistStockEntity,
        settings: ScannerSettings,
        targetDate: LocalDate
    ): List<ScanResult>? {
        try {
            val allCandles = marketRepository.getLatestCandles(stock.instrumentKey, settings.timeframe, targetDate)
            if (allCandles.isEmpty()) return null

            val isToday = targetDate == DateTimeUtils.todayIst()
            val lastCandle = allCandles.last()
            val isLastCandleLive = isToday && checkIfLive(lastCandle, settings.timeframe)
            
            val closedCandles = if (isLastCandleLive) allCandles.dropLast(1) else allCandles
            
            var targetDayClosed = closedCandles
            if (!isToday) {
                val targetEndOfDayMillis = targetDate.plusDays(1).atStartOfDay(DateTimeUtils.istZone).toInstant().toEpochMilli()
                targetDayClosed = closedCandles.filter { it.epochMillis < targetEndOfDayMillis }
            }
            
            val latest = targetDayClosed.lastOrNull()
            val results = mutableListOf<ScanResult>()

            if (latest != null) {
                val ltp = latest.close

                if (settings.hammerEnabled && hammerScanner.matches(latest)) {
                    results += makeResult(stock.symbol, ltp, PatternType.HAMMER, settings.timeframe, latest.epochMillis)
                }
                if (settings.invertedHammerEnabled && invertedHammerScanner.matches(latest)) {
                    results += makeResult(stock.symbol, ltp, PatternType.INVERTED_HAMMER, settings.timeframe, latest.epochMillis)
                }
                if (settings.pinBarEnabled && pinBarScanner.matches(latest)) {
                    results += makeResult(stock.symbol, ltp, PatternType.PIN_BAR, settings.timeframe, latest.epochMillis)
                }
                if (settings.dojiEnabled && dojiScanner.matches(latest)) {
                    results += makeResult(stock.symbol, ltp, PatternType.DOJI, settings.timeframe, latest.epochMillis)
                }
                if (settings.shootingStarEnabled && shootingStarScanner.matches(latest)) {
                    results += makeResult(stock.symbol, ltp, PatternType.SHOOTING_STAR, settings.timeframe, latest.epochMillis)
                }

                // EMA
                if (settings.emaCrossoverEnabled && targetDayClosed.size >= maxOf(settings.fastEmaPeriod, settings.slowEmaPeriod) + 1) {
                    val fastEmas = IndicatorUtils.calculateEMA(targetDayClosed, settings.fastEmaPeriod)
                    val slowEmas = IndicatorUtils.calculateEMA(targetDayClosed, settings.slowEmaPeriod)
                    val currFast = fastEmas.lastOrNull()
                    val currSlow = slowEmas.lastOrNull()
                    val prevFast = fastEmas.getOrNull(fastEmas.size - 2)
                    val prevSlow = slowEmas.getOrNull(slowEmas.size - 2)

                    if (currFast != null && currSlow != null && prevFast != null && prevSlow != null) {
                        // Bullish Cross: Fast crosses above Slow
                        val bullish = prevFast <= prevSlow && currFast > currSlow
                        // Bearish Cross: Fast crosses below Slow
                        val bearish = prevFast >= prevSlow && currFast < currSlow
                        
                        if (bullish || bearish) {
                            results += makeResult(stock.symbol, ltp, PatternType.EMA_CROSSOVER, settings.timeframe, latest.epochMillis, fastEma = currFast, slowEma = currSlow)
                        }
                    }
                }

                // MACD
                if (settings.macdCrossoverEnabled && targetDayClosed.size >= maxOf(settings.macdFastPeriod, settings.macdSlowPeriod) + settings.macdSignalPeriod) {
                    val macdResult = IndicatorUtils.calculateMACD(targetDayClosed, settings.macdFastPeriod, settings.macdSlowPeriod, settings.macdSignalPeriod)
                    val currMacd = macdResult.macdLine.lastOrNull()
                    val currSignal = macdResult.signalLine.lastOrNull()
                    val prevMacd = macdResult.macdLine.getOrNull(macdResult.macdLine.size - 2)
                    val prevSignal = macdResult.signalLine.getOrNull(macdResult.signalLine.size - 2)

                    if (currMacd != null && currSignal != null && prevMacd != null && prevSignal != null) {
                        if ((prevMacd <= prevSignal && currMacd > currSignal) || (prevMacd >= prevSignal && currMacd < currSignal)) {
                            results += makeResult(stock.symbol, ltp, PatternType.MACD_CROSSOVER, settings.timeframe, latest.epochMillis)
                        }
                    }
                }

                // Breakout
                if (settings.breakoutEnabled) {
                    val startTime = try { java.time.LocalTime.parse(settings.breakoutStartTime) } catch (e: Exception) { null }
                    val endTime = try { java.time.LocalTime.parse(settings.breakoutEndTime) } catch (e: Exception) { null }
                    if (startTime != null && endTime != null) {
                        val rangeCandles = targetDayClosed.filter { candle ->
                            val time = java.time.Instant.ofEpochMilli(candle.epochMillis).atZone(DateTimeUtils.istZone).toLocalTime()
                            (time.isAfter(startTime) || time == startTime) && time.isBefore(endTime)
                        }
                        if (rangeCandles.isNotEmpty()) {
                            val rangeHigh = rangeCandles.maxOf { it.high }
                            val rangeLow = rangeCandles.minOf { it.low }
                            val prevClose = targetDayClosed.getOrNull(targetDayClosed.size - 2)?.close ?: 0.0
                            val currClose = latest.close
                            val brokeHigh = (settings.breakoutType == "HIGH" || settings.breakoutType == "BOTH") && (prevClose <= rangeHigh && currClose > rangeHigh)
                            val brokeLow = (settings.breakoutType == "LOW" || settings.breakoutType == "BOTH") && (prevClose >= rangeLow && currClose < rangeLow)
                            if (brokeHigh || brokeLow) {
                                results += makeResult(stock.symbol, ltp, PatternType.RANGE_BREAKOUT, settings.timeframe, latest.epochMillis)
                            }
                        }
                    }
                }

                // Volume Spike
                if (settings.volumeSpikeEnabled && targetDayClosed.size >= settings.volumeSpikePeriod + 1) {
                    val volumes = targetDayClosed.map { it.volume?.toDouble() ?: 0.0 }
                    val avgVolumes = IndicatorUtils.calculateSMA(volumes.dropLast(1), settings.volumeSpikePeriod)
                    val avgVol = avgVolumes.lastOrNull()
                    val currVol = volumes.last()
                    if (avgVol != null && avgVol > 0 && currVol >= avgVol * settings.volumeSpikeMultiplier) {
                        results += makeResult(stock.symbol, ltp, PatternType.VOLUME_SPIKE, settings.timeframe, latest.epochMillis, volume = latest.volume, avgVolume = avgVol)
                    }
                }

                if (settings.redCandleEnabled && latest.close < latest.open) {
                    results += makeResult(stock.symbol, ltp, PatternType.RED_CANDLE, settings.timeframe, latest.epochMillis, open = latest.open, close = latest.close)
                }
            }

            // Gap Detection
            if (settings.gapEnabled && allCandles.size >= 2) {
                val targetDayStart = targetDate.atStartOfDay(DateTimeUtils.istZone).toInstant().toEpochMilli()
                val targetDayEnd = targetDate.plusDays(1).atStartOfDay(DateTimeUtils.istZone).toInstant().toEpochMilli()
                
                // 1. Get the very first candle of the target day (Market Open)
                val dayOpeningCandle = allCandles.firstOrNull { it.epochMillis >= targetDayStart && it.epochMillis < targetDayEnd }
                
                // 2. Identify all candles belonging to the PREVIOUS trading day
                val previousCandles = allCandles.filter { it.epochMillis < targetDayStart }
                val lastPrevCandle = previousCandles.lastOrNull()
                
                if (dayOpeningCandle != null && lastPrevCandle != null) {
                    val prevDayInstant = java.time.Instant.ofEpochMilli(lastPrevCandle.epochMillis).atZone(DateTimeUtils.istZone).toLocalDate()
                    val prevDayStart = prevDayInstant.atStartOfDay(DateTimeUtils.istZone).toInstant().toEpochMilli()
                    
                    val fullPrevDayCandles = previousCandles.filter { it.epochMillis >= prevDayStart }
                    
                    if (fullPrevDayCandles.isNotEmpty()) {
                        val prevHigh = fullPrevDayCandles.maxOf { it.high }
                        val prevLow = fullPrevDayCandles.minOf { it.low }
                        val todayOpen = dayOpeningCandle.open
                        
                        var gapPct = 0.0
                        var matchesDirection = false
                        
                        when (settings.gapDirection) {
                            "UP" -> {
                                if (todayOpen > prevHigh) {
                                    gapPct = ((todayOpen - prevHigh) / prevHigh) * 100.0
                                    matchesDirection = true
                                }
                            }
                            "DOWN" -> {
                                if (todayOpen < prevLow) {
                                    gapPct = ((todayOpen - prevLow) / prevLow) * 100.0
                                    matchesDirection = true
                                }
                            }
                            else -> { // BOTH
                                if (todayOpen > prevHigh) {
                                    gapPct = ((todayOpen - prevHigh) / prevHigh) * 100.0
                                    matchesDirection = true
                                } else if (todayOpen < prevLow) {
                                    gapPct = ((todayOpen - prevLow) / prevLow) * 100.0
                                    matchesDirection = true
                                }
                            }
                        }

                        val meetsThreshold = Math.abs(gapPct) >= settings.gapPercentage
                        
                        if (matchesDirection && meetsThreshold) {
                            results += makeResult(
                                symbol = stock.symbol, 
                                ltp = if (isToday) marketRepository.getLastTradedPrice(stock.instrumentKey) else dayOpeningCandle.close, 
                                pattern = PatternType.GAP_DETECTION, 
                                timeframe = settings.timeframe, 
                                candleTime = dayOpeningCandle.epochMillis
                            )
                        }
                    }
                }
            }
            return results
        } catch (e: Exception) {
            return null
        }
    }

    suspend fun runCustomScan(
        startDate: LocalDate,
        endDate: LocalDate,
        targetPercentage: Double,
        direction: com.stockscanner.viewmodel.MovementDirection,
        universeType: String,
        volumeThreshold: Long? = null,
        movementEnabled: Boolean = true
    ): List<ScanResult> {
        ensureWatchlistLoaded(universeType)
        resultDao.clearAll()

        val watchlist = when {
            listOf("NIFTY_50", "NIFTY_100", "NIFTY_200", "NIFTY_500", "NIFTY_1000", "FO_STOCKS", "ALL").contains(universeType) -> {
                watchlistDao.getBySourceType(universeType)
            }
            universeType == "CUSTOM" -> {
                watchlistDao.getBySourceType("CUSTOM")
            }
            else -> {
                watchlistDao.getByGroupName(universeType)
            }
        }

        val matches = java.util.Collections.synchronizedList(mutableListOf<ScanResult>())
        var processedCount = 0
        var failedCount = 0
        val totalToProcess = watchlist.size

        coroutineScope {
            watchlist.chunked(10).forEach { chunk ->
                val deferreds = chunk.map { stock ->
                    async {
                        processCustomSingleStock(stock, startDate, endDate, targetPercentage, direction, volumeThreshold, movementEnabled)
                    }
                }
                val resultsList = deferreds.awaitAll()
                resultsList.forEach { result ->
                    if (result != null) {
                        matches.add(result)
                    } else {
                        failedCount++
                    }
                }
                processedCount += chunk.size
                updateScanMessage("Scanning $processedCount/$totalToProcess: ${chunk.last().symbol}\nMatches: ${matches.size} | Failed: $failedCount")
            }
        }

        val finalResults = matches.toList()
        persistResults(finalResults)
        return finalResults
    }

    private suspend fun processCustomSingleStock(
        stock: WatchlistStockEntity,
        startDate: LocalDate,
        endDate: LocalDate,
        targetPercentage: Double,
        direction: com.stockscanner.viewmodel.MovementDirection,
        volumeThreshold: Long?,
        movementEnabled: Boolean
    ): ScanResult? {
        try {
            val startSecs = startDate.minusDays(15).atStartOfDay(DateTimeUtils.istZone).toEpochSecond()
            val endSecs = endDate.plusDays(1).atStartOfDay(DateTimeUtils.istZone).toEpochSecond()
            
            val response = marketRepository.getChartDataRaw(stock.instrumentKey, "1d", startSecs, endSecs)
            val timestamps = response.chart.result?.firstOrNull()?.timestamps ?: emptyList<Long>()
            val quote = response.chart.result?.firstOrNull()?.indicators?.quote?.firstOrNull()
            
            if (timestamps.isEmpty() || quote == null) return null

            var candles = timestamps.indices.mapNotNull { i ->
                val c = quote.close?.get(i) ?: return@mapNotNull null
                com.stockscanner.model.Candle(
                    epochMillis = timestamps[i] * 1000,
                    open = quote.open?.get(i) ?: 0.0,
                    high = quote.high?.get(i) ?: 0.0,
                    low = quote.low?.get(i) ?: 0.0,
                    close = c,
                    volume = quote.volume?.get(i)
                )
            }.sortedBy { it.epochMillis }

            if (com.stockscanner.utils.DateTimeUtils.isMarketOpen() && candles.isNotEmpty()) {
                val last = candles.last()
                val lastDate = java.time.Instant.ofEpochMilli(last.epochMillis).atZone(com.stockscanner.utils.DateTimeUtils.istZone).toLocalDate()
                if (lastDate == com.stockscanner.utils.DateTimeUtils.todayIst()) {
                    candles = candles.dropLast(1)
                }
            }

            if (candles.isEmpty()) return null

            val startTargetMillis = startDate.atStartOfDay(com.stockscanner.utils.DateTimeUtils.istZone).plusHours(23).toInstant().toEpochMilli()
            val endTargetMillis = endDate.atStartOfDay(com.stockscanner.utils.DateTimeUtils.istZone).plusHours(23).toInstant().toEpochMilli()

            val startCandle = candles.filter { it.epochMillis <= startTargetMillis }.lastOrNull()
            val endCandle = candles.filter { it.epochMillis <= endTargetMillis }.lastOrNull()

            if (startCandle == null || endCandle == null) return null
            
            var finalStartCandle = startCandle
            if (startDate == endDate || startCandle.epochMillis == endCandle.epochMillis) {
                val endIdx = candles.indexOf(endCandle)
                if (endIdx > 0) {
                    finalStartCandle = candles[endIdx - 1]
                } else {
                    return null
                }
            }

            val startPriceValue = finalStartCandle.close
            val endPriceValue = endCandle.close
            val pctChange = ((endPriceValue - startPriceValue) / startPriceValue) * 100.0
            val absPct = Math.abs(pctChange)
            
            var movementMatch = false
            if (movementEnabled) {
                when (direction) {
                    com.stockscanner.viewmodel.MovementDirection.UPSIDE -> if (pctChange >= targetPercentage) movementMatch = true
                    com.stockscanner.viewmodel.MovementDirection.DOWNSIDE -> if (pctChange <= -targetPercentage) movementMatch = true
                    com.stockscanner.viewmodel.MovementDirection.BOTH -> if (absPct >= targetPercentage) movementMatch = true
                }
            } else {
                movementMatch = true
            }

            var volumeMatch = true
            if (volumeThreshold != null) {
                val endVolume = endCandle.volume ?: 0L
                if (endVolume < volumeThreshold) volumeMatch = false
            }

            if (movementMatch && volumeMatch) {
                val tradingDays = candles.filter { it.epochMillis >= finalStartCandle.epochMillis && it.epochMillis <= endCandle.epochMillis }.size
                return ScanResult(
                    symbol = stock.symbol,
                    currentPrice = endPriceValue,
                    pattern = PatternType.CUSTOM_MOVEMENT,
                    timeframe = com.stockscanner.model.Timeframe.ONE_DAY,
                    detectionTimeMillis = System.currentTimeMillis(),
                    candleTimeMillis = endCandle.epochMillis,
                    companyName = stock.companyName,
                    isin = "",
                    startDate = java.time.Instant.ofEpochMilli(finalStartCandle.epochMillis).atZone(com.stockscanner.utils.DateTimeUtils.istZone).toLocalDate().toString(),
                    endDate = java.time.Instant.ofEpochMilli(endCandle.epochMillis).atZone(com.stockscanner.utils.DateTimeUtils.istZone).toLocalDate().toString(),
                    startClose = startPriceValue,
                    endClose = endPriceValue,
                    percentageChange = pctChange,
                    direction = if (pctChange >= 0) "Up" else "Down",
                    tradingDays = tradingDays
                )
            }
            return null
        } catch (e: Exception) {
            return null
        }
    }

    private val _scanMessage = MutableStateFlow<String?>(null)
    val scanMessage: Flow<String?> = _scanMessage.asStateFlow()

    private fun updateScanMessage(msg: String) {
        _scanMessage.value = msg
    }

    suspend fun countTodayByPattern(patternType: PatternType): Int {
        val startMillis = DateTimeUtils.todayIst().atStartOfDay(DateTimeUtils.istZone).toInstant().toEpochMilli()
        return resultDao.countPatternSince(patternType.name, startMillis)
    }

    private fun checkIfLive(candle: com.stockscanner.model.Candle, timeframe: Timeframe): Boolean {
        if (timeframe == Timeframe.ONE_DAY) return DateTimeUtils.isMarketOpen()
        
        val timeframeMillis = when(timeframe) {
            Timeframe.FOUR_MINUTE -> 4 * 60 * 1000L
            Timeframe.FIVE_MINUTE -> 5 * 60 * 1000L
            Timeframe.FIFTEEN_MINUTE -> 15 * 60 * 1000L
            Timeframe.THIRTY_MINUTE -> 30 * 60 * 1000L
            Timeframe.ONE_HOUR -> 60 * 60 * 1000L
            else -> 0L
        }
        return (System.currentTimeMillis() - candle.epochMillis) < (timeframeMillis + 60000L)
    }

    private suspend fun persistResults(results: List<ScanResult>) {
        if (results.isEmpty()) return
        resultDao.insertAll(results.map { it.toEntity() })
    }

    private fun makeResult(
        symbol: String,
        ltp: Double,
        pattern: PatternType,
        timeframe: Timeframe,
        candleTime: Long,
        open: Double? = null,
        close: Double? = null,
        fastEma: Double? = null,
        slowEma: Double? = null,
        volume: Long? = null,
        avgVolume: Double? = null
    ): ScanResult {
        return ScanResult(
            symbol = symbol,
            currentPrice = ltp,
            pattern = pattern,
            timeframe = timeframe,
            detectionTimeMillis = System.currentTimeMillis(),
            openPrice = open,
            closePrice = close,
            candleTimeMillis = candleTime,
            fastEma = fastEma,
            slowEma = slowEma,
            volume = volume,
            avgVolume = avgVolume
        )
    }
}

private fun ScanResultEntity.toDomain(): ScanResult = ScanResult(
    symbol = symbol,
    currentPrice = currentPrice,
    pattern = PatternType.valueOf(pattern),
    timeframe = Timeframe.valueOf(timeframe),
    detectionTimeMillis = detectedAtMillis,
    openPrice = openPrice,
    closePrice = closePrice,
    candleTimeMillis = candleTimeMillis,
    companyName = companyName,
    isin = isin,
    startDate = startDate,
    endDate = endDate,
    startClose = startClose,
    endClose = endClose,
    percentageChange = percentageChange,
    direction = direction,
    tradingDays = tradingDays,
    fastEma = fastEma,
    slowEma = slowEma,
    volume = volume,
    avgVolume = avgVolume
)

private fun ScanResult.toEntity(): ScanResultEntity = ScanResultEntity(
    symbol = symbol,
    pattern = pattern.name,
    timeframe = timeframe.name,
    detectedAtMillis = detectionTimeMillis,
    currentPrice = currentPrice,
    openPrice = openPrice,
    closePrice = closePrice,
    candleTimeMillis = candleTimeMillis,
    dedupeKey = "$symbol-${pattern.name}-${timeframe.name}-$candleTimeMillis",
    companyName = companyName,
    isin = isin,
    startDate = startDate,
    endDate = endDate,
    startClose = startClose,
    endClose = endClose,
    percentageChange = percentageChange,
    direction = direction,
    tradingDays = tradingDays,
    fastEma = fastEma,
    slowEma = slowEma,
    volume = volume,
    avgVolume = avgVolume
)

private fun UserPreferenceEntity?.toDomain(): ScannerSettings {
    val item = this ?: UserPreferenceEntity()
    return ScannerSettings(
        hammerEnabled = item.hammerEnabled,
        invertedHammerEnabled = item.invertedHammerEnabled,
        pinBarEnabled = item.pinBarEnabled,
        dojiEnabled = item.dojiEnabled,
        shootingStarEnabled = item.shootingStarEnabled,
        emaCrossoverEnabled = item.emaCrossoverEnabled,
        fastEmaPeriod = item.fastEmaPeriod,
        slowEmaPeriod = item.slowEmaPeriod,
        macdCrossoverEnabled = item.macdCrossoverEnabled,
        macdFastPeriod = item.macdFastPeriod,
        macdSlowPeriod = item.macdSlowPeriod,
        macdSignalPeriod = item.macdSignalPeriod,
        breakoutEnabled = item.breakoutEnabled,
        breakoutStartTime = item.breakoutStartTime,
        breakoutEndTime = item.breakoutEndTime,
        breakoutType = item.breakoutType,
        gapEnabled = item.gapEnabled,
        gapPercentage = item.gapPercentage,
        gapDirection = item.gapDirection,
        volumeSpikeEnabled = item.volumeSpikeEnabled,
        volumeSpikeMultiplier = item.volumeSpikeMultiplier,
        volumeSpikePeriod = item.volumeSpikePeriod,
        redCandleEnabled = item.redCandleEnabled,
        timeframe = Timeframe.valueOf(item.timeframe),
        notificationsEnabled = item.notificationsEnabled,
        soundEnabled = item.soundEnabled,
        vibrationEnabled = item.vibrationEnabled,
        watchlistType = item.watchlistType,
        lastFirstFiveScanDate = item.lastFirstFiveScanDate,
        lastScanTimeMillis = item.lastScanTimeMillis
    )
}

private fun ScannerSettings.toEntity() = UserPreferenceEntity(
    id = 1,
    hammerEnabled = hammerEnabled,
    invertedHammerEnabled = invertedHammerEnabled,
    pinBarEnabled = pinBarEnabled,
    dojiEnabled = dojiEnabled,
    shootingStarEnabled = shootingStarEnabled,
    emaCrossoverEnabled = emaCrossoverEnabled,
    fastEmaPeriod = fastEmaPeriod,
    slowEmaPeriod = slowEmaPeriod,
    macdCrossoverEnabled = macdCrossoverEnabled,
    macdFastPeriod = macdFastPeriod,
    macdSlowPeriod = macdSlowPeriod,
    macdSignalPeriod = macdSignalPeriod,
    breakoutEnabled = breakoutEnabled,
    breakoutStartTime = breakoutStartTime,
    breakoutEndTime = breakoutEndTime,
    breakoutType = breakoutType,
    gapEnabled = gapEnabled,
    gapPercentage = gapPercentage,
    gapDirection = gapDirection,
    volumeSpikeEnabled = volumeSpikeEnabled,
    volumeSpikeMultiplier = volumeSpikeMultiplier,
    volumeSpikePeriod = volumeSpikePeriod,
    redCandleEnabled = redCandleEnabled,
    timeframe = timeframe.name,
    notificationsEnabled = notificationsEnabled,
    soundEnabled = soundEnabled,
    vibrationEnabled = vibrationEnabled,
    watchlistType = watchlistType,
    lastFirstFiveScanDate = lastFirstFiveScanDate,
    lastScanTimeMillis = lastScanTimeMillis
)

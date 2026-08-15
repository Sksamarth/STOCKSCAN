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
        
        // Clear previous results before a fresh scan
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

        val matches = mutableListOf<ScanResult>()
        var processedCount = 0
        var failedCount = 0
        val totalToProcess = watchlist.size

        for (stock in watchlist) {
            processedCount++
            kotlinx.coroutines.yield() // Ensure loop is cooperative with cancellation
            
            try {
                val candles = marketRepository.getLatestCandles(stock.instrumentKey, settings.timeframe, targetDate)
                
                // PICK THE LATEST CLOSED CANDLE ON OR BEFORE THE TARGET DATE
                var filteredCandles = candles
                if (targetDate != DateTimeUtils.todayIst()) {
                    val targetEndOfDayMillis = targetDate.plusDays(1).atStartOfDay(DateTimeUtils.istZone).toInstant().toEpochMilli()
                    filteredCandles = candles.filter { it.epochMillis < targetEndOfDayMillis }
                }
                
                val latest = filteredCandles.lastOrNull()
                
                if (latest == null) {
                    failedCount++
                }

                // Debug logging for the first few stocks
                if (latest != null && processedCount <= 10) {
                    val isHammer = hammerScanner.matches(latest)
                    val isInvHammer = invertedHammerScanner.matches(latest)
                    val isPinBar = pinBarScanner.matches(latest)
                    val isDoji = dojiScanner.matches(latest)
                    val isRed = latest.close < latest.open
                    
                    val body = Math.abs(latest.close - latest.open)
                    val mainWick = Math.max(latest.high - Math.max(latest.open, latest.close), Math.min(latest.open, latest.close) - latest.low)
                    val ratio = if (body > 0) "%.1f".format(mainWick / body) else "Inf"
                    
                    val logicLog = "O:${latest.open} H:${latest.high} L:${latest.low} C:${latest.close}\n" +
                                 "Ratio:${ratio}x | H:$isHammer IH:$isInvHammer P:$isPinBar D:$isDoji R:$isRed"
                    val zdt = java.time.Instant.ofEpochMilli(latest.epochMillis).atZone(DateTimeUtils.istZone)
                    val dateStr = zdt.toLocalDate().toString()
                    val timeStr = zdt.toLocalTime().toString()
                    
                    updateScanMessage("Analyzing $processedCount/$totalToProcess: ${stock.symbol}\n$dateStr $timeStr | $logicLog\nMatches: ${matches.size}")
                } else {
                    updateScanMessage("Scanning $processedCount/$totalToProcess: ${stock.symbol}\nMatches found: ${matches.size} | Failed: $failedCount")
                }

                if (latest == null) continue

                val ltp = latest.close // Always use the close of the completed candle for pricing accuracy

                if (settings.hammerEnabled && hammerScanner.matches(latest)) {
                    matches += makeResult(stock.symbol, ltp, PatternType.HAMMER, settings.timeframe, latest.epochMillis)
                }
                if (settings.invertedHammerEnabled && invertedHammerScanner.matches(latest)) {
                    matches += makeResult(stock.symbol, ltp, PatternType.INVERTED_HAMMER, settings.timeframe, latest.epochMillis)
                }
                if (settings.pinBarEnabled && pinBarScanner.matches(latest)) {
                    matches += makeResult(stock.symbol, ltp, PatternType.PIN_BAR, settings.timeframe, latest.epochMillis)
                }
                if (settings.dojiEnabled && dojiScanner.matches(latest)) {
                    matches += makeResult(stock.symbol, ltp, PatternType.DOJI, settings.timeframe, latest.epochMillis)
                }
                if (settings.shootingStarEnabled && shootingStarScanner.matches(latest)) {
                    matches += makeResult(stock.symbol, ltp, PatternType.SHOOTING_STAR, settings.timeframe, latest.epochMillis)
                }

                // Custom EMA Crossover Logic
                if (settings.emaCrossoverEnabled && filteredCandles.size >= maxOf(settings.fastEmaPeriod, settings.slowEmaPeriod) + 1) {
                    val fastEmas = IndicatorUtils.calculateEMA(filteredCandles, settings.fastEmaPeriod)
                    val slowEmas = IndicatorUtils.calculateEMA(filteredCandles, settings.slowEmaPeriod)

                    val currFast = fastEmas.lastOrNull()
                    val currSlow = slowEmas.lastOrNull()
                    val prevFast = fastEmas.getOrNull(fastEmas.size - 2)
                    val prevSlow = slowEmas.getOrNull(slowEmas.size - 2)

                    if (currFast != null && currSlow != null && prevFast != null && prevSlow != null) {
                        val crossed = (prevFast <= prevSlow && currFast > currSlow) || 
                                    (prevFast >= prevSlow && currFast < currSlow)
                        
                        if (crossed) {
                            matches += makeResult(
                                symbol = stock.symbol,
                                ltp = ltp,
                                pattern = PatternType.EMA_CROSSOVER,
                                timeframe = settings.timeframe,
                                candleTime = latest.epochMillis,
                                fastEma = currFast,
                                slowEma = currSlow
                            )
                        }
                    }
                }

                // MACD Crossover Logic
                if (settings.macdCrossoverEnabled && filteredCandles.size >= maxOf(settings.macdFastPeriod, settings.macdSlowPeriod) + settings.macdSignalPeriod) {
                    val macdResult = IndicatorUtils.calculateMACD(
                        filteredCandles, 
                        settings.macdFastPeriod, 
                        settings.macdSlowPeriod, 
                        settings.macdSignalPeriod
                    )

                    val currMacd = macdResult.macdLine.lastOrNull()
                    val currSignal = macdResult.signalLine.lastOrNull()
                    val prevMacd = macdResult.macdLine.getOrNull(macdResult.macdLine.size - 2)
                    val prevSignal = macdResult.signalLine.getOrNull(macdResult.signalLine.size - 2)

                    if (currMacd != null && currSignal != null && prevMacd != null && prevSignal != null) {
                        val crossed = (prevMacd <= prevSignal && currMacd > currSignal) || 
                                    (prevMacd >= prevSignal && currMacd < currSignal)
                        
                        if (crossed) {
                            matches += makeResult(
                                symbol = stock.symbol,
                                ltp = ltp,
                                pattern = PatternType.MACD_CROSSOVER,
                                timeframe = settings.timeframe,
                                candleTime = latest.epochMillis
                            )
                        }
                    }
                }

                // Range Breakout Logic
                if (settings.breakoutEnabled) {
                    val startTime = try { java.time.LocalTime.parse(settings.breakoutStartTime) } catch (e: Exception) { null }
                    val endTime = try { java.time.LocalTime.parse(settings.breakoutEndTime) } catch (e: Exception) { null }

                    if (startTime != null && endTime != null) {
                        val rangeCandles = filteredCandles.filter { candle ->
                            val time = java.time.Instant.ofEpochMilli(candle.epochMillis).atZone(DateTimeUtils.istZone).toLocalTime()
                            (time.isAfter(startTime) || time == startTime) && time.isBefore(endTime)
                        }

                        if (rangeCandles.isNotEmpty()) {
                            val rangeHigh = rangeCandles.maxOf { it.high }
                            val rangeLow = rangeCandles.minOf { it.low }
                            val prevClose = filteredCandles.getOrNull(filteredCandles.size - 2)?.close ?: 0.0
                            val currClose = latest.close

                            val brokeHigh = (settings.breakoutType == "HIGH" || settings.breakoutType == "BOTH") && 
                                           (prevClose <= rangeHigh && currClose > rangeHigh)
                            val brokeLow = (settings.breakoutType == "LOW" || settings.breakoutType == "BOTH") && 
                                          (prevClose >= rangeLow && currClose < rangeLow)

                            if (brokeHigh || brokeLow) {
                                matches += makeResult(
                                    symbol = stock.symbol,
                                    ltp = ltp,
                                    pattern = PatternType.RANGE_BREAKOUT,
                                    timeframe = settings.timeframe,
                                    candleTime = latest.epochMillis
                                )
                            }
                        }
                    }
                }

                // Gap Detection Logic
                if (settings.gapEnabled && filteredCandles.size >= 2) {
                    val todayCandle = filteredCandles.last()
                    // Find the last candle of the previous day
                    val todayDateInstant = java.time.Instant.ofEpochMilli(todayCandle.epochMillis).atZone(DateTimeUtils.istZone).toLocalDate()
                    val prevDayCandle = filteredCandles.reversed().firstOrNull { 
                        java.time.Instant.ofEpochMilli(it.epochMillis).atZone(DateTimeUtils.istZone).toLocalDate().isBefore(todayDateInstant)
                    }

                    if (prevDayCandle != null) {
                        val prevClose = prevDayCandle.close
                        val todayOpen = todayCandle.open
                        val gapPct = ((todayOpen - prevClose) / prevClose) * 100.0
                        
                        val meetsThreshold = Math.abs(gapPct) >= settings.gapPercentage
                        val correctDirection = when (settings.gapDirection) {
                            "UP" -> gapPct > 0
                            "DOWN" -> gapPct < 0
                            else -> true
                        }

                        if (meetsThreshold && correctDirection) {
                            matches += makeResult(
                                symbol = stock.symbol,
                                ltp = ltp,
                                pattern = PatternType.GAP_DETECTION,
                                timeframe = settings.timeframe,
                                candleTime = latest.epochMillis
                            )
                        }
                    }
                }

                // Volume Spike Logic
                if (settings.volumeSpikeEnabled && filteredCandles.size >= settings.volumeSpikePeriod + 1) {
                    val volumes = filteredCandles.map { it.volume?.toDouble() ?: 0.0 }
                    val avgVolumes = IndicatorUtils.calculateSMA(volumes.dropLast(1), settings.volumeSpikePeriod)
                    val avgVol = avgVolumes.lastOrNull()
                    val currVol = volumes.last()

                    if (avgVol != null && avgVol > 0 && currVol >= avgVol * settings.volumeSpikeMultiplier) {
                        matches += makeResult(
                            symbol = stock.symbol,
                            ltp = ltp,
                            pattern = PatternType.VOLUME_SPIKE,
                            timeframe = settings.timeframe,
                            candleTime = latest.epochMillis,
                            volume = latest.volume,
                            avgVolume = avgVol
                        )
                    }
                }

                if (settings.redCandleEnabled && latest.close < latest.open) {
                    matches += makeResult(
                        symbol = stock.symbol,
                        ltp = ltp,
                        pattern = PatternType.RED_CANDLE,
                        timeframe = settings.timeframe,
                        candleTime = latest.epochMillis,
                        open = latest.open,
                        close = latest.close
                    )
                }
            } catch (e: Exception) {
                failedCount++
                // Skip failed stock but continue scan
            }
        }
        persistResults(matches)
        updateSettings(settings.copy(lastScanTimeMillis = System.currentTimeMillis()))
        return matches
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
            listOf("NIFTY_50", "NIFTY_100", "NIFTY_200", "NIFTY_500", "FO_STOCKS").contains(universeType) -> {
                watchlistDao.getBySourceType(universeType)
            }
            universeType == "CUSTOM" -> {
                watchlistDao.getBySourceType("CUSTOM")
            }
            else -> {
                watchlistDao.getByGroupName(universeType)
            }
        }

        val matches = mutableListOf<ScanResult>()
        var processedCount = 0
        var failedCount = 0
        val totalToProcess = watchlist.size

        for (stock in watchlist) {
            processedCount++
            kotlinx.coroutines.yield()

            try {
                // Fetch daily candles with a buffer to handle holidays
                // Yahoo Finance range for custom periods
                val startSecs = startDate.minusDays(15).atStartOfDay(DateTimeUtils.istZone).toEpochSecond()
                val endSecs = endDate.plusDays(1).atStartOfDay(DateTimeUtils.istZone).toEpochSecond()
                
                val response = marketRepository.getChartDataRaw(stock.instrumentKey, "1d", startSecs, endSecs)
                val timestamps = response.chart.result?.firstOrNull()?.timestamps ?: emptyList<Long>()
                val quote = response.chart.result?.firstOrNull()?.indicators?.quote?.firstOrNull()
                
                if (timestamps.isEmpty() || quote == null) {
                    failedCount++
                    continue
                }

                // Map to domain candles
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

                // Filter out live daily candle if market is open
                if (com.stockscanner.utils.DateTimeUtils.isMarketOpen() && candles.isNotEmpty()) {
                    val last = candles.last()
                    val lastDate = java.time.Instant.ofEpochMilli(last.epochMillis).atZone(com.stockscanner.utils.DateTimeUtils.istZone).toLocalDate()
                    if (lastDate == com.stockscanner.utils.DateTimeUtils.todayIst()) {
                        candles = candles.dropLast(1)
                    }
                }

                if (candles.isEmpty()) {
                    failedCount++
                    continue
                }

                // Find candle for start and end dates (inclusive of the day)
                // Using end-of-day target (23:00 IST) to ensure we capture the candle timestamped at that date
                val startTargetMillis = startDate.atStartOfDay(com.stockscanner.utils.DateTimeUtils.istZone).plusHours(23).toInstant().toEpochMilli()
                val endTargetMillis = endDate.atStartOfDay(com.stockscanner.utils.DateTimeUtils.istZone).plusHours(23).toInstant().toEpochMilli()

                val startCandle = candles.filter { it.epochMillis <= startTargetMillis }.lastOrNull()
                val endCandle = candles.filter { it.epochMillis <= endTargetMillis }.lastOrNull()

                if (startCandle == null || endCandle == null) {
                    failedCount++
                    continue
                }

                // Logic: "take the starting date closing data form closing to end date clsoing data will cal"
                // For Same Date: (Selected Day Close - Previous Day Close) / Previous Day Close
                // For Different Dates: (End Date Close - Start Date Close) / Start Date Close
                
                var finalStartCandle = startCandle
                if (startDate == endDate || startCandle.epochMillis == endCandle.epochMillis) {
                    val endIdx = candles.indexOf(endCandle)
                    if (endIdx > 0) {
                        finalStartCandle = candles[endIdx - 1]
                    } else {
                        failedCount++
                        continue
                    }
                }

                val startPriceValue = finalStartCandle.close
                val endPriceValue = endCandle.close
                val pctChange = ((endPriceValue - startPriceValue) / startPriceValue) * 100.0
                val absPct = Math.abs(pctChange)
                
                var movementMatch = false
                val dirStr = if (pctChange >= 0) "Up" else "Down"

                if (movementEnabled) {
                    when (direction) {
                        com.stockscanner.viewmodel.MovementDirection.UPSIDE -> {
                            if (pctChange >= targetPercentage) movementMatch = true
                        }
                        com.stockscanner.viewmodel.MovementDirection.DOWNSIDE -> {
                            if (pctChange <= -targetPercentage) movementMatch = true
                        }
                        com.stockscanner.viewmodel.MovementDirection.BOTH -> {
                            if (absPct >= targetPercentage) movementMatch = true
                        }
                    }
                } else {
                    // If movement filter is OFF, it's a "match" by default (we only care about volume)
                    movementMatch = true
                }

                // Apply Volume Filter
                var volumeMatch = true
                if (volumeThreshold != null) {
                    val endVolume = endCandle.volume ?: 0L
                    if (endVolume < volumeThreshold) {
                        volumeMatch = false
                    }
                }

                if (movementMatch && volumeMatch) {
                    val tradingDays = candles.filter { it.epochMillis >= finalStartCandle.epochMillis && it.epochMillis <= endCandle.epochMillis }.size
                    
                    matches += ScanResult(
                        symbol = stock.symbol,
                        currentPrice = endPriceValue,
                        pattern = PatternType.CUSTOM_MOVEMENT,
                        timeframe = com.stockscanner.model.Timeframe.ONE_DAY,
                        detectionTimeMillis = System.currentTimeMillis(),
                        candleTimeMillis = endCandle.epochMillis,
                        companyName = stock.companyName,
                        isin = "", // ISIN not readily available in WatchlistStockEntity
                        startDate = java.time.Instant.ofEpochMilli(finalStartCandle.epochMillis).atZone(com.stockscanner.utils.DateTimeUtils.istZone).toLocalDate().toString(),
                        endDate = java.time.Instant.ofEpochMilli(endCandle.epochMillis).atZone(com.stockscanner.utils.DateTimeUtils.istZone).toLocalDate().toString(),
                        startClose = startPriceValue,
                        endClose = endPriceValue,
                        percentageChange = pctChange,
                        direction = dirStr,
                        tradingDays = tradingDays
                    )
                }

                updateScanMessage("Scanning $processedCount/$totalToProcess: ${stock.symbol}\nMatches found: ${matches.size} | Failed: $failedCount")
            } catch (e: Exception) {
                failedCount++
            }
        }

        persistResults(matches)
        return matches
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

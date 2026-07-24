package com.stockscanner.utils

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter

object DateTimeUtils {
    val istZone: ZoneId = ZoneId.of("Asia/Kolkata")
    private val upstoxDateFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
    private val uiDateTimeFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a")

    fun todayIst(): LocalDate = LocalDate.now(istZone)
    
    fun isMarketOpen(): Boolean {
        val now = java.time.ZonedDateTime.now(istZone)
        val day = now.dayOfWeek.value // 1 (Mon) to 7 (Sun)
        if (day > 5) return false // Weekend
        
        val time = now.toLocalTime()
        val start = java.time.LocalTime.of(9, 15)
        val end = java.time.LocalTime.of(15, 30)
        return !time.isBefore(start) && !time.isAfter(end)
    }

    fun isAfterMarketHours(): Boolean {
        val now = java.time.ZonedDateTime.now(istZone)
        val time = now.toLocalTime()
        val end = java.time.LocalTime.of(15, 30)
        return time.isAfter(end)
    }

    fun upstoxDate(date: LocalDate): String = date.format(upstoxDateFormatter)
    fun formatUiDateTime(epochMillis: Long): String =
        Instant.ofEpochMilli(epochMillis).atZone(istZone).format(uiDateTimeFormatter)
}

package com.stockscanner.network

import com.google.gson.annotations.SerializedName
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface YahooFinanceApi {
    @GET("v8/finance/chart/{symbol}")
    suspend fun getChartData(
        @Path("symbol") symbol: String,
        @Query("interval") interval: String,
        @Query("range") range: String? = null,
        @Query("period1") period1: Long? = null,
        @Query("period2") period2: Long? = null,
        @Query("includePrePost") includePrePost: Boolean = false
    ): YfChartResponse
}

data class YfChartResponse(
    @SerializedName("chart") val chart: YfChartData
)

data class YfChartData(
    @SerializedName("result") val result: List<YfResult>?,
    @SerializedName("error") val error: Any?
)

data class YfResult(
    @SerializedName("meta") val meta: YfMeta,
    @SerializedName("timestamp") val timestamps: List<Long>?,
    @SerializedName("indicators") val indicators: YfIndicators
)

data class YfMeta(
    @SerializedName("regularMarketPrice") val lastPrice: Double,
    @SerializedName("symbol") val symbol: String
)

data class YfIndicators(
    @SerializedName("quote") val quote: List<YfQuote>
)

data class YfQuote(
    @SerializedName("open") val open: List<Double?>?,
    @SerializedName("high") val high: List<Double?>?,
    @SerializedName("low") val low: List<Double?>?,
    @SerializedName("close") val close: List<Double?>?,
    @SerializedName("volume") val volume: List<Long?>?
)

package com.stockscanner.network

import com.google.gson.annotations.SerializedName

data class UpstoxTokenResponse(
    @SerializedName("access_token") val accessToken: String,
    @SerializedName("expires_in") val expiresIn: Long
)

data class UpstoxProfileEnvelope(
    @SerializedName("data") val data: UpstoxProfile
)

data class UpstoxProfile(
    @SerializedName("user_name") val userName: String? = null,
    @SerializedName("email") val email: String? = null
)

data class UpstoxCandleEnvelope(
    @SerializedName("data") val data: UpstoxCandleData
)

data class UpstoxCandleData(
    @SerializedName("candles") val candles: List<List<Any>>
)

data class UpstoxQuoteEnvelope(
    @SerializedName("data") val data: Map<String, UpstoxQuoteItem>
)

data class UpstoxQuoteItem(
    @SerializedName("last_price") val lastPrice: Double? = null
)

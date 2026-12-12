package com.stockscanner.network

import kotlinx.coroutines.runBlocking
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class YahooFinanceApiTest {

    @Test
    fun testIndexSymbolsFetch() = runBlocking {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://query1.finance.yahoo.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(YahooFinanceApi::class.java)

        val symbols = listOf(
            "^NSEI",             // NIFTY 50
            "^NSEBANK",          // BANK NIFTY
            "^BSESN",            // SENSEX
            "NIFTY_FIN_SERVICE.NS", // FIN NIFTY
            "^CNX100",           // NIFTY 100
            "^CRSLDX",           // NIFTY 500
            "NIFTY_MIDSELECT.NS",// MIDCAP NIFTY
            "^BSE100"            // BSE 100
        )

        symbols.forEach { sym ->
            try {
                val res = api.getChartData(symbol = sym, interval = "1m", range = "1d")
                val meta = res.chart.result?.firstOrNull()?.meta
                println("SYMBOL: $sym -> price=${meta?.lastPrice}")
            } catch (e: Exception) {
                println("SYMBOL: $sym ERROR: ${e.message}")
            }
        }
    }
}

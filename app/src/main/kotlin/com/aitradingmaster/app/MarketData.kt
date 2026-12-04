package com.aitradingmaster.app

data class MarketQuote(
    val symbol: String,
    val price: Double?,
    val change: Double?,
    val changePercent: Double?,
    val source: String,
    val isLive: Boolean,
    val updatedAt: String
)

object MarketData {

    fun getDemoQuote(symbol: String): MarketQuote {
        return MarketQuote(
            symbol = symbol,
            price = null,
            change = null,
            changePercent = null,
            source = "No market data connected",
            isLive = false,
            updatedAt = "Not available"
        )
    }

    fun getAvailableMarkets(): List<String> {
        return listOf(
            "NIFTY 50",
            "BANK NIFTY",
            "SENSEX"
        )
    }
}

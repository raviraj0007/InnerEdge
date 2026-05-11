package com.inneredge.domain.model

import java.time.LocalDate

data class Trade(
    val id: String,
    val date: LocalDate,
    val instrument: String,
    val quantity: Double,
    val pnl: Double,
    val marketType: MarketType,
    val direction: TradeDirection,
    val notes: String? = null,
    val strategy: String? = null,
    val mistakes: List<String> = emptyList(),
    val emotion: String? = null
)

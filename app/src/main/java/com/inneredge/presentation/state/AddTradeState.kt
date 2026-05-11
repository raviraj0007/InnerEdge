package com.inneredge.presentation.state

import com.inneredge.domain.model.TradeDirection

data class AddTradeState(
    val tradeId: String? = null,
    val instrument: String = "",
    val pnl: String = "",
    val quantity: String = "",
    val notes: String = "",
    val direction: TradeDirection = TradeDirection.BUY,
    val isLoadingTrade: Boolean = false
) {
    val isEditing: Boolean get() = tradeId != null
    val canSave: Boolean
        get() = instrument.isNotBlank() && pnl.toDoubleOrNull() != null && quantity.toDoubleOrNull() != null
}

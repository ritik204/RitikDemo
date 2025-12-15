package com.ritik.ritikdemo.presentation

import com.ritik.ritikdemo.domain.model.Holding

data class HoldingsUiState(
    val isLoading: Boolean = false,
    val holdings: List<Holding> = emptyList(),
    val error: String? = null,

    val currentValue: Double = 0.0,
    val totalInvestment: Double = 0.0,
    val totalPnl: Double = 0.0,
    val todayPnl: Double = 0.0
)

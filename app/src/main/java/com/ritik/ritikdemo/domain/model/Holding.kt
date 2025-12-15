package com.ritik.ritikdemo.domain.model

data class Holding(
    val symbol: String,
    val quantity: Int,
    val ltp: Double,
    val avgPrice: Double,
    val close: Double
) {
    val currentValue get() = quantity * ltp
    val totalInvestment get() = quantity * avgPrice
    val pnl get() = currentValue - totalInvestment
    val todayPnl get() = (close - ltp) * quantity
}

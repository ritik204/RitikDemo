package com.ritik.ritikdemo.domain.repository

import com.ritik.ritikdemo.domain.model.Holding

interface HoldingsRepository {
    suspend fun getHoldings(): List<Holding>
}
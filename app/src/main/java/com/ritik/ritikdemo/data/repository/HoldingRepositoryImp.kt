package com.ritik.ritikdemo.data.repository

import com.ritik.ritikdemo.data.mapper.toDomain
import com.ritik.ritikdemo.data.remote.HoldingApi
import com.ritik.ritikdemo.domain.model.Holding
import com.ritik.ritikdemo.domain.repository.HoldingsRepository
import javax.inject.Inject

class HoldingsRepositoryImpl @Inject constructor(
    private val api: HoldingApi
) : HoldingsRepository {

    override suspend fun getHoldings(): List<Holding> {
        return api.getHoldings().data.userHolding.map { it.toDomain() }
    }
}

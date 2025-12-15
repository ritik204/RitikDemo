package com.ritik.ritikdemo.domain.useCase

import com.ritik.ritikdemo.domain.model.Holding
import com.ritik.ritikdemo.domain.repository.HoldingsRepository
import javax.inject.Inject

class GetHoldingsUseCase @Inject constructor(
    private val repo: HoldingsRepository
) {
    suspend operator fun invoke(): List<Holding> = repo.getHoldings()
}

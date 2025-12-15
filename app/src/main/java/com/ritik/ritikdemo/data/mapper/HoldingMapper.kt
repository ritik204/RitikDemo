package com.ritik.ritikdemo.data.mapper

import com.ritik.ritikdemo.data.remote.HoldingDto
import com.ritik.ritikdemo.domain.model.Holding


fun HoldingDto.toDomain(): Holding {
    return Holding(
        symbol = symbol,
        quantity = quantity,
        ltp = ltp,
        avgPrice = avgPrice,
        close = close
    )
}

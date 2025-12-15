package com.ritik.ritikdemo.data.remote

import retrofit2.http.GET

interface HoldingApi {
    @GET("/")
    suspend fun getHoldings(): HoldingsResponseDto
}
package com.ritik.ritikdemo.di

import com.ritik.ritikdemo.data.repository.HoldingsRepositoryImpl
import com.ritik.ritikdemo.domain.repository.HoldingsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindHoldingsRepository(
        impl: HoldingsRepositoryImpl
    ): HoldingsRepository
}

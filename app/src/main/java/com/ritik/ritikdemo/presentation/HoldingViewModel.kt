package com.ritik.ritikdemo.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ritik.ritikdemo.domain.useCase.GetHoldingsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HoldingsViewModel @Inject constructor(
    private val getHoldingsUseCase: GetHoldingsUseCase
) : ViewModel() {

    var uiState by mutableStateOf(HoldingsUiState())
        private set

    init {
        fetchHoldings()
    }

    private fun fetchHoldings() = viewModelScope.launch {
        uiState = uiState.copy(isLoading = true)
        try {
            val data = getHoldingsUseCase()
            uiState = uiState.copy(
                isLoading = false,
                holdings = data,
                currentValue = data.sumOf { it.currentValue },
                totalInvestment = data.sumOf { it.totalInvestment },
                totalPnl = data.sumOf { it.pnl },
                todayPnl = data.sumOf { it.todayPnl }
            )
        } catch (e: Exception) {
            uiState = uiState.copy(
                isLoading = false,
                error = e.message
            )
        }
    }
}

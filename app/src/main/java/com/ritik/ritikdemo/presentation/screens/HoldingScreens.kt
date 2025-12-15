package com.ritik.ritikdemo.presentation.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.ritik.ritikdemo.presentation.HoldingsViewModel

@Composable
fun HoldingsScreen(
    modifier: Modifier,
    viewModel: HoldingsViewModel = hiltViewModel()
) {
    val state = viewModel.uiState

    Box(
        modifier = modifier.fillMaxSize()
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 12.dp)
        ) {
            items(state.holdings) { item ->
                HoldingRow(item)
            }
        }

        SummaryCard(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(12.dp),
            currentValue = state.currentValue,
            investment = state.totalInvestment,
            pnl = state.totalPnl,
            todayPnl = state.todayPnl
        )
    }
}


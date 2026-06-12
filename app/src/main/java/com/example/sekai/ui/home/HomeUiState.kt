package com.example.sekai.ui.home

import com.example.sekai.domain.model.Website

sealed interface HomeUiState {
    data object Loading : HomeUiState
    data object Empty : HomeUiState
    data class Success(val pages: List<Website>) : HomeUiState
}

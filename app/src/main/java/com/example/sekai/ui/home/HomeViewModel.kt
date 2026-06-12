package com.example.sekai.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.sekai.domain.usecase.GetHomePagesUseCase
import com.example.sekai.domain.repository.WebsiteRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HomeViewModel(
    getHomePages: GetHomePagesUseCase,
    private val repository: WebsiteRepository,
) : ViewModel() {

    init {
        // Offline-first seed: populate the 20 random sites on first launch.
        viewModelScope.launch { repository.ensureSeeded() }
    }

    val uiState: StateFlow<HomeUiState> = getHomePages()
        .map { pages -> if (pages.isEmpty()) HomeUiState.Empty else HomeUiState.Success(pages) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = HomeUiState.Loading,
        )

    class Factory(
        private val getHomePages: GetHomePagesUseCase,
        private val repository: WebsiteRepository,
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T =
            HomeViewModel(getHomePages, repository) as T
    }
}

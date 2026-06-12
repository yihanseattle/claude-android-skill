package com.example.sekai.ui.create

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.sekai.domain.usecase.SetDefaultUrlUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CreateViewModel(
    private val setDefaultUrl: SetDefaultUrlUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(CreateUiState())
    val uiState: StateFlow<CreateUiState> = _uiState.asStateFlow()

    fun onInputChange(value: String) {
        _uiState.update { it.copy(input = value, error = null) }
    }

    /** Loads the entered URL as the Home pager's default page. [onLoaded] fires on success. */
    fun onSubmit(onLoaded: () -> Unit) {
        viewModelScope.launch {
            val normalized = setDefaultUrl(_uiState.value.input)
            if (normalized == null) {
                _uiState.update { it.copy(error = "Enter a valid URL") }
            } else {
                _uiState.update { CreateUiState() }
                onLoaded()
            }
        }
    }

    class Factory(
        private val setDefaultUrl: SetDefaultUrlUseCase,
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T =
            CreateViewModel(setDefaultUrl) as T
    }
}

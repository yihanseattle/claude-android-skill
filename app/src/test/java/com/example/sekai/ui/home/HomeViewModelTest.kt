package com.example.sekai.ui.home

import app.cash.turbine.test
import com.example.sekai.domain.model.Website
import com.example.sekai.domain.usecase.GetHomePagesUseCase
import com.example.sekai.ui.FakeWebsiteRepository
import com.example.sekai.util.MainDispatcherRule
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class HomeViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository = FakeWebsiteRepository()
    private lateinit var viewModel: HomeViewModel

    @Before
    fun setUp() {
        // Construct after the dispatcher rule has swapped Dispatchers.Main (init launches a coroutine).
        viewModel = HomeViewModel(GetHomePagesUseCase(repository), repository)
    }

    @Test
    fun `seeds and emits success with twenty pages`() = runTest {
        viewModel.uiState.test {
            // Skip Loading / any intermediate emissions, assert we reach a seeded Success.
            var state = awaitItem()
            while (state !is HomeUiState.Success) state = awaitItem()
            assertEquals(Website.SEED_COUNT, state.pages.size)
        }
    }

    @Test
    fun `user added url becomes first page`() = runTest {
        repository.setDefaultUrl("https://typed.example.com")
        viewModel.uiState.test {
            var state = awaitItem()
            while (state !is HomeUiState.Success || state.pages.none { it.isUserAdded }) {
                state = awaitItem()
            }
            val first = state.pages.first()
            assertTrue(first.isUserAdded)
            assertEquals("https://typed.example.com", first.url)
        }
    }
}

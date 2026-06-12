package com.example.sekai.ui.create

import com.example.sekai.domain.usecase.SetDefaultUrlUseCase
import com.example.sekai.ui.FakeWebsiteRepository
import com.example.sekai.util.MainDispatcherRule
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class CreateViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository = FakeWebsiteRepository()
    private val viewModel = CreateViewModel(SetDefaultUrlUseCase(repository))

    @Test
    fun `blank input shows error and does not load`() = runTest {
        var loaded = false
        viewModel.onInputChange("   ")
        viewModel.onSubmit { loaded = true }
        assertFalse(loaded)
        assertEquals("Enter a valid URL", viewModel.uiState.value.error)
    }

    @Test
    fun `valid input normalizes scheme and loads`() = runTest {
        var loaded = false
        viewModel.onInputChange("example.org")
        viewModel.onSubmit { loaded = true }
        assertTrue(loaded)
        assertNull(viewModel.uiState.value.error)
        assertEquals("", viewModel.uiState.value.input)
    }

    @Test
    fun `normalize prepends https when missing`() {
        assertEquals("https://abc.com", SetDefaultUrlUseCase.normalize("abc.com"))
        assertEquals("http://abc.com", SetDefaultUrlUseCase.normalize("http://abc.com"))
        assertNull(SetDefaultUrlUseCase.normalize("  "))
    }
}

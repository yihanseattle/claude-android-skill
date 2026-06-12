package com.example.sekai.screenshot

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalInspectionMode
import com.example.sekai.ui.create.CreateScreen
import com.example.sekai.ui.create.CreateUiState
import com.example.sekai.ui.drafts.DraftsScreen
import com.example.sekai.ui.explore.ExploreScreen
import com.example.sekai.ui.home.HomeScreen
import com.example.sekai.ui.home.HomeUiState
import com.example.sekai.ui.preview.PreviewWebsites
import com.example.sekai.ui.profile.ProfileScreen
import com.example.sekai.ui.theme.SekaiTheme
import com.github.takahirom.roborazzi.captureRoboImage
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/**
 * Captures one screenshot per top-level screen. WebView-backed pages render their Compose
 * [com.example.sekai.ui.components.WebPagePlaceholder] because [LocalInspectionMode] is forced true.
 *
 * Record baselines:  ./gradlew recordRoborazziDebug
 * Verify against them: ./gradlew verifyRoborazziDebug
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [34], qualifiers = "w411dp-h891dp-440dpi")
class ScreenshotTests {

    private fun capture(name: String, content: @Composable () -> Unit) {
        captureRoboImage(filePath = "screenshots/$name.png") {
            CompositionLocalProvider(LocalInspectionMode provides true) {
                SekaiTheme {
                    androidx.compose.foundation.layout.Box(
                        Modifier.fillMaxSize().background(Color(0xFF0A0A0A)),
                    ) { content() }
                }
            }
        }
    }

    @Test
    fun home() = capture("01_home") { HomeScreen(uiState = HomeUiState.Success(PreviewWebsites)) }

    @Test
    fun explore() = capture("02_explore") { ExploreScreen() }

    @Test
    fun create() = capture("03_create") {
        CreateScreen(uiState = CreateUiState(), onInputChange = {}, onSubmit = {}, onBack = {})
    }

    @Test
    fun drafts() = capture("04_drafts") { DraftsScreen() }

    @Test
    fun profile() = capture("05_profile") { ProfileScreen() }
}

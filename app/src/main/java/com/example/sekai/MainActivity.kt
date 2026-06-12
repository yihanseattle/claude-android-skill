package com.example.sekai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.sekai.ui.MainScreen
import com.example.sekai.ui.theme.SekaiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val container = (application as SekaiApplication).container
        setContent {
            SekaiTheme {
                MainScreen(
                    getHomePagesUseCase = container.getHomePagesUseCase,
                    setDefaultUrlUseCase = container.setDefaultUrlUseCase,
                    websiteRepository = container.websiteRepository,
                )
            }
        }
    }
}

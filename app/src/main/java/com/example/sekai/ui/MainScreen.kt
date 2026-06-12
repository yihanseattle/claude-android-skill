package com.example.sekai.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.sekai.domain.repository.WebsiteRepository
import com.example.sekai.domain.usecase.GetHomePagesUseCase
import com.example.sekai.domain.usecase.SetDefaultUrlUseCase
import com.example.sekai.ui.create.CreateScreen
import com.example.sekai.ui.create.CreateViewModel
import com.example.sekai.ui.drafts.DraftsScreen
import com.example.sekai.ui.explore.ExploreScreen
import com.example.sekai.ui.home.HomeScreen
import com.example.sekai.ui.home.HomeViewModel
import com.example.sekai.ui.profile.ProfileScreen
import com.example.sekai.ui.theme.SekaiTheme

/**
 * App shell: hosts the five top-level tabs under a shared bottom navigation bar with the elevated
 * center "+" Create button. Each tab keeps its own state across tab switches.
 */
@Composable
fun MainScreen(
    getHomePagesUseCase: GetHomePagesUseCase,
    setDefaultUrlUseCase: SetDefaultUrlUseCase,
    websiteRepository: WebsiteRepository,
) {
    var selectedTab by rememberSaveable { mutableStateOf(TopLevelTab.HOME) }

    val homeViewModel: HomeViewModel = viewModel(
        factory = HomeViewModel.Factory(getHomePagesUseCase, websiteRepository),
    )
    val createViewModel: CreateViewModel = viewModel(
        factory = CreateViewModel.Factory(setDefaultUrlUseCase),
    )

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            SekaiBottomBar(selected = selectedTab, onSelect = { selectedTab = it })
        },
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            when (selectedTab) {
                TopLevelTab.HOME -> {
                    val state by homeViewModel.uiState.collectAsStateWithLifecycle()
                    HomeScreen(uiState = state)
                }

                TopLevelTab.EXPLORE -> ExploreScreen()

                TopLevelTab.CREATE -> {
                    val state by createViewModel.uiState.collectAsStateWithLifecycle()
                    CreateScreen(
                        uiState = state,
                        onInputChange = createViewModel::onInputChange,
                        onSubmit = { createViewModel.onSubmit { selectedTab = TopLevelTab.HOME } },
                        onBack = { selectedTab = TopLevelTab.HOME },
                    )
                }

                TopLevelTab.DRAFTS -> DraftsScreen()

                TopLevelTab.PROFILE -> ProfileScreen()
            }
        }
    }
}

@Composable
private fun SekaiBottomBar(
    selected: TopLevelTab,
    onSelect: (TopLevelTab) -> Unit,
) {
    Row(
        modifier = Modifier
            .background(Color.Black)
            .fillMaxWidth()
            .height(64.dp)
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        TopLevelTab.entries.forEach { tab ->
            if (tab == TopLevelTab.CREATE) {
                CenterCreateButton(onClick = { onSelect(TopLevelTab.CREATE) }, modifier = Modifier.weight(1f))
            } else {
                BottomBarItem(
                    tab = tab,
                    selected = tab == selected,
                    onClick = { onSelect(tab) },
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Composable
private fun BottomBarItem(
    tab: TopLevelTab,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.fillMaxSize().clickable(onClick = onClick), contentAlignment = Alignment.Center) {
        Icon(
            imageVector = tab.icon,
            contentDescription = tab.label,
            tint = if (selected) Color.White else Color(0xFF5A5A5A),
            modifier = Modifier.size(26.dp),
        )
    }
}

@Composable
private fun CenterCreateButton(onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxSize().clickable(onClick = onClick), contentAlignment = Alignment.Center) {
        Box(
            modifier = Modifier.size(44.dp).background(Color.White, CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Icon(Icons.Filled.Add, contentDescription = "Create", tint = Color.Black, modifier = Modifier.size(28.dp))
        }
    }
}

@Preview(name = "BottomBar", showBackground = true, backgroundColor = 0xFF000000)
@Composable
private fun SekaiBottomBarPreview() {
    SekaiTheme {
        SekaiBottomBar(selected = TopLevelTab.HOME, onSelect = {})
    }
}

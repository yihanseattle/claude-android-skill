package com.example.sekai.ui.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.sekai.domain.model.Website
import com.example.sekai.ui.components.WebPage
import com.example.sekai.ui.preview.PreviewWebsites
import com.example.sekai.ui.theme.SekaiTheme

/**
 * Home tab: a [HorizontalPager] where every page is a full-screen [WebPage]. Swiping reveals each
 * website's WebView separately. The user-entered default URL (page 0) appears first.
 */
@Composable
fun HomeScreen(
    uiState: HomeUiState,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.fillMaxSize()) {
        when (uiState) {
            HomeUiState.Loading -> CircularProgressIndicator(Modifier.align(Alignment.Center))
            HomeUiState.Empty -> Text(
                text = "No pages yet",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.align(Alignment.Center),
            )
            is HomeUiState.Success -> WebPager(uiState.pages)
        }
    }
}

@Composable
private fun WebPager(pages: List<Website>) {
    val pagerState = rememberPagerState(pageCount = { pages.size })

    // When a new default URL is added it becomes the first page; jump to it so the user sees it.
    val firstId = pages.firstOrNull()?.id
    LaunchedEffect(firstId) {
        if (firstId == Website.USER_PAGE_ID) {
            pagerState.scrollToPage(0)
        }
    }

    HorizontalPager(
        state = pagerState,
        key = { index -> pages[index].id },
        beyondViewportPageCount = 1, // keep adjacent WebViews alive for smooth swiping
        modifier = Modifier.fillMaxSize(),
    ) { page ->
        WebPage(url = pages[page].url, modifier = Modifier.fillMaxSize())
    }
}

@Preview(name = "Home", device = "spec:width=411dp,height=891dp", showBackground = true)
@Composable
private fun HomeScreenPreview() {
    SekaiTheme {
        HomeScreen(uiState = HomeUiState.Success(PreviewWebsites))
    }
}

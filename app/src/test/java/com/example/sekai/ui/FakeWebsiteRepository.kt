package com.example.sekai.ui

import com.example.sekai.domain.model.Website
import com.example.sekai.domain.repository.WebsiteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

/** Simple in-memory [WebsiteRepository] for ViewModel tests. */
class FakeWebsiteRepository : WebsiteRepository {
    private val pages = MutableStateFlow<List<Website>>(emptyList())

    override fun observeWebsites(): Flow<List<Website>> = pages.asStateFlow()

    override suspend fun ensureSeeded() {
        if (pages.value.isEmpty()) {
            pages.value = (1..Website.SEED_COUNT).map { Website(it.toLong(), "https://seed$it.example.com", false) }
        }
    }

    override suspend fun setDefaultUrl(url: String) {
        val withoutUser = pages.value.filterNot { it.isUserAdded }
        pages.value = listOf(Website(Website.USER_PAGE_ID, url, isUserAdded = true)) + withoutUser
    }
}

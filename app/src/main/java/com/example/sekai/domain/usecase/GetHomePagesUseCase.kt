package com.example.sekai.domain.usecase

import com.example.sekai.domain.model.Website
import com.example.sekai.domain.repository.WebsiteRepository
import kotlinx.coroutines.flow.Flow

/** Exposes the ordered list of Home pager pages from the offline-first repository. */
class GetHomePagesUseCase(
    private val repository: WebsiteRepository,
) {
    operator fun invoke(): Flow<List<Website>> = repository.observeWebsites()
}

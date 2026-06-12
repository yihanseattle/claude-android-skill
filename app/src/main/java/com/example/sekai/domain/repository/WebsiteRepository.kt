package com.example.sekai.domain.repository

import com.example.sekai.domain.model.Website
import kotlinx.coroutines.flow.Flow

/**
 * Source of truth for the Home pager's websites. Offline-first: implementations read from the local
 * database, so pages survive process death and config changes without any network dependency.
 */
interface WebsiteRepository {

    /** Ordered stream of pages: user-entered default first (position 0), then seeded sites. */
    fun observeWebsites(): Flow<List<Website>>

    /** Seeds [Website.SEED_COUNT] random sites the first time the app runs (no-op afterwards). */
    suspend fun ensureSeeded()

    /** Stores [url] as the default page (page 0). Re-calling replaces the existing default. */
    suspend fun setDefaultUrl(url: String)
}

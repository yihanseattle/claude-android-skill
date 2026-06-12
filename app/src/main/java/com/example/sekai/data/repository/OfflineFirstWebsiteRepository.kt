package com.example.sekai.data.repository

import com.example.sekai.data.RandomWebsiteGenerator
import com.example.sekai.data.local.WebsiteDao
import com.example.sekai.data.local.WebsiteEntity
import com.example.sekai.data.local.asExternalModel
import com.example.sekai.domain.model.Website
import com.example.sekai.domain.repository.WebsiteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Offline-first repository: the Room database is the single source of truth. The pager renders
 * whatever the DAO emits, so seeding and setting the default URL are just writes that the ordered
 * Flow re-emits — no in-memory list juggling.
 */
class OfflineFirstWebsiteRepository(
    private val dao: WebsiteDao,
    private val generator: RandomWebsiteGenerator = RandomWebsiteGenerator(),
) : WebsiteRepository {

    override fun observeWebsites(): Flow<List<Website>> =
        dao.observeWebsites().map { entities -> entities.map(WebsiteEntity::asExternalModel) }

    override suspend fun ensureSeeded() {
        if (dao.count() > 0) return
        val seeded = generator.generate(Website.SEED_COUNT).mapIndexed { index, url ->
            // Seeded sites occupy positions 1..SEED_COUNT; position 0 is reserved for the user page.
            WebsiteEntity(
                id = (index + 1).toLong(),
                url = url,
                isUserAdded = false,
                position = index + 1,
            )
        }
        dao.upsertAll(seeded)
    }

    override suspend fun setDefaultUrl(url: String) {
        dao.upsert(
            WebsiteEntity(
                id = Website.USER_PAGE_ID,
                url = url,
                isUserAdded = true,
                position = Website.USER_PAGE_POSITION,
            ),
        )
    }
}

package com.example.sekai.data

import com.example.sekai.data.local.WebsiteDao
import com.example.sekai.data.local.WebsiteEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

/** In-memory [WebsiteDao] test double — no mocking library, keyed by entity id like the real table. */
class FakeWebsiteDao : WebsiteDao {
    private val rows = MutableStateFlow<Map<Long, WebsiteEntity>>(emptyMap())

    override fun observeWebsites(): Flow<List<WebsiteEntity>> =
        rows.map { map -> map.values.sortedBy { it.position } }

    override suspend fun count(): Int = rows.value.size

    override suspend fun upsert(entity: WebsiteEntity) {
        rows.value = rows.value.toMutableMap().apply { put(entity.id, entity) }
    }

    override suspend fun upsertAll(entities: List<WebsiteEntity>) {
        rows.value = rows.value.toMutableMap().apply { entities.forEach { put(it.id, it) } }
    }
}

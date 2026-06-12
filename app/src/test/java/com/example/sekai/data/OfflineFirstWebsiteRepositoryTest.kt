package com.example.sekai.data

import app.cash.turbine.test
import com.example.sekai.data.repository.OfflineFirstWebsiteRepository
import com.example.sekai.domain.model.Website
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class OfflineFirstWebsiteRepositoryTest {

    private val dao = FakeWebsiteDao()
    private val repository = OfflineFirstWebsiteRepository(
        dao = dao,
        generator = RandomWebsiteGenerator(Random(seed = 42)),
    )

    @Test
    fun `ensureSeeded inserts twenty sites only when empty`() = runTest {
        repository.ensureSeeded()
        assertEquals(Website.SEED_COUNT, dao.count())

        // Second call is a no-op (still 20, not 40).
        repository.ensureSeeded()
        assertEquals(Website.SEED_COUNT, dao.count())
    }

    @Test
    fun `setDefaultUrl puts user page first at position zero`() = runTest {
        repository.ensureSeeded()
        repository.setDefaultUrl("https://typed.example.com")

        repository.observeWebsites().test {
            val pages = awaitItem()
            assertEquals(Website.SEED_COUNT + 1, pages.size)
            val first = pages.first()
            assertEquals(Website.USER_PAGE_ID, first.id)
            assertEquals("https://typed.example.com", first.url)
            assertTrue(first.isUserAdded)
        }
    }

    @Test
    fun `setDefaultUrl twice replaces the default rather than appending`() = runTest {
        repository.setDefaultUrl("https://first.example.com")
        repository.setDefaultUrl("https://second.example.com")

        repository.observeWebsites().test {
            val pages = awaitItem()
            assertEquals(1, pages.size)
            assertEquals("https://second.example.com", pages.first().url)
        }
    }
}

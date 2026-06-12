package com.example.sekai.data

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.sekai.data.local.AppDatabase
import com.example.sekai.data.local.WebsiteDao
import com.example.sekai.data.local.WebsiteEntity
import com.example.sekai.domain.model.Website
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class WebsiteDaoTest {

    private lateinit var db: AppDatabase
    private lateinit var dao: WebsiteDao

    @Before
    fun setUp() {
        db = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            AppDatabase::class.java,
        ).allowMainThreadQueries().build()
        dao = db.websiteDao()
    }

    @After
    fun tearDown() = db.close()

    @Test
    fun `orders by position with user page first`() = runTest {
        dao.upsertAll(
            listOf(
                WebsiteEntity(id = 2, url = "b", isUserAdded = false, position = 2),
                WebsiteEntity(id = 1, url = "a", isUserAdded = false, position = 1),
            ),
        )
        dao.upsert(WebsiteEntity(id = Website.USER_PAGE_ID, url = "user", isUserAdded = true, position = 0))

        val pages = dao.observeWebsites().first()
        assertEquals(listOf("user", "a", "b"), pages.map { it.url })
    }

    @Test
    fun `upsert on user id replaces row`() = runTest {
        dao.upsert(WebsiteEntity(id = 0, url = "first", isUserAdded = true, position = 0))
        dao.upsert(WebsiteEntity(id = 0, url = "second", isUserAdded = true, position = 0))

        val pages = dao.observeWebsites().first()
        assertEquals(1, pages.size)
        assertEquals("second", pages.first().url)
    }
}

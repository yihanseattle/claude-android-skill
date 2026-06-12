package com.example.sekai.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface WebsiteDao {

    /** Pages ordered for the pager: user default (position 0) first, then seeded sites. */
    @Query("SELECT * FROM websites ORDER BY position ASC")
    fun observeWebsites(): Flow<List<WebsiteEntity>>

    @Query("SELECT COUNT(*) FROM websites")
    suspend fun count(): Int

    @Upsert
    suspend fun upsert(entity: WebsiteEntity)

    @Upsert
    suspend fun upsertAll(entities: List<WebsiteEntity>)
}

package com.example.sekai.di

import android.content.Context
import androidx.room.Room
import com.example.sekai.data.local.AppDatabase
import com.example.sekai.data.repository.OfflineFirstWebsiteRepository
import com.example.sekai.domain.repository.WebsiteRepository
import com.example.sekai.domain.usecase.GetHomePagesUseCase
import com.example.sekai.domain.usecase.SetDefaultUrlUseCase

/**
 * Manual dependency-injection container, owned by [com.example.sekai.SekaiApplication].
 * Keeps the single-module app free of an annotation-processor DI framework while still wiring the
 * data → domain → UI graph in one place.
 */
class AppContainer(context: Context) {

    private val database: AppDatabase = Room
        .databaseBuilder(context, AppDatabase::class.java, "sekai.db")
        .build()

    val websiteRepository: WebsiteRepository =
        OfflineFirstWebsiteRepository(database.websiteDao())

    val getHomePagesUseCase: GetHomePagesUseCase = GetHomePagesUseCase(websiteRepository)

    val setDefaultUrlUseCase: SetDefaultUrlUseCase = SetDefaultUrlUseCase(websiteRepository)
}

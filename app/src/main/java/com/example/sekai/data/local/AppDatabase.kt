package com.example.sekai.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [WebsiteEntity::class], version = 1, exportSchema = true)
abstract class AppDatabase : RoomDatabase() {
    abstract fun websiteDao(): WebsiteDao
}

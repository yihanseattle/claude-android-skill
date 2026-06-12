package com.example.sekai.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.sekai.domain.model.Website

/** Room representation of a Home pager page. [position] gives the explicit pager order. */
@Entity(tableName = "websites")
data class WebsiteEntity(
    @PrimaryKey val id: Long,
    val url: String,
    val isUserAdded: Boolean,
    val position: Int,
)

fun WebsiteEntity.asExternalModel(): Website = Website(
    id = id,
    url = url,
    isUserAdded = isUserAdded,
)

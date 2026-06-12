package com.example.sekai.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.DriveFileRenameOutline
import androidx.compose.material.icons.outlined.RocketLaunch
import androidx.compose.ui.graphics.vector.ImageVector

/** The five bottom-navigation destinations, in display order. CREATE is the elevated center tab. */
enum class TopLevelTab(
    val label: String,
    val icon: ImageVector,
) {
    HOME("Home", Icons.Outlined.RocketLaunch),
    EXPLORE("Explore", Icons.Filled.Explore),
    CREATE("Create", Icons.Filled.Add),
    DRAFTS("Drafts", Icons.Outlined.DriveFileRenameOutline),
    PROFILE("Profile", Icons.Filled.Person),
}

package com.example.sekai.domain.model

/**
 * A single page shown in the Home [androidx.compose.foundation.pager.HorizontalPager].
 *
 * @param id stable identity used as the pager key. The user-entered default page is always [USER_PAGE_ID].
 * @param url the address loaded into the page's WebView.
 * @param isUserAdded true when this is the URL the user typed in the Create tab (page 0).
 */
data class Website(
    val id: Long,
    val url: String,
    val isUserAdded: Boolean = false,
) {
    companion object {
        /** Fixed id/position reserved for the user-entered default page so it always sorts first. */
        const val USER_PAGE_ID: Long = 0L
        const val USER_PAGE_POSITION: Int = 0

        /** Number of randomly generated websites seeded on first launch. */
        const val SEED_COUNT: Int = 20
    }
}

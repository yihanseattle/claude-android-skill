package com.example.sekai.data

import kotlin.random.Random

/**
 * Generates randomly chosen website URLs for the initial Home pager seed.
 *
 * A curated pool of real, reachable domains is used (rather than truly random hostnames) so the
 * WebViews actually render content and the HTTP cache can serve them offline on later launches.
 */
class RandomWebsiteGenerator(
    private val random: Random = Random.Default,
) {
    fun generate(count: Int): List<String> =
        (0 until count).map { index ->
            val domain = POOL[random.nextInt(POOL.size)]
            // Vary the path per page so every WebView loads a distinct address.
            "$domain/?sekai=$index"
        }

    companion object {
        val POOL: List<String> = listOf(
            "https://example.com",
            "https://www.wikipedia.org",
            "https://developer.android.com",
            "https://kotlinlang.org",
            "https://www.android.com",
            "https://github.com",
            "https://news.ycombinator.com",
            "https://www.bing.com",
            "https://duckduckgo.com",
            "https://www.mozilla.org",
            "https://m3.material.io",
            "https://www.gnu.org",
            "https://www.openstreetmap.org",
            "https://archive.org",
            "https://www.apache.org",
        )
    }
}

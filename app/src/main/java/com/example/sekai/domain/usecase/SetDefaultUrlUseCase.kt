package com.example.sekai.domain.usecase

import com.example.sekai.domain.repository.WebsiteRepository

/** Validates/normalizes a user-entered URL and stores it as the Home pager's default page (page 0). */
class SetDefaultUrlUseCase(
    private val repository: WebsiteRepository,
) {
    /** @return the normalized URL on success, or null when [raw] is blank. */
    suspend operator fun invoke(raw: String): String? {
        val normalized = normalize(raw) ?: return null
        repository.setDefaultUrl(normalized)
        return normalized
    }

    companion object {
        /** Trims input and prepends https:// when no scheme is present. Returns null for blank input. */
        fun normalize(raw: String): String? {
            val trimmed = raw.trim()
            if (trimmed.isEmpty()) return null
            return if (trimmed.startsWith("http://") || trimmed.startsWith("https://")) {
                trimmed
            } else {
                "https://$trimmed"
            }
        }
    }
}

package com.example.sekai.ui.preview

import com.example.sekai.domain.model.Website

/** Sample pager pages used by `@Preview` functions and screenshot tests. */
val PreviewWebsites: List<Website> = buildList {
    add(Website(id = Website.USER_PAGE_ID, url = "https://example.com", isUserAdded = true))
    addAll(
        (1..20).map { i ->
            Website(id = i.toLong(), url = "https://site$i.example.com/?sekai=$i")
        },
    )
}

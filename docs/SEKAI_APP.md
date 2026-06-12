# Sekai — Offline-First WebView-Pager App

A demo Android app built at the root of this repo that recreates the **Sekai** 5-tab UI from the
reference screenshots, with a twist: the **Home tab is a `HorizontalPager` of 20 randomly generated
websites, each page a full-screen `WebView`**, and the **center "+" tab inputs a URL that becomes the
default (page 0) of the Home pager**. Built clean + offline-first.

## Architecture

Single-module app with clean-architecture packages and manual DI (no Hilt). Room is the single
source of truth (offline-first), exposed as a `Flow` so the pager re-renders reactively.

```
com.example.sekai
├── domain/            # model, repository interface, use cases (pure Kotlin)
│   ├── model/Website.kt
│   ├── repository/WebsiteRepository.kt
│   └── usecase/{GetHomePagesUseCase, SetDefaultUrlUseCase}.kt
├── data/              # Room + offline-first repository impl
│   ├── local/{AppDatabase, WebsiteEntity, WebsiteDao}.kt
│   ├── RandomWebsiteGenerator.kt
│   └── repository/OfflineFirstWebsiteRepository.kt
├── di/AppContainer.kt # manual DI graph, owned by SekaiApplication
└── ui/
    ├── MainScreen.kt + TopLevelTab.kt   # Scaffold + 5-tab bottom bar (elevated center +)
    ├── components/{WebPage, WebPagePlaceholder}.kt   # WebView in pager + preview stand-in
    ├── home/  create/  explore/  drafts/  profile/   # the 5 tab screens (+ @Preview each)
    └── theme/
```

Data flow (UDF): events flow down (`onSubmit`, `onSelect`), data flows up via `StateFlow<UiState>`.

## How the requirements map

| Requirement | Implementation |
|-------------|----------------|
| Home pager of 20 random websites, each a full WebView | `HomeScreen` → `HorizontalPager` keyed by stable id, `beyondViewportPageCount=1`; each page is `WebPage` (an `AndroidView`-hosted `WebView`). |
| Swiping shows each WebView separately | `WebPage` builds its `WebView` once per URL via `remember(url)`; the pager retains neighbors. |
| Center tab inputs a URL → default page in Home | `CreateScreen` text field → `SetDefaultUrlUseCase` (normalizes, prepends `https://`) → repo upserts row `id=0, position=0`; the ordered `Flow` re-emits so it appears as page 0, then `scrollToPage(0)`. |
| Offline-first | `OfflineFirstWebsiteRepository` reads/writes Room; `ensureSeeded()` populates 20 sites once; user URL persists across restarts. |
| 20 random websites | `RandomWebsiteGenerator` draws from a curated real-domain pool (so WebViews render and cache). |
| @Preview matches screenshots | Every screen has a Pixel-sized `@Preview`. `WebPage` swaps in `WebPagePlaceholder` under `LocalInspectionMode`, since a live `WebView` can't render in a preview. |

## Build & run

Requires JDK 17 (pinned in `gradle.properties` via `org.gradle.java.home`) — AGP 8.7.3 / Kotlin 2.0.21,
Gradle 8.9 (wrapper). `local.properties` points at the Android SDK.

```bash
./gradlew :app:assembleDebug                 # build the APK
./gradlew :app:testDebugUnitTest             # unit + screenshot tests
./gradlew :app:recordRoborazziDebug          # (re)record preview baselines
./gradlew :app:verifyRoborazziDebug          # verify previews against baselines
adb install app/build/outputs/apk/debug/app-debug.apk
```

## Tests

- **Unit** (`src/test`, fakes + Turbine): `OfflineFirstWebsiteRepositoryTest`, `WebsiteDaoTest`
  (Robolectric + in-memory Room), `HomeViewModelTest`, `CreateViewModelTest`.
- **Screenshot** (Roborazzi + Robolectric): `ScreenshotTests` captures each screen with
  `LocalInspectionMode` forced on. Baselines in `app/screenshots/`.

## Screenshots

See [`screenshots/`](screenshots): `preview/` = Compose `@Preview`/Roborazzi captures, `after/` =
live captures from the running app (including the URL→page-0 flow and persistence after relaunch).
`reference/` describes the original Sekai design screenshots used as the "before".

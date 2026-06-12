package com.example.sekai.ui.components

import android.view.ViewGroup
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.viewinterop.AndroidView

/**
 * A single full-screen page in the Home pager. Hosts a real [WebView] on-device, but renders a
 * lightweight [WebPagePlaceholder] under Compose `@Preview`/screenshot tests, where there is no real
 * view system or network ([LocalInspectionMode] is true).
 */
@Composable
fun WebPage(
    url: String,
    modifier: Modifier = Modifier,
) {
    if (LocalInspectionMode.current) {
        WebPagePlaceholder(url = url, modifier = modifier)
        return
    }

    val context = LocalContext.current
    // Build the WebView once per URL and reuse the same instance across recompositions and swipes.
    // Creating it here (not inside the AndroidView factory) is what prevents the reload-on-recompose bug.
    val webView = remember(url) {
        WebView(context).apply {
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT,
            )
            webViewClient = WebViewClient()
            with(settings) {
                javaScriptEnabled = true
                domStorageEnabled = true
                loadWithOverviewMode = true
                useWideViewPort = true
                // Offline-first: serve from cache when available, fall back to network otherwise.
                cacheMode = WebSettings.LOAD_CACHE_ELSE_NETWORK
            }
            loadUrl(url)
        }
    }

    AndroidView(
        factory = { webView },
        modifier = modifier,
        onRelease = { it.destroy() },
    )

    // Pause JS/timers when the page leaves composition (off-screen pager pages), resume on return.
    DisposableEffect(webView) {
        webView.onResume()
        onDispose { webView.onPause() }
    }
}

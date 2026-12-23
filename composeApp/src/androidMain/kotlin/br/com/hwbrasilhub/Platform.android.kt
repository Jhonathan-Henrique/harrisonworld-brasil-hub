package br.com.hwbrasilhub

import android.annotation.SuppressLint
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView

class AndroidStore(context: Context) : Store {
    private val prefs = context.getSharedPreferences("hub", Context.MODE_PRIVATE)
    override fun get(key: String): String? = prefs.getString(key, null)
    override fun put(key: String, value: String) = prefs.edit().putString(key, value).apply()
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
actual fun YouTubePlayer(videoId: String, modifier: Modifier) {
    key(videoId) {
        AndroidView(
            modifier = modifier,
            factory = { context ->
                WebView(context).apply {
                    // Sem isto o WebView mede a página com altura zero e o vídeo toca sem aparecer.
                    layoutParams = ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT)
                    setBackgroundColor(Color.BLACK)
                    settings.javaScriptEnabled = true
                    settings.domStorageEnabled = true
                    settings.mediaPlaybackRequiresUserGesture = false
                    webChromeClient = WebChromeClient()
                    webViewClient = object : WebViewClient() {
                        // Toques em links do player abrem no app do YouTube, não aqui dentro.
                        override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest): Boolean {
                            if (!request.isForMainFrame) return false
                            try {
                                context.startActivity(Intent(Intent.ACTION_VIEW, request.url))
                            } catch (_: ActivityNotFoundException) {
                            }
                            return true
                        }
                    }
                    loadDataWithBaseURL(PLAYER_ORIGIN, playerHtml(videoId), "text/html", "utf-8", null)
                }
            },
            onRelease = { it.destroy() },
        )
    }
}

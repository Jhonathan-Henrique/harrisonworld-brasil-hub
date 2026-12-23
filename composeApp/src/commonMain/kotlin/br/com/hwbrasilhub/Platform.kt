package br.com.hwbrasilhub

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/** Guarda preferências simples no aparelho. */
interface Store {
    fun get(key: String): String?
    fun put(key: String, value: String)
}

/** Player oficial do YouTube dentro do app (WebView no Android, WKWebView no iPhone). */
@Composable
expect fun YouTubePlayer(videoId: String, modifier: Modifier)

/** O YouTube só libera o player incorporado quando a página se identifica com um endereço. */
internal const val PLAYER_ORIGIN = "https://br.com.hwbrasilhub"

internal fun playerHtml(videoId: String) = """
    <!DOCTYPE html><html><head>
    <meta name="viewport" content="width=device-width,initial-scale=1">
    <meta name="referrer" content="strict-origin-when-cross-origin">
    <style>html,body{margin:0;height:100%;background:#000;overflow:hidden}iframe{border:0;width:100%;height:100%}</style>
    </head><body>
    <iframe src="https://www.youtube.com/embed/$videoId?playsinline=1&rel=0&autoplay=1&hl=pt-BR"
      referrerpolicy="strict-origin-when-cross-origin" allow="autoplay; encrypted-media; fullscreen" allowfullscreen></iframe>
    </body></html>
""".trimIndent()

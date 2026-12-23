package br.com.hwbrasilhub

import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.UIKitView
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.readValue
import platform.CoreGraphics.CGRectZero
import platform.Foundation.NSURL
import platform.Foundation.NSUserDefaults
import platform.UIKit.UIColor
import platform.WebKit.WKAudiovisualMediaTypeNone
import platform.WebKit.WKWebView
import platform.WebKit.WKWebViewConfiguration

class IosStore : Store {
    private val defaults = NSUserDefaults.standardUserDefaults
    override fun get(key: String): String? = defaults.stringForKey(key)
    override fun put(key: String, value: String) = defaults.setObject(value, key)
}

@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun YouTubePlayer(videoId: String, modifier: Modifier) {
    key(videoId) {
        UIKitView(
            modifier = modifier,
            factory = {
                val config = WKWebViewConfiguration().apply {
                    allowsInlineMediaPlayback = true
                    mediaTypesRequiringUserActionForPlayback = WKAudiovisualMediaTypeNone
                }
                WKWebView(frame = CGRectZero.readValue(), configuration = config).apply {
                    backgroundColor = UIColor.blackColor
                    opaque = false
                    scrollView.scrollEnabled = false
                    loadHTMLString(playerHtml(videoId), NSURL(string = PLAYER_ORIGIN))
                }
            },
            onRelease = { it.stopLoading() },
        )
    }
}

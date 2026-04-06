package com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.web

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Build
import android.os.Message
import android.view.View
import android.view.ViewGroup
import android.webkit.CookieManager
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.FrameLayout
import android.widget.ProgressBar
import android.widget.VideoView
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.MimeTypes
import androidx.media3.common.Player
import androidx.media3.datasource.DefaultHttpDataSource
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory
import androidx.media3.ui.PlayerView
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.Activity.ParsedStreamSource
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.Activity.appendTokenToStreamUrl
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.Activity.extractYouTubeId
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.Activity.fetchTokenSync
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.Activity.parseStreamSource

fun prepareReferenceWebView(
    activity: Activity,
    webView: WebView,
    progressView: View? = null,
    toolbar: View? = null,
): ReferenceWebChromeClient {
    webView.settings.apply {
        javaScriptEnabled = true
        domStorageEnabled = true
        databaseEnabled = true
        mediaPlaybackRequiresUserGesture = false
        loadWithOverviewMode = true
        useWideViewPort = true
        builtInZoomControls = false
        displayZoomControls = false
        javaScriptCanOpenWindowsAutomatically = true
        setSupportMultipleWindows(true)
        mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
        allowContentAccess = true
        allowFileAccess = true
    }
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
        CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true)
    }

    val chromeClient = ReferenceWebChromeClient(activity, webView, progressView, toolbar)
    webView.webChromeClient = chromeClient
    webView.webViewClient = ReferenceWebViewClient(activity, progressView)
    return chromeClient
}

fun loadReferenceStream(
    activity: Activity,
    url: String,
    webContainer: View?,
    webView: WebView?,
    videoContainer: View?,
    videoView: VideoView?,
    exoContainer: View?,
    playerView: PlayerView?,
    progressView: View? = null,
    toolbar: View? = null,
    onPlayerChanged: (ExoPlayer?) -> Unit = {},
) {
    onPlayerChanged(null)
    val source = parseStreamSource(url)
    if (source.playbackUrl.isBlank()) {
        progressView?.visibility = View.GONE
        webContainer?.visibility = View.GONE
        videoContainer?.visibility = View.GONE
        exoContainer?.visibility = View.GONE
        return
    }

    if (source.tokenApi.isNotBlank()) {
        progressView?.visibility = View.VISIBLE
        Thread {
            val token = fetchTokenSync(source.tokenApi)
            val resolvedUrl = appendTokenToStreamUrl(source.playbackUrl, token.orEmpty())
            activity.runOnUiThread {
                loadResolvedStream(
                    activity = activity,
                    source = source.copy(playbackUrl = resolvedUrl),
                    webContainer = webContainer,
                    webView = webView,
                    videoContainer = videoContainer,
                    videoView = videoView,
                    exoContainer = exoContainer,
                    playerView = playerView,
                    progressView = progressView,
                    toolbar = toolbar,
                    onPlayerChanged = onPlayerChanged,
                )
            }
        }.start()
        return
    }

    loadResolvedStream(
        activity = activity,
        source = source,
        webContainer = webContainer,
        webView = webView,
        videoContainer = videoContainer,
        videoView = videoView,
        exoContainer = exoContainer,
        playerView = playerView,
        progressView = progressView,
        toolbar = toolbar,
        onPlayerChanged = onPlayerChanged,
    )
}

private fun loadResolvedStream(
    activity: Activity,
    source: ParsedStreamSource,
    webContainer: View?,
    webView: WebView?,
    videoContainer: View?,
    videoView: VideoView?,
    exoContainer: View?,
    playerView: PlayerView?,
    progressView: View?,
    toolbar: View?,
    onPlayerChanged: (ExoPlayer?) -> Unit,
) {
    val resolvedUrl = source.playbackUrl
    val youtubeId = extractYouTubeId(resolvedUrl)
    if (youtubeId != null) {
        showWebView(
            activity = activity,
            webContainer = webContainer,
            webView = webView,
            videoContainer = videoContainer,
            videoView = videoView,
            exoContainer = exoContainer,
            progressView = progressView,
            toolbar = toolbar,
            url = "https://www.youtube.com/embed/$youtubeId?autoplay=1&playsinline=1",
        )
        onPlayerChanged(null)
        return
    }

    if (playerView != null && exoContainer != null && resolvedUrl.startsWith("http", ignoreCase = true)) {
        videoView?.stopPlayback()
        videoContainer?.visibility = View.GONE
        webContainer?.visibility = View.GONE
        exoContainer.visibility = View.VISIBLE
        progressView?.visibility = View.VISIBLE
        webView?.stopLoading()

        val exoPlayer = buildExoPlayer(activity, source, resolvedUrl, progressView)
        playerView.player = exoPlayer
        onPlayerChanged(exoPlayer)
        return
    }

    showWebView(
        activity = activity,
        webContainer = webContainer,
        webView = webView,
        videoContainer = videoContainer,
        videoView = videoView,
        exoContainer = exoContainer,
        progressView = progressView,
        toolbar = toolbar,
        url = resolvedUrl,
    )
    onPlayerChanged(null)
}

private fun showWebView(
    activity: Activity,
    webContainer: View?,
    webView: WebView?,
    videoContainer: View?,
    videoView: VideoView?,
    exoContainer: View?,
    progressView: View?,
    toolbar: View?,
    url: String,
) {
    videoView?.stopPlayback()
    exoContainer?.visibility = View.GONE
    videoContainer?.visibility = View.GONE
    webContainer?.visibility = View.VISIBLE
    webView?.let {
        prepareReferenceWebView(activity, it, progressView, toolbar)
        progressView?.visibility = View.VISIBLE
        it.loadUrl(url)
    } ?: run {
        progressView?.visibility = View.GONE
    }
}

private fun buildExoPlayer(
    activity: Activity,
    source: ParsedStreamSource,
    resolvedUrl: String,
    progressView: View?,
): ExoPlayer {
    val requestHeaders = source.headers.toMutableMap()
    val userAgent = requestHeaders.remove("User-Agent")
    val dataSourceFactory = DefaultHttpDataSource.Factory()
        .setAllowCrossProtocolRedirects(true)
        .setDefaultRequestProperties(requestHeaders)
        .apply {
            if (!userAgent.isNullOrBlank()) {
                setUserAgent(userAgent)
            }
        }

    val exoPlayer = ExoPlayer.Builder(activity)
        .setMediaSourceFactory(DefaultMediaSourceFactory(dataSourceFactory))
        .build()

    exoPlayer.addListener(object : Player.Listener {
        override fun onPlaybackStateChanged(playbackState: Int) {
            if (playbackState == Player.STATE_READY || playbackState == Player.STATE_ENDED) {
                progressView?.visibility = View.GONE
            }
        }

        override fun onPlayerError(error: androidx.media3.common.PlaybackException) {
            progressView?.visibility = View.GONE
        }
    })

    val mediaItemBuilder = MediaItem.Builder()
        .setUri(Uri.parse(resolvedUrl))

    inferMimeType(resolvedUrl)?.let(mediaItemBuilder::setMimeType)
    drmConfiguration(source)?.let(mediaItemBuilder::setDrmConfiguration)

    exoPlayer.setMediaItem(mediaItemBuilder.build())
    exoPlayer.prepare()
    exoPlayer.playWhenReady = true
    return exoPlayer
}

private fun drmConfiguration(source: ParsedStreamSource): MediaItem.DrmConfiguration? {
    if (source.drmLicense.isBlank()) return null
    val schemeUuid = when (source.drmScheme.trim().lowercase()) {
        "widevine" -> C.WIDEVINE_UUID
        "playready" -> C.PLAYREADY_UUID
        else -> null
    } ?: return null

    return MediaItem.DrmConfiguration.Builder(schemeUuid)
        .setLicenseUri(source.drmLicense)
        .setMultiSession(false)
        .setLicenseRequestHeaders(source.headers)
        .build()
}

private fun inferMimeType(url: String): String? {
    val normalized = url.substringBefore("?").lowercase()
    return when {
        normalized.endsWith(".m3u8") -> MimeTypes.APPLICATION_M3U8
        normalized.endsWith(".mpd") -> MimeTypes.APPLICATION_MPD
        normalized.endsWith(".ism") || normalized.endsWith(".isml") -> MimeTypes.APPLICATION_SS
        normalized.endsWith(".mp4") -> MimeTypes.VIDEO_MP4
        normalized.endsWith(".mkv") -> MimeTypes.VIDEO_MATROSKA
        normalized.endsWith(".webm") -> MimeTypes.VIDEO_WEBM
        normalized.endsWith(".mov") -> MimeTypes.VIDEO_MP4
        else -> null
    }
}

private class ReferenceWebViewClient(
    private val activity: Activity,
    private val progressView: View?,
) : WebViewClient() {
    override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?): Boolean =
        shouldHandleUrl(request?.url?.toString().orEmpty())

    override fun shouldOverrideUrlLoading(view: WebView?, url: String?): Boolean =
        shouldHandleUrl(url.orEmpty())

    override fun onPageFinished(view: WebView?, url: String?) {
        super.onPageFinished(view, url)
        progressView?.visibility = View.GONE
    }

    override fun onPageStarted(view: WebView?, url: String?, favicon: android.graphics.Bitmap?) {
        super.onPageStarted(view, url, favicon)
        progressView?.visibility = View.VISIBLE
    }

    private fun shouldHandleUrl(url: String): Boolean {
        if (url.isBlank()) return false
        val scheme = runCatching { Uri.parse(url).scheme.orEmpty().lowercase() }.getOrDefault("")
        if (scheme in listOf("http", "https", "about", "javascript", "data", "file", "blob")) {
            return false
        }
        return openExternalIntent(activity, url)
    }
}

open class ReferenceWebChromeClient(
    private val activity: Activity,
    private val mainWebView: WebView,
    private val progressView: View?,
    private val toolbar: View?,
) : WebChromeClient() {
    private var customView: View? = null
    private var customViewCallback: CustomViewCallback? = null
    private var customViewContainer: FrameLayout? = null

    override fun onProgressChanged(view: WebView?, newProgress: Int) {
        super.onProgressChanged(view, newProgress)
        progressView?.visibility = if (newProgress >= 100) View.GONE else View.VISIBLE
    }

    override fun onCreateWindow(
        view: WebView?,
        isDialog: Boolean,
        isUserGesture: Boolean,
        resultMsg: Message?,
    ): Boolean {
        val transport = resultMsg?.obj as? WebView.WebViewTransport ?: return false
        val popupWebView = WebView(activity)
        prepareReferenceWebView(activity, popupWebView, progressView, toolbar)
        popupWebView.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?): Boolean {
                val targetUrl = request?.url?.toString().orEmpty()
                return if (targetUrl.isBlank()) {
                    false
                } else {
                    mainWebView.loadUrl(targetUrl)
                    true
                }
            }

            override fun shouldOverrideUrlLoading(view: WebView?, url: String?): Boolean {
                val targetUrl = url.orEmpty()
                return if (targetUrl.isBlank()) {
                    false
                } else {
                    mainWebView.loadUrl(targetUrl)
                    true
                }
            }
        }
        transport.webView = popupWebView
        resultMsg.sendToTarget()
        return true
    }

    override fun onShowCustomView(view: View?, callback: CustomViewCallback?) {
        if (view == null) return
        if (customView != null) {
            callback?.onCustomViewHidden()
            return
        }

        val root = activity.findViewById<ViewGroup>(android.R.id.content)
        val overlay = FrameLayout(activity).apply {
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT,
            )
            setBackgroundColor(Color.BLACK)
            addView(
                view,
                FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT,
                ),
            )
        }
        customView = view
        customViewCallback = callback
        customViewContainer = overlay
        toolbar?.visibility = View.GONE
        root.addView(overlay)
    }

    override fun onHideCustomView() {
        val root = activity.findViewById<ViewGroup>(android.R.id.content)
        customViewContainer?.let { root.removeView(it) }
        customView = null
        customViewContainer = null
        toolbar?.visibility = View.VISIBLE
        customViewCallback?.onCustomViewHidden()
        customViewCallback = null
    }
}

private fun openExternalIntent(activity: Activity, url: String): Boolean {
    return runCatching {
        val intent = if (url.startsWith("intent://")) {
            Intent.parseUri(url, Intent.URI_INTENT_SCHEME)
        } else {
            Intent(Intent.ACTION_VIEW, Uri.parse(url))
        }
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        activity.startActivity(intent)
        true
    }.getOrElse { throwable ->
        if (throwable is ActivityNotFoundException && url.startsWith("intent://")) {
            val fallback = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            runCatching {
                activity.startActivity(fallback.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
                true
            }.getOrDefault(false)
        } else {
            false
        }
    }
}

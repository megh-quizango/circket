package com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.Activity

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.VideoView
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.R
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.core.BaseLayoutActivity
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.core.launchManualCustomTabSequence
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.web.loadReferenceStream
import com.personal.sdk.AdConstValue
import com.personal.sdk.Ad_SharedPref
import com.personal.sdk.FlowManage
import de.hdodenhof.circleimageview.CircleImageView
import java.net.URL

private const val EXTRA_PREDICTION_TITLE = "prediction_title"
private const val EXTRA_PREDICTION_IMAGE = "prediction_image"
private const val EXTRA_PREDICTION_IMAGE_URL = "prediction_image_url"
private const val EXTRA_STREAM_URL = "browseUrl"
private const val EXTRA_STREAM_TITLE = "title"
private const val EXTRA_STREAM_URL_LEGACY = "liveStreamingUrl"
private const val EXTRA_HIDE_LOGO = "HideLogo"
private const val EXTRA_HIDE_LOGO_BOTTOM = "HideLogoBottom"
private const val EXTRA_FIREBASE_MATCH_INDEX = "firebase_match_index"
private const val STREAM_ACTIVITY_TAG = "ReferencePlayer"

internal data class StreamOption(
    val label: String,
    val url: String,
    val hideLogo: String = "",
    val hideBottomLogo: String = "",
    val webUrl: String = "",
    val bannerUrl: String = "",
    val isRedirect: Boolean = false,
)

private data class FantasyCard(
    val title: String,
    val bannerRes: Int = R.drawable.don_ad_back_blur,
    val bannerUrl: String = "",
)

class FirstPageActivity : BaseLayoutActivity(R.layout.activity_start) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bindReferenceAnimationAd()
        applyReferenceStartSlots(onResume = false)
        findViewById<ImageView>(R.id.livescore)?.setOnClickListener { openScreen<MainActivity>() }
        findViewById<ImageView>(R.id.liveTv)?.setOnClickListener { openScreen<TournamentListActivity>() }
        findViewById<ImageView>(R.id.ivFantasy)?.setOnClickListener { openScreen<FantasyActivity>() }
        findViewById<ImageView>(R.id.ivUpcoming)?.setOnClickListener { openScreen<SchedulesActivity>() }
    }

    override fun onResume() {
        super.onResume()
        applyReferenceStartSlots(onResume = true)
    }

    override fun handleBackNavigation() = showReferenceExitBottomSheet()

    private fun applyReferenceStartSlots(onResume: Boolean) {
        val hasFantasy = Ad_SharedPref.getString(AdConstValue.App_Fantasy_Screen, "0").equals("1", ignoreCase = true)
        val hasLiveStreaming = Ad_SharedPref.getInteger(AdConstValue.App_Live_Streaming_Status, 0) >= 1
        val showMiddleBanner = hasLiveStreaming && hasFantasy

        findViewById<View>(R.id.ivFantasy)?.visibility = if (hasFantasy) View.VISIBLE else View.GONE
        findViewById<View>(R.id.liveTv)?.visibility = if (hasLiveStreaming) View.VISIBLE else View.GONE
        findViewById<View>(R.id.llBottomBanner)?.visibility = View.GONE
        findViewById<View>(R.id.llBottomNative)?.visibility = View.GONE

        if (showMiddleBanner) {
            findViewById<View>(R.id.ad_main2)?.visibility = View.VISIBLE
            findViewById<View>(R.id.ad_main2)?.post {
                if (onResume) {
                    FlowManage.showOnResumeNativeView(
                        activity = this,
                        container = findViewById(R.id.native_container2),
                        placeholder = findViewById(R.id.native_space_img2),
                        shouldShow = false,
                        nativeType = FlowManage.NATIVE_BIG,
                    )
                } else {
                    FlowManage.showNativeView(
                        activity = this,
                        container = findViewById(R.id.native_container2),
                        placeholder = findViewById(R.id.native_space_img2),
                        shouldShow = false,
                        nativeType = FlowManage.NATIVE_BIG,
                    )
                }
            }
        } else {
            findViewById<View>(R.id.ad_main2)?.visibility = View.GONE
        }
    }
}

class FantasyActivity : BaseLayoutActivity(R.layout.don_activity_fantasy) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        findViewById<ImageView>(R.id.ivBack)?.setOnClickListener { finishWithInterstitial() }
        findViewById<TextView>(R.id.titlename)?.apply {
            text = "Fantasy Team 11"
            isSelected = true
        }

        val progress = findViewById<ProgressBar>(R.id.progress_circular)
        val recycler = findViewById<RecyclerView>(R.id.predictionRecyclerView)
        val placeholder = findViewById<TextView>(R.id.placeHolder)
        recycler.layoutManager = LinearLayoutManager(this)
        progress.visibility = View.VISIBLE
        recycler.visibility = View.GONE
        placeholder.visibility = View.GONE

        fun bind(items: List<FantasyCard>) {
            recycler.adapter = FantasyAdapter(items) { card ->
                openIntent(
                    Intent(this, PredictionViewActivity::class.java)
                        .putExtra(EXTRA_PREDICTION_TITLE, card.title)
                        .putExtra(EXTRA_PREDICTION_IMAGE, card.bannerRes)
                        .putExtra(EXTRA_PREDICTION_IMAGE_URL, card.bannerUrl),
                )
            }
            progress.visibility = View.GONE
            recycler.visibility = if (items.isEmpty()) View.GONE else View.VISIBLE
            placeholder.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
        }

        ReferenceFantasyStore.loadCards(forceRefresh = true) { result ->
            val items = result.getOrElse { emptyList() }.map {
                FantasyCard(
                    title = it.title,
                    bannerUrl = it.bannerUrl,
                )
            }
            placeholder.text = if (result.isSuccess) "No Data Found !" else "Fantasy data unavailable"
            bind(items)
        }
    }
}

class LiveStreamingListActivity : BaseLayoutActivity(R.layout.activity_live_streaming_list) {
    private val streamAdHandler = Handler(Looper.getMainLooper())
    private val streamAdRunnable = object : Runnable {
        override fun run() {
            if (shouldRunStreamTicker) {
                launchManualCustomTabSequence(this@LiveStreamingListActivity)
                streamAdHandler.postDelayed(this, STREAM_CUSTOM_TAB_INTERVAL_MS)
            }
        }
    }
    private var previewWebView: WebView? = null
    private var previewVideoView: VideoView? = null
    private var previewPlayerView: PlayerView? = null
    private var previewPlayer: ExoPlayer? = null
    private var requestedRemoteMatchId: Int = 0
    private var requestedFirebaseMatchIndex: Int = -1
    private var shouldRunStreamTicker: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestedRemoteMatchId = intent.getIntExtra(EXTRA_REMOTE_MATCH_ID, 0)
        requestedFirebaseMatchIndex = intent.getIntExtra(EXTRA_FIREBASE_MATCH_INDEX, -1)
        findViewById<View>(R.id.backapp)?.setOnClickListener { finishWithInterstitial() }
        findViewById<TextView>(R.id.titlename)?.isSelected = true

        previewWebView = findViewById(R.id.webview)
        previewVideoView = findViewById(R.id.videoView)
        previewPlayerView = findViewById(R.id.exoplayerView)
        bindMatchStreams()
    }

    private fun bindMatchStreams() {
        val previewContainer = findViewById<LinearLayout>(R.id.llLiveTvScreen)
        val defaultContainer = findViewById<LinearLayout>(R.id.llDefault1)
        val previewProgress = findViewById<ProgressBar>(R.id.progressBar)
        val fullScreen = findViewById<View>(R.id.ivFullScreenView)
        val webContainer = findViewById<View>(R.id.llWebView)
        val videoContainer = findViewById<View>(R.id.llVideoView)
        val exoContainer = findViewById<View>(R.id.llExoPlayer)
        val toolbar = findViewById<View>(R.id.healthtoolbar)
        val titleView = findViewById<TextView>(R.id.titlename)
        val defaultBanner = findViewById<ImageView>(R.id.ivMoreAppBanner)
        val backgroundBanner = findViewById<ImageView>(R.id.ivBg)
        val defaultBannerProgress = findViewById<View>(R.id.probar)
        val logoLeft = findViewById<ImageView>(R.id.ivHideChannelLogoLeft)
        val logoRight = findViewById<ImageView>(R.id.ivHideChannelLogoRight)
        val logoLeftBottom = findViewById<ImageView>(R.id.ivHideChannelLogoLeftBottom)
        val logoRightBottom = findViewById<ImageView>(R.id.ivHideChannelLogoRightBottom)
        val buttonIds = listOf(
            R.id.tvHD1, R.id.tvHD2, R.id.tvHD3, R.id.tvHD4, R.id.tvHD5, R.id.tvHD6,
            R.id.tvSD1, R.id.tvSD2, R.id.tvSD3, R.id.tvSD4, R.id.tvSD5, R.id.tvSD6,
        )

        fun loadPreview(option: StreamOption) {
            shouldRunStreamTicker = option.url.isNotBlank()
            updateStreamTicker()
            previewContainer.visibility = View.VISIBLE
            defaultContainer.visibility = View.GONE
            fullScreen.visibility = View.VISIBLE
            applyChannelLogoState(
                topMode = resolveLogoMode(Ad_SharedPref.getInteger(AdConstValue.Channel_Logo_Hide, 0), option.hideLogo),
                bottomMode = resolveLogoMode(Ad_SharedPref.getInteger(AdConstValue.Channel_Logo_Hide_Bottom, 0), option.hideBottomLogo),
                imageUrl = Ad_SharedPref.getString(AdConstValue.Image_Hide_Logo, "0"),
                left = logoLeft,
                right = logoRight,
                leftBottom = logoLeftBottom,
                rightBottom = logoRightBottom,
            )
            loadReferenceStream(
                activity = this,
                url = option.url,
                webContainer = webContainer,
                webView = previewWebView,
                videoContainer = videoContainer,
                videoView = previewVideoView,
                exoContainer = exoContainer,
                playerView = previewPlayerView,
                progressView = previewProgress,
                toolbar = toolbar,
                onPlayerChanged = ::swapPreviewPlayer,
            )
            fullScreen.setOnClickListener { launchStreamDestination(option) }
        }

        fun renderFirebaseMatch(league: FirebaseLeagueData, match: FirebaseLiveMatch) {
            val commonLink = league.commonStreamingLink
            val options = match.urls.mapIndexed { index, url ->
                val resolvedStreamingUrl = resolveFirebaseStreamUrl(commonLink, url)
                StreamOption(
                    label = url.name.ifBlank { defaultLabelFor(index) },
                    url = resolvedStreamingUrl,
                    hideLogo = url.hideLogo,
                    hideBottomLogo = url.hideBottomLogo,
                    webUrl = url.web,
                    bannerUrl = url.banner.ifBlank { match.banner.ifBlank { league.banner } },
                    isRedirect = url.isRedirect,
                )
            }
            val buttonOptions = mirrorOptionsForQualityRows(options)

            titleView?.text = league.leagueName.ifBlank { match.tvName.ifBlank { match.matchName } }
            defaultBanner?.loadRemoteImage(match.banner.ifBlank { league.banner }, R.drawable.dk_no_more_banner)
            backgroundBanner?.loadRemoteImage(match.banner.ifBlank { league.banner }, R.drawable.dk_no_more_banner)
            defaultBannerProgress?.visibility = View.GONE

            if (league.appDirectTvMode == 1) {
                options.firstOrNull { it.url.isNotBlank() }?.let(::loadPreview) ?: run {
                    shouldRunStreamTicker = false
                    updateStreamTicker()
                    previewContainer.visibility = View.GONE
                    defaultContainer.visibility = View.VISIBLE
                    fullScreen.visibility = View.GONE
                }
            } else {
                shouldRunStreamTicker = false
                updateStreamTicker()
                previewContainer.visibility = View.GONE
                defaultContainer.visibility = View.VISIBLE
                fullScreen.visibility = View.GONE
                previewProgress.visibility = View.GONE
                applyChannelLogoState(0, 0, "", logoLeft, logoRight, logoLeftBottom, logoRightBottom)
            }

            buttonIds.forEachIndexed { index, id ->
                findViewById<TextView>(id)?.apply {
                    val option = buttonOptions.getOrNull(index)
                    visibility = if (option == null) View.GONE else View.VISIBLE
                    if (option == null) return@apply
                    text = option.label
                    isSelected = true
                    setOnClickListener {
                        if (option.url.isBlank()) {
                            openScreenDirect<NoLiveStreamingActivity>()
                        } else if (league.appDirectTvMode == 1) {
                            loadPreview(option)
                        } else {
                            launchStreamDestination(option)
                        }
                    }
                }
            }
        }

        val renderOptions: (String, List<StreamOption>) -> Unit = { title, options ->
            titleView?.text = title
            val buttonOptions = mirrorOptionsForQualityRows(options)
            val previewOption = options.firstOrNull { it.url.isNotBlank() }

            if (previewOption != null) {
                defaultBanner?.loadRemoteImage(previewOption.bannerUrl, R.drawable.dk_no_more_banner)
                backgroundBanner?.loadRemoteImage(previewOption.bannerUrl, R.drawable.dk_no_more_banner)
                defaultBannerProgress?.visibility = View.GONE
                loadPreview(previewOption)
            } else {
                shouldRunStreamTicker = false
                updateStreamTicker()
                previewContainer.visibility = View.GONE
                defaultContainer.visibility = View.VISIBLE
                fullScreen.visibility = View.GONE
                previewProgress.visibility = View.GONE
                defaultBannerProgress?.visibility = View.GONE
                applyChannelLogoState(0, 0, "", logoLeft, logoRight, logoLeftBottom, logoRightBottom)
            }

            buttonIds.forEachIndexed { index, id ->
                findViewById<TextView>(id)?.apply {
                    val option = buttonOptions.getOrNull(index)
                    visibility = if (option == null) View.GONE else View.VISIBLE
                    if (option == null) return@apply
                    text = option.label.ifBlank { defaultLabelFor(index) }
                    isSelected = true
                    setOnClickListener {
                        if (option.url.isBlank()) {
                            openScreen<NoLiveStreamingActivity>()
                        } else {
                            launchStreamDestination(option)
                        }
                    }
                }
            }
        }

        val cachedLeague = ReferenceFirebaseLiveStore.peekLeague()
        val cachedFirebaseMatch = if (requestedFirebaseMatchIndex >= 0) {
            cachedLeague?.matches?.getOrNull(requestedFirebaseMatchIndex)
        } else {
            null
        }
        if (cachedLeague != null && cachedFirebaseMatch != null) {
            renderFirebaseMatch(cachedLeague, cachedFirebaseMatch)
            return
        }

        if (requestedFirebaseMatchIndex >= 0) {
            titleView?.text = "Loading streams..."
            ReferenceFirebaseLiveStore.loadLeague { result ->
                if (isFinishing || isDestroyed) return@loadLeague
                val league = result.getOrNull()
                val match = league?.matches?.getOrNull(requestedFirebaseMatchIndex)
                if (league != null && match != null) {
                    renderFirebaseMatch(league, match)
                } else {
                    renderOptions(
                        Ad_SharedPref.getString(AdConstValue.App_Live_Streaming_Api_Name, getString(R.string.label)),
                        buildStreamingOptions(),
                    )
                }
            }
            return
        }

        val cachedRemote = RemoteFeedStore.findMatch(requestedRemoteMatchId)
        if (cachedRemote != null) {
            renderOptions(cachedRemote.title, cachedRemote.streams.ifEmpty { buildStreamingOptions() })
            return
        }

        if (requestedRemoteMatchId != 0 || RemoteFeedStore.peekMatches().isEmpty()) {
            titleView?.text = "Loading streams..."
            RemoteFeedStore.loadMatches { result ->
                if (isFinishing || isDestroyed) return@loadMatches
                val match = result.getOrNull()
                    ?.firstOrNull { it.id == requestedRemoteMatchId }
                    ?: result.getOrNull()?.firstOrNull()
                if (match != null) {
                    renderOptions(match.title, match.streams.ifEmpty { buildStreamingOptions() })
                } else {
                    renderOptions(
                        Ad_SharedPref.getString(AdConstValue.App_Live_Streaming_Api_Name, getString(R.string.label)),
                        buildStreamingOptions(),
                    )
                }
            }
            return
        }

        renderOptions(
            Ad_SharedPref.getString(AdConstValue.App_Live_Streaming_Api_Name, getString(R.string.label)),
            buildStreamingOptions(),
        )
    }

    private fun launchStreamDestination(option: StreamOption) {
        val resolvedTarget = resolveStreamLaunchUrl(option)
        Log.d(STREAM_ACTIVITY_TAG, "Launching stream option label=${option.label} target=$resolvedTarget web=${option.webUrl} redirect=${option.isRedirect}")
        FlowManage.showInterstitialView(this) {
            startActivity(
                Intent(this, WebLiveStreamingActivity::class.java)
                    .putExtra(EXTRA_STREAM_URL, resolvedTarget)
                    .putExtra(EXTRA_STREAM_URL_LEGACY, resolvedTarget)
                    .putExtra(EXTRA_STREAM_TITLE, option.label)
                    .putExtra(EXTRA_HIDE_LOGO, option.hideLogo)
                    .putExtra(EXTRA_HIDE_LOGO_BOTTOM, option.hideBottomLogo),
            )
        }
    }

    override fun onPause() {
        stopStreamTicker()
        previewPlayer?.pause()
        previewWebView?.onPause()
        previewVideoView?.pause()
        super.onPause()
    }

    override fun onResume() {
        super.onResume()
        previewWebView?.onResume()
        previewPlayer?.play()
        updateStreamTicker()
    }

    override fun onDestroy() {
        stopStreamTicker()
        previewPlayerView?.player = null
        previewPlayer?.release()
        previewPlayer = null
        previewVideoView?.stopPlayback()
        previewWebView?.destroy()
        previewWebView = null
        previewVideoView = null
        previewPlayerView = null
        super.onDestroy()
    }

    private fun swapPreviewPlayer(player: ExoPlayer?) {
        if (previewPlayer === player) return
        previewPlayerView?.player = null
        previewPlayer?.release()
        previewPlayer = player
        previewPlayerView?.player = player
    }

    private fun updateStreamTicker() {
        stopStreamTicker()
        if (shouldRunStreamTicker) {
            streamAdHandler.postDelayed(streamAdRunnable, STREAM_CUSTOM_TAB_INTERVAL_MS)
        }
    }

    private fun stopStreamTicker() {
        streamAdHandler.removeCallbacks(streamAdRunnable)
    }
}

class NoLiveStreamingActivity : BaseLayoutActivity(R.layout.activity_no_live_streaming)

class PredictionListActivity : BaseLayoutActivity(R.layout.don_activity_prediction_list) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        findViewById<ImageView>(R.id.img_back)?.setOnClickListener { finishWithInterstitial() }
        findViewById<TextView>(R.id.txt_title)?.apply {
            text = "Match Predictions"
            isSelected = true
        }

        val recycler = findViewById<RecyclerView>(R.id.predictionRecyclerView)
        val placeholder = findViewById<TextView>(R.id.placeHolder)
        val items = (ReferenceCatalog.matches(MatchMode.UPCOMING) + ReferenceCatalog.matches(MatchMode.LIVE)).distinctBy { it.id }

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = PredictionMatchAdapter(items) { match ->
            openIntent(
                Intent(this, PredictionViewActivity::class.java)
                    .putExtra(EXTRA_PREDICTION_TITLE, "${match.home.name} vs ${match.away.name}")
                    .putExtra(EXTRA_PREDICTION_IMAGE, predictionBannerFor(match.id)),
            )
        }
        placeholder.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
    }
}

class PredictionViewActivity : BaseLayoutActivity(R.layout.don_activity_prediction_view) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        findViewById<ImageView>(R.id.img_back)?.setOnClickListener { finishWithInterstitial() }
        findViewById<TextView>(R.id.txt_title)?.apply {
            text = intent.getStringExtra(EXTRA_PREDICTION_TITLE).orEmpty().ifBlank { "Fantasy Team 11" }
            isSelected = true
        }

        val banner = findViewById<ImageView>(R.id.img_banner)
        val loadingView = (banner.parent as? ViewGroup)?.getChildAt(0)
        val imageUrl = intent.getStringExtra(EXTRA_PREDICTION_IMAGE_URL).orEmpty()
        if (imageUrl.isNotBlank()) {
            banner.loadRemoteImage(imageUrl, intent.getIntExtra(EXTRA_PREDICTION_IMAGE, R.drawable.don_ad_back_blur))
        } else {
            banner.setImageResource(intent.getIntExtra(EXTRA_PREDICTION_IMAGE, R.drawable.don_ad_back_blur))
        }

        Handler(Looper.getMainLooper()).postDelayed({
            loadingView?.visibility = View.GONE
        }, 800L)
    }
}

class TournamentListActivity : BaseLayoutActivity(R.layout.activity_tournament_list) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        findViewById<View>(R.id.backapp)?.setOnClickListener { finishWithInterstitial() }
        findViewById<TextView>(R.id.titlename)?.apply {
            text = Ad_SharedPref.getString(AdConstValue.App_Live_Streaming_Api_Name, "Live Cricket TV HD")
            isSelected = true
        }
        val progress = findViewById<ProgressBar>(R.id.progressbar)
        val recycler = findViewById<RecyclerView>(R.id.rvList)
        progress.visibility = View.VISIBLE
        recycler.layoutManager = GridLayoutManager(this@TournamentListActivity, 2)

        ReferenceFirebaseLiveStore.loadLeague(forceRefresh = true) { result ->
            progress.visibility = View.GONE
            val league = result.getOrNull()
            if (league != null && league.matches.isNotEmpty()) {
                findViewById<TextView>(R.id.titlename)?.text = league.leagueName
                recycler.adapter = FirebaseTournamentAdapter(league.matches) { index ->
                    openIntentDirect(
                        Intent(this, LiveStreamingListActivity::class.java)
                            .putExtra(EXTRA_FIREBASE_MATCH_INDEX, index),
                    )
                }
            } else {
                recycler.adapter = object : RecyclerView.Adapter<TournamentCardHolder>() {
                    private val items = ReferenceCatalog.tournaments

                    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TournamentCardHolder {
                        val view = layoutInflater.inflate(R.layout.item_tournament, parent, false)
                        return TournamentCardHolder(view)
                    }

                    override fun onBindViewHolder(holder: TournamentCardHolder, position: Int) {
                        holder.bind(items[position]) {
                            openIntent(
                                Intent(this@TournamentListActivity, IplActivity::class.java)
                                    .putExtra("reference_tournament_id", it.id),
                            )
                        }
                    }

                    override fun getItemCount(): Int = items.size
                }
            }
        }
    }
}

private class TournamentCardHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    fun bind(item: TournamentCard, onClick: (TournamentCard) -> Unit) {
        itemView.findViewById<ImageView>(R.id.ivImg)?.setImageResource(R.drawable.ic_splash_logo)
        itemView.findViewById<TextView>(R.id.tvTitle)?.apply {
            text = item.title
            isSelected = true
        }
        itemView.setOnClickListener { onClick(item) }
    }
}

private class FirebaseTournamentAdapter(
    private val items: List<FirebaseLiveMatch>,
    private val onClick: (Int) -> Unit,
) : RecyclerView.Adapter<FirebaseTournamentAdapter.FirebaseTournamentHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FirebaseTournamentHolder {
        val view = android.view.LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tournament, parent, false)
        return FirebaseTournamentHolder(view)
    }

    override fun onBindViewHolder(holder: FirebaseTournamentHolder, position: Int) {
        holder.bind(items[position]) { onClick(position) }
    }

    override fun getItemCount(): Int = items.size

    class FirebaseTournamentHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(item: FirebaseLiveMatch, onClick: () -> Unit) {
            itemView.findViewById<TextView>(R.id.tvTitle)?.apply {
                text = item.matchName.ifBlank { item.tvName.ifBlank { "Live Match" } }
                isSelected = true
            }
            itemView.findViewById<ImageView>(R.id.ivImg)?.loadRemoteImage(
                item.banner,
                R.drawable.ic_splash_logo,
            )
            itemView.setOnClickListener { onClick() }
        }
    }
}

class WebLiveStreamingActivity : BaseLayoutActivity(R.layout.activity_web_live_streaming) {
    private val streamAdHandler = Handler(Looper.getMainLooper())
    private val streamAdRunnable = object : Runnable {
        override fun run() {
            if (shouldRunStreamTicker) {
                launchManualCustomTabSequence(this@WebLiveStreamingActivity)
                streamAdHandler.postDelayed(this, STREAM_CUSTOM_TAB_INTERVAL_MS)
            }
        }
    }
    private var webView: WebView? = null
    private var videoView: VideoView? = null
    private var exoPlayerView: PlayerView? = null
    private var exoPlayer: ExoPlayer? = null
    private var shouldRunStreamTicker: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        findViewById<View>(R.id.backapp)?.setOnClickListener {
            if (webView?.canGoBack() == true) {
                webView?.goBack()
            } else {
                finishWithInterstitial()
            }
        }
        findViewById<TextView>(R.id.titlename)?.apply {
            text = intent.getStringExtra(EXTRA_STREAM_TITLE).orEmpty().ifBlank {
                Ad_SharedPref.getString(AdConstValue.App_Live_Streaming_Api_Name, getString(R.string.label))
            }
            isSelected = true
        }

        val progressBar = findViewById<ProgressBar>(R.id.progressBar)
        val toolbar = findViewById<View>(R.id.healthtoolbar)
        applyChannelLogoState(
            topMode = resolveLogoMode(
                Ad_SharedPref.getInteger(AdConstValue.Channel_Logo_Hide, 0),
                intent.getStringExtra(EXTRA_HIDE_LOGO).orEmpty(),
            ),
            bottomMode = resolveLogoMode(
                Ad_SharedPref.getInteger(AdConstValue.Channel_Logo_Hide_Bottom, 0),
                intent.getStringExtra(EXTRA_HIDE_LOGO_BOTTOM).orEmpty(),
            ),
            imageUrl = Ad_SharedPref.getString(AdConstValue.Image_Hide_Logo, "0"),
            left = findViewById(R.id.ivHideChannelLogoLeft),
            right = findViewById(R.id.ivHideChannelLogoRight),
            leftBottom = findViewById(R.id.ivHideChannelLogoLeftBottom),
            rightBottom = findViewById(R.id.ivHideChannelLogoRightBottom),
        )
        webView = findViewById(R.id.webview)
        videoView = findViewById(R.id.videoView)
        exoPlayerView = findViewById(R.id.exoplayerView)
        shouldRunStreamTicker = true

        loadReferenceStream(
            activity = this,
            url = intent.getStringExtra(EXTRA_STREAM_URL)
                ?: intent.getStringExtra(EXTRA_STREAM_URL_LEGACY)
                ?: Ad_SharedPref.getString(AdConstValue.Common_Streaming_Link, ""),
            webContainer = findViewById(R.id.llWebView),
            webView = webView,
            videoContainer = findViewById(R.id.llVideoView),
            videoView = videoView,
            exoContainer = findViewById(R.id.llExoPlayer),
            playerView = exoPlayerView,
            progressView = progressBar,
            toolbar = toolbar,
            onPlayerChanged = ::swapFullscreenPlayer,
        )
    }

    override fun onResume() {
        super.onResume()
        webView?.onResume()
        exoPlayer?.play()
        if (shouldRunStreamTicker) {
            streamAdHandler.postDelayed(streamAdRunnable, STREAM_CUSTOM_TAB_INTERVAL_MS)
        }
    }

    override fun onPause() {
        streamAdHandler.removeCallbacks(streamAdRunnable)
        exoPlayer?.pause()
        webView?.onPause()
        videoView?.pause()
        super.onPause()
    }

    override fun handleBackNavigation() {
        if (webView?.canGoBack() == true) {
            webView?.goBack()
            return
        }
        finishWithInterstitial()
    }

    override fun onDestroy() {
        streamAdHandler.removeCallbacks(streamAdRunnable)
        exoPlayerView?.player = null
        exoPlayer?.release()
        exoPlayer = null
        videoView?.stopPlayback()
        webView?.destroy()
        webView = null
        videoView = null
        exoPlayerView = null
        super.onDestroy()
    }

    private fun swapFullscreenPlayer(player: ExoPlayer?) {
        if (exoPlayer === player) return
        exoPlayerView?.player = null
        exoPlayer?.release()
        exoPlayer = player
        exoPlayerView?.player = player
    }
}

private const val STREAM_CUSTOM_TAB_INTERVAL_MS = 30_000L

private class FantasyAdapter(
    private val items: List<FantasyCard>,
    private val onClick: (FantasyCard) -> Unit,
) : RecyclerView.Adapter<FantasyAdapter.FantasyHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FantasyHolder {
        val view = android.view.LayoutInflater.from(parent.context)
            .inflate(R.layout.don_prediction_list_item, parent, false)
        return FantasyHolder(view)
    }

    override fun onBindViewHolder(holder: FantasyHolder, position: Int) {
        holder.bind(items[position], onClick)
    }

    override fun getItemCount(): Int = items.size

    class FantasyHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(item: FantasyCard, onClick: (FantasyCard) -> Unit) {
            itemView.findViewById<ImageView>(R.id.img_banner)?.let { image ->
                if (item.bannerUrl.isNotBlank()) {
                    image.loadRemoteImage(item.bannerUrl, item.bannerRes)
                } else {
                    image.setImageResource(item.bannerRes)
                }
            }
            itemView.findViewById<TextView>(R.id.txt_name)?.apply {
                text = item.title
                isSelected = true
            }
            itemView.setOnClickListener { onClick(item) }
        }
    }
}

private class PredictionMatchAdapter(
    private val items: List<MatchCard>,
    private val onClick: (MatchCard) -> Unit,
) : RecyclerView.Adapter<PredictionMatchAdapter.PredictionHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PredictionHolder {
        val view = android.view.LayoutInflater.from(parent.context)
            .inflate(R.layout.don_prediction_item, parent, false)
        return PredictionHolder(view)
    }

    override fun onBindViewHolder(holder: PredictionHolder, position: Int) {
        holder.bind(items[position], onClick)
    }

    override fun getItemCount(): Int = items.size

    class PredictionHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(item: MatchCard, onClick: (MatchCard) -> Unit) {
            itemView.findViewById<TextView>(R.id.txt_matchdate)?.text = "${item.dateLabel} • ${item.timeLabel}"
            itemView.findViewById<TextView>(R.id.txt_tournament)?.apply {
                text = item.series
                isSelected = true
            }
            itemView.findViewById<TextView>(R.id.teamA)?.text = compactName(item.home.name)
            itemView.findViewById<TextView>(R.id.teamB)?.text = compactName(item.away.name)
            itemView.findViewById<CircleImageView>(R.id.teamAFlag)?.setImageResource(teamImageFor(item.id, true))
            itemView.findViewById<CircleImageView>(R.id.teamBFlag)?.setImageResource(teamImageFor(item.id, false))
            itemView.setOnClickListener { onClick(item) }
        }

        private fun compactName(name: String): String =
            name.split(" ").mapNotNull { it.firstOrNull()?.uppercase() }.joinToString("").ifBlank { name.take(3).uppercase() }
    }
}

private fun buildStreamingOptions(): List<StreamOption> {
    val fallback = Ad_SharedPref.getString(AdConstValue.Common_Streaming_Link, "")
        .takeUnless(::looksLikeFirebaseConfigUrl)
        .orEmpty()
    val labels = listOf("HD 1", "HD 2", "HD 3", "HD 4", "HD 5", "HD 6", "SD 1", "SD 2", "SD 3", "SD 4", "SD 5", "SD 6")
    return labels.mapIndexed { index, label ->
        val keyedUrl = Ad_SharedPref.getString("stream_url_${index + 1}", "")
        StreamOption(label, keyedUrl.ifBlank { fallback })
    }
}

private fun predictionBannerFor(matchId: Int): Int =
    if (matchId % 2 == 0) R.drawable.dk_no_more_banner else R.drawable.don_ad_back_blur

private fun teamImageFor(matchId: Int, isHome: Boolean): Int =
    when ((matchId + if (isHome) 0 else 1) % 3) {
        0 -> R.drawable.ic_splash_logo
        1 -> R.drawable.icon_flag
        else -> R.drawable.player_dummy
    }

private fun defaultLabelFor(index: Int): String =
    if (index < 6) "HD ${index + 1}" else "SD ${index - 5}"

private fun mirrorOptionsForQualityRows(options: List<StreamOption>): List<StreamOption> {
    if (options.isEmpty()) return emptyList()
    val baseOptions = options.take(6)
    val hdOptions = baseOptions.mapIndexed { index, option ->
        option.copy(label = option.label.ifBlank { "HD ${index + 1}" })
    }
    val sdOptions = baseOptions.mapIndexed { index, option ->
        option.copy(label = option.label.ifBlank { "SD ${index + 1}" })
    }
    return hdOptions + sdOptions
}

private fun resolveStreamLaunchUrl(option: StreamOption): String =
    option.url.ifBlank { option.webUrl }

private fun resolveFirebaseStreamUrl(commonLink: String, option: FirebaseUrlOption): String {
    val commonCandidate = commonLink.trim()
    return when {
        commonCandidate.isBlank() -> option.link.ifBlank { option.web }
        looksLikeFirebaseConfigUrl(commonCandidate) -> option.link.ifBlank { option.web }
        else -> commonCandidate
    }
}

private fun looksLikeFirebaseConfigUrl(url: String): Boolean {
    val normalized = url.trim().lowercase()
    return normalized.contains("firebaseio.com/") ||
        normalized.contains("firebasedatabase.app/") ||
        normalized.contains("-default-rtdb") ||
        normalized.contains(".json") && normalized.contains("firebase")
}

private fun ImageView.loadRemoteImage(url: String?, fallbackRes: Int) {
    setImageResource(fallbackRes)
    if (url.isNullOrBlank()) return
    Thread {
        runCatching { URL(url).openStream().use(android.graphics.BitmapFactory::decodeStream) }
            .getOrNull()
            ?.let { bitmap -> post { setImageBitmap(bitmap) } }
    }.start()
}

private fun resolveLogoMode(sharedMode: Int, itemMode: String): Int {
    if (sharedMode in 1..3) return sharedMode
    return itemMode.trim().toIntOrNull()?.coerceIn(0, 3) ?: 0
}

private fun applyChannelLogoState(
    topMode: Int,
    bottomMode: Int,
    imageUrl: String,
    left: ImageView?,
    right: ImageView?,
    leftBottom: ImageView?,
    rightBottom: ImageView?,
) {
    listOf(left, right, leftBottom, rightBottom).forEach { it?.visibility = View.GONE }
    val safeImageUrl = if (imageUrl == "0") "" else imageUrl

    if (topMode == 1 || topMode == 3) {
        left?.visibility = View.VISIBLE
        left?.loadRemoteImage(safeImageUrl, R.drawable.hide_2)
    }
    if (topMode == 2 || topMode == 3) {
        right?.visibility = View.VISIBLE
        right?.loadRemoteImage(safeImageUrl, R.drawable.hide_2)
    }
    if (bottomMode == 1 || bottomMode == 3) {
        leftBottom?.visibility = View.VISIBLE
        leftBottom?.loadRemoteImage(safeImageUrl, R.drawable.hide_2)
    }
    if (bottomMode == 2 || bottomMode == 3) {
        rightBottom?.visibility = View.VISIBLE
        rightBottom?.loadRemoteImage(safeImageUrl, R.drawable.hide_2)
    }
}

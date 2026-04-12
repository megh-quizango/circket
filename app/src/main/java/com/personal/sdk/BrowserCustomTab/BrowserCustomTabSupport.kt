package com.personal.sdk.BrowserCustomTab

import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.ActivityInfo
import android.content.pm.PackageManager
import android.content.res.ColorStateList
import android.graphics.BitmapFactory
import android.graphics.Color
import android.graphics.PorterDuff
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.CountDownTimer
import android.view.View
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.browser.customtabs.CustomTabsIntent
import androidx.cardview.widget.CardView
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.R
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.core.consumeManualCustomTabNavigation
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.core.launchManualCustomTabSequence
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.web.ReferenceWebChromeClient
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.web.prepareReferenceWebView
import com.personal.sdk.AdConstValue
import com.personal.sdk.Ad_SharedPref
import com.personal.sdk.BaseSplashActivity
import com.personal.sdk.FlowManage
import com.personal.sdk.MyCallback
import com.personal.sdk.MyFileApp
import com.personal.sdk.c0
import com.personal.sdk.getDataListner
import java.io.Serializable
import java.net.URL

data class CustomViewModel(
    var c_id: Int = 0,
    var c_name: String = "",
    var c_url: String = "",
    var app_logo: String = "",
    var banner_native_image: String = "",
    var interstitial_image: String = "",
    var native_image: String = "",
    var small_native_image: String = "",
    var appopen_image: String = "",
) : Serializable

private fun parseHexColor(value: String, fallback: String): Int =
    runCatching { Color.parseColor("#${value.ifBlank { fallback }}") }.getOrElse { Color.parseColor("#$fallback") }

private fun ImageView.loadRemoteImage(url: String?) {
    if (url.isNullOrBlank()) return
    Thread {
        runCatching { URL(url).openStream().use(BitmapFactory::decodeStream) }
            .getOrNull()
            ?.let { bitmap -> post { setImageBitmap(bitmap) } }
    }.start()
}

private fun Context.resolveCustomTabsPackage(): String? {
    val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))
    val resolveInfos = packageManager.queryIntentActivities(
        browserIntent,
        PackageManager.MATCH_DEFAULT_ONLY,
    )
    val packages = resolveInfos.map { it.activityInfo.packageName }.distinct()
    return packages.firstOrNull { it == "com.android.chrome" }
        ?: packages.firstOrNull { packageName ->
            packageManager.resolveService(
                Intent("android.support.customtabs.action.CustomTabsService").setPackage(packageName),
                0,
            ) != null
        }
}

class WebViewCustomAdActivity : AppCompatActivity() {
    private var browseUrl: String = ""
    private var isCountDown = false
    private var isCountDownFinish = false
    private var isMoveToNext = false

    private lateinit var imgClose: LinearLayout
    private lateinit var webView: WebView
    private lateinit var textViewTimer: TextView
    private lateinit var ivClose: ImageView
    private lateinit var llClose: LinearLayout
    private lateinit var rlClose: RelativeLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestWindowFeature(1)
        window.setFlags(1024, 1024)
        if (Build.VERSION.SDK_INT < 26) {
            requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        }
        setContentView(R.layout.activity_web_view_custom_ad)
        initView()
    }

    private fun initView() {
        imgClose = findViewById(R.id.ImgClose)
        webView = findViewById(R.id.webView)
        textViewTimer = findViewById(R.id.textViewTimer)
        ivClose = findViewById(R.id.ivClose)
        llClose = findViewById(R.id.llClose)
        rlClose = findViewById(R.id.rlClose)

        val bgColor = parseHexColor(
            Ad_SharedPref.getString(AdConstValue.Qureca_Background_Color, "FFFFFF"),
            "FFFFFF",
        )
        val textColor = parseHexColor(
            Ad_SharedPref.getString(AdConstValue.Qureca_Text_Color, "000000"),
            "000000",
        )

        findViewById<TextView>(R.id.tvAd).apply {
            backgroundTintList = ColorStateList.valueOf(bgColor)
            setTextColor(textColor)
        }
        findViewById<CardView>(R.id.Card1).setCardBackgroundColor(bgColor)
        textViewTimer.setTextColor(textColor)
        findViewById<TextView>(R.id.tvSkip).setTextColor(textColor)
        ivClose.setColorFilter(textColor, PorterDuff.Mode.SRC_IN)

        if (Ad_SharedPref.getInteger(AdConstValue.Qureca_Countdown, 0) != 0) {
            rlClose.visibility = View.VISIBLE
            llClose.visibility = View.GONE
        } else {
            rlClose.visibility = View.GONE
            llClose.visibility = View.VISIBLE
        }

        browseUrl = intent.extras?.getString("browseUrl").orEmpty()
        if (browseUrl.isBlank()) {
            CustomIntViewActivity.isCountDownTime = 0
            isMoveToNext = true
            isCountDownFinish = true
            closeAd()
            return
        }

        val pageShowCount = Ad_SharedPref.getInteger(AdConstValue.Qureca_PageShowCount, 0)
        if (pageShowCount == 0 || pageShowCount == CustomIntViewActivity.isCountDownTime) {
            CustomIntViewActivity.isCountDownTime = 0
            isMoveToNext = true
        } else {
            CustomIntViewActivity.isCountDownTime += 1
            isMoveToNext = false
        }

        prepareReferenceWebView(this, webView)
        webView.webChromeClient = object : ReferenceWebChromeClient(this, webView, null, null) {
            override fun onProgressChanged(view: WebView?, newProgress: Int) {
                super.onProgressChanged(view, newProgress)
                if (newProgress == 100) {
                    FlowManage.isDismissInterstitialAdDialog(this@WebViewCustomAdActivity)
                    imgClose.visibility = View.VISIBLE
                    startCountdown()
                } else {
                    imgClose.visibility = View.INVISIBLE
                    FlowManage.isShowingInterstitialAdDialog(this@WebViewCustomAdActivity)
                }
            }
        }
        webView.loadUrl(browseUrl)
        imgClose.setOnClickListener { closeAd() }
    }

    private fun startCountdown() {
        val countdown = Ad_SharedPref.getInteger(AdConstValue.Qureca_Countdown, 0)
        if (isCountDown || isCountDownFinish || countdown == 0) return

        ivClose.visibility = View.GONE
        textViewTimer.visibility = View.VISIBLE
        rlClose.visibility = View.VISIBLE
        llClose.visibility = View.GONE

        object : CountDownTimer(countdown * 1000L, 1000L) {
            override fun onTick(millisUntilFinished: Long) {
                isCountDown = true
                isCountDownFinish = false
                textViewTimer.text = (millisUntilFinished / 1000L).toString()
            }

            override fun onFinish() {
                isCountDown = false
                isCountDownFinish = true
                ivClose.visibility = View.VISIBLE
                textViewTimer.visibility = View.GONE
                rlClose.visibility = View.GONE
                llClose.visibility = View.VISIBLE
            }
        }.start()
    }

    private fun closeAd() {
        if (!isCountDownFinish && Ad_SharedPref.getInteger(AdConstValue.Qureca_Countdown, 0) != 0) return

        if (isMoveToNext) {
            CustomIntViewActivity.isCountDownTime = 0
            isMoveToNext = false
            MyFileApp.isInterstitialAdsShowing = false
            MyFileApp.isSplashAppOpenIsShowing = false
            MyFileApp.visibleCustomView = false
            FlowManage.myCallback1?.callbackCall()?.also { FlowManage.myCallback1 = null }
            BaseSplashActivity.mmyCallback1?.onSuccess()?.callbackCall()
            BaseSplashActivity.mmyCallback1 = null
        } else {
            val next = FlowManage.getMyCustomView()
            val intent = Intent(this, WebViewCustomAdActivity::class.java).putExtra(
                "browseUrl",
                next?.c_url ?: browseUrl,
            )
            startActivity(intent)
        }
        finish()
    }

    override fun onBackPressed() = closeAd()

    override fun onDestroy() {
        super.onDestroy()
        MyFileApp.isInterstitialAdsShowing = false
    }
}

class CustomTabActivity : Activity() {
    companion object {
        const val REFRESH_ACTION: String = "CustomTabActivity.action_refresh"
        const val EXTRA_NEXT_INTENT: String = "CustomTabActivity.extra_next_intent"
        const val EXTRA_MANUAL_TRANSITION: String = "CustomTabActivity.extra_manual_transition"
    }

    private var shouldCloseCustomTab = true
    private var browseUrl: String = "https://games.punogames.com/"
    private var isMoveToNext = false
    private var redirectReceiver: BroadcastReceiver? = null
    private var nextIntent: Intent? = null
    private var isManualTransition: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        runCatching {
            browseUrl = intent.extras?.getString("browseUrl").orEmpty()
            @Suppress("DEPRECATION")
            nextIntent = intent.extras?.getParcelable(EXTRA_NEXT_INTENT)
            isManualTransition = intent?.getBooleanExtra(EXTRA_MANUAL_TRANSITION, false) == true
            if (browseUrl.isBlank()) {
                finish()
                return
            }
            if (intent?.action == RedirectActivity.CUSTOM_TAB_REDIRECT_ACTION) {
                finish()
                return
            }

            if (isManualTransition && nextIntent != null) {
                isMoveToNext = true
            } else {
                val pageShowCount = Ad_SharedPref.getInteger(AdConstValue.Qureca_PageShowCount, 0)
                if (pageShowCount == 0 || pageShowCount == CustomIntViewActivity.isCountDownTime) {
                    CustomIntViewActivity.isCountDownTime = 0
                    isMoveToNext = true
                } else {
                    CustomIntViewActivity.isCountDownTime += 1
                    isMoveToNext = false
                }
            }

            redirectReceiver = object : BroadcastReceiver() {
                override fun onReceive(context: Context?, intent: Intent?) {
                    startActivity(
                        Intent(this@CustomTabActivity, CustomTabActivity::class.java)
                            .setAction(REFRESH_ACTION)
                            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP),
                    )
                }
            }
            LocalBroadcastManager.getInstance(this).registerReceiver(
                redirectReceiver!!,
                IntentFilter(RedirectActivity.CUSTOM_TAB_REDIRECT_ACTION),
            )

            shouldCloseCustomTab = false
            if (savedInstanceState == null) {
                openInCustomTab()
            }
        }
    }

    private fun openInCustomTab() {
        MyFileApp.suppressNextResumeAppOpen()
        val toolbarColor = parseHexColor(
            Ad_SharedPref.getString(AdConstValue.Qureca_Toolbar_Color, "FFFFFF"),
            "FFFFFF",
        )
        val customTabsIntent = CustomTabsIntent.Builder()
            .setShowTitle(true)
            .setToolbarColor(toolbarColor)
            .setUrlBarHidingEnabled(true)
            .setStartAnimations(this, R.anim.fade_in, R.anim.fade_out)
            .setExitAnimations(this, R.anim.fade_in, R.anim.fade_out)
            .build()
        customTabsIntent.intent.`package` = resolveCustomTabsPackage()
        customTabsIntent.intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        runCatching {
            customTabsIntent.launchUrl(this, Uri.parse(browseUrl))
        }.getOrElse {
            MyFileApp.suppressNextResumeAppOpen()
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(browseUrl)))
        }
    }

    private fun unregisterAndFinish() {
        runCatching {
            redirectReceiver?.let { LocalBroadcastManager.getInstance(this).unregisterReceiver(it) }
        }

        if (isManualTransition && nextIntent != null) {
            MyFileApp.isInterstitialAdsShowing = false
            MyFileApp.isSplashAppOpenIsShowing = false
            MyFileApp.visibleCustomView = false
            startActivity(nextIntent)
            finish()
            return
        }

        if (isMoveToNext) {
            CustomIntViewActivity.isCountDownTime = 0
            isMoveToNext = false
            MyFileApp.isInterstitialAdsShowing = false
            MyFileApp.isSplashAppOpenIsShowing = false
            MyFileApp.visibleCustomView = false
            FlowManage.myCallback1?.callbackCall()
            FlowManage.myCallback1 = null
            BaseSplashActivity.mmyCallback1?.onSuccess()?.callbackCall()
            BaseSplashActivity.mmyCallback1 = null
        } else {
            val next = FlowManage.getMyCustomView()
            startActivity(
                Intent(this, CustomTabActivity::class.java)
                    .putExtra("browseUrl", next?.c_url ?: browseUrl),
            )
        }
        finish()
    }

    override fun onNewIntent(intent: Intent?) {
        super.onNewIntent(intent)
        val action = intent?.action.orEmpty()
        if (action == REFRESH_ACTION || action == RedirectActivity.CUSTOM_TAB_REDIRECT_ACTION) {
            LocalBroadcastManager.getInstance(this).sendBroadcast(Intent(RedirectActivity.DESTROY_ACTION))
            unregisterAndFinish()
        }
    }

    override fun onResume() {
        super.onResume()
        if (shouldCloseCustomTab) {
            unregisterAndFinish()
        } else {
            shouldCloseCustomTab = true
        }
    }

}

class RedirectActivity : Activity() {
    companion object {
        const val CUSTOM_TAB_REDIRECT_ACTION: String = "RedirectActivity.action_customTabRedirect"
        const val DESTROY_ACTION: String = "RedirectActivity.action_destroy"
        private const val CUSTOM_TAB_REDIRECT_REQUEST_CODE = 2
    }

    private var closeReceiver: BroadcastReceiver? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        runCatching {
            startActivityForResult(
                Intent(this, CustomTabActivity::class.java)
                    .setAction(CUSTOM_TAB_REDIRECT_ACTION)
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP),
                CUSTOM_TAB_REDIRECT_REQUEST_CODE,
            )
        }
    }

    @Deprecated("Legacy API parity")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode != 0) return
        LocalBroadcastManager.getInstance(this).sendBroadcast(Intent(CUSTOM_TAB_REDIRECT_ACTION))
        closeReceiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context?, intent: Intent?) {
                finish()
            }
        }
        LocalBroadcastManager.getInstance(this).registerReceiver(
            closeReceiver!!,
            IntentFilter(DESTROY_ACTION),
        )
    }

    override fun onDestroy() {
        closeReceiver?.let { LocalBroadcastManager.getInstance(this).unregisterReceiver(it) }
        super.onDestroy()
    }
}

class CustomIntViewActivity : AppCompatActivity() {
    companion object {
        @JvmField var customViewModel: CustomViewModel? = null
        @JvmField var isCountDownTime: Int = 0
        @JvmField var myCallback: MyCallback? = null
        @JvmField var myCallback1: getDataListner? = null

        @JvmStatic
        fun closeAd(activity: Activity) {
            MyFileApp.isInterstitialAdsShowing = false
            MyFileApp.visibleCustomView = false
            myCallback?.callbackCall()
            myCallback = null
            myCallback1?.onSuccess()?.callbackCall()
            myCallback1 = null
            activity.finish()
        }

        @JvmStatic
        fun newIntent(activity: Activity, callback: MyCallback, model: CustomViewModel) {
            customViewModel = model
            myCallback = callback
            MyFileApp.visibleCustomView = true
            launchNext(activity, AdConstValue.Qureca_Inter_Redirect)
        }

        @JvmStatic
        fun newIntent(activity: Activity, callback: getDataListner, model: CustomViewModel) {
            customViewModel = model
            myCallback1 = callback
            MyFileApp.visibleCustomView = true
            launchNext(activity, AdConstValue.Qureca_Inter_Redirect)
        }

        private fun launchNext(activity: Activity, redirectKey: String) {
            val shouldRedirect = Ad_SharedPref.getInteger(redirectKey, 0) == 1
            val webRedirect = Ad_SharedPref.getInteger(AdConstValue.Qureca_WebView_Redirect, 0) == 1
            val url = customViewModel?.c_url.orEmpty()
            when {
                shouldRedirect && webRedirect ->
                    activity.startActivity(Intent(activity, WebViewCustomAdActivity::class.java).putExtra("browseUrl", url))
                shouldRedirect ->
                    activity.startActivity(Intent(activity, CustomTabActivity::class.java).putExtra("browseUrl", url))
                else ->
                    activity.startActivity(Intent(activity, CustomIntViewActivity::class.java))
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestWindowFeature(1)
        window.setFlags(1024, 1024)
        if (Build.VERSION.SDK_INT < 26) {
            requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        }
        setContentView(R.layout.ad_custom_inter)

        val model = customViewModel
        val background = findViewById<RelativeLayout>(R.id.int_bg)
        val image = findViewById<ImageView>(R.id.intImage)
        val close = findViewById<LinearLayout>(R.id.ImgClose)
        image.loadRemoteImage(model?.interstitial_image)
        background.setOnClickListener {
            // Banner click should not trigger any custom chrome tab.
            closeAd(this)
        }
        close.setOnClickListener { closeAd(this) }
    }

    override fun onResume() {
        super.onResume()
        consumeManualCustomTabNavigation(this)
    }

    private fun launchUrl(url: String) {
        val webRedirect = Ad_SharedPref.getInteger(AdConstValue.Qureca_WebView_Redirect, 0) == 1
        startActivity(
            Intent(
                this,
                if (webRedirect) WebViewCustomAdActivity::class.java else CustomTabActivity::class.java,
            ).putExtra("browseUrl", url),
        )
        finish()
    }

    override fun onBackPressed() = closeAd(this)
}

class CustomAppOpenViewActivity : AppCompatActivity() {
    companion object {
        @JvmField var customViewModel: CustomViewModel? = null
        @JvmField var myCallback: MyCallback? = null
        @JvmField var resentAdShowing: Int = 0

        @JvmStatic
        fun newIntent(activity: Activity, model: CustomViewModel, resentAdShowing: Int) {
            customViewModel = model
            this.resentAdShowing = resentAdShowing
            myCallback = null
            MyFileApp.isSplashAppOpenIsShowing = true
            MyFileApp.visibleCustomView = true
            activity.startActivity(
                Intent(activity, CustomAppOpenViewActivity::class.java)
                    .putExtra("ResentAdShowing", resentAdShowing),
            )
        }

        @JvmStatic
        fun newIntent(activity: Activity, callback: MyCallback, model: CustomViewModel) {
            customViewModel = model
            myCallback = callback
            MyFileApp.isSplashAppOpenIsShowing = true
            MyFileApp.visibleCustomView = true
            val shouldRedirect = Ad_SharedPref.getInteger(AdConstValue.Qureca_AppOpen_Redirect, 0) == 1
            val webRedirect = Ad_SharedPref.getInteger(AdConstValue.Qureca_WebView_Redirect, 0) == 1
            val url = model.c_url
            when {
                shouldRedirect && webRedirect ->
                    activity.startActivity(Intent(activity, WebViewCustomAdActivity::class.java).putExtra("browseUrl", url))
                shouldRedirect ->
                    activity.startActivity(Intent(activity, CustomTabActivity::class.java).putExtra("browseUrl", url))
                else ->
                    activity.startActivity(Intent(activity, CustomAppOpenViewActivity::class.java))
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        resentAdShowing = intent?.getIntExtra("ResentAdShowing", resentAdShowing) ?: resentAdShowing
        setContentView(R.layout.ad_custom_appopen)
        val model = customViewModel
        findViewById<ImageView>(R.id.appOpenImg).loadRemoteImage(model?.appopen_image)
        findViewById<ImageView>(R.id.iv_myapp_logo).apply {
            loadRemoteImage(model?.app_logo)
            FlowManage.startCoinAxisAnimation(this)
        }
        findViewById<TextView>(R.id.txt_myapp_name).text = model?.c_name.orEmpty()
        findViewById<View>(R.id.ll_continue_app).setOnClickListener { closeAd() }
        val bannerClickListener = View.OnClickListener {
            launchManualCustomTabSequence(this) {
                closeAd()
            }
        }
        findViewById<View>(R.id.appOpenImg).setOnClickListener(bannerClickListener)
        findViewById<View>(R.id.appOpenBannerContainer).setOnClickListener(bannerClickListener)
    }

    override fun onResume() {
        super.onResume()
        consumeManualCustomTabNavigation(this)
    }

    private fun closeAd() {
        MyFileApp.isSplashAppOpenIsShowing = false
        MyFileApp.visibleCustomView = false
        resentAdShowing = 0
        myCallback?.callbackCall()
        myCallback = null
        finish()
    }

    override fun onBackPressed() = closeAd()
}

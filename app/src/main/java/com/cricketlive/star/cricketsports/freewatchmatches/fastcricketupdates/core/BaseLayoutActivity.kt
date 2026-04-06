package com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.core

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.annotation.LayoutRes
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.browser.customtabs.CustomTabsIntent
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.R
import com.personal.sdk.AdConstValue
import com.personal.sdk.Ad_SharedPref
import com.personal.sdk.FlowManage
import com.personal.sdk.MyFileApp
import com.personal.sdk.ReferenceCustomTabDbConfig

private data class PendingManualTransition(
    val sourceToken: Int,
    val nextIntent: Intent,
    val finishCurrent: Boolean,
    val transitionUrls: List<String>,
    val currentUrlIndex: Int = 0,
    val onComplete: (() -> Unit)? = null,
)

private object ManualCustomTabNavigator {
    private var pendingTransition: PendingManualTransition? = null

    fun launch(activity: Activity, nextIntent: Intent, finishCurrent: Boolean) {
        pendingTransition = PendingManualTransition(
            sourceToken = System.identityHashCode(activity),
            nextIntent = nextIntent,
            finishCurrent = finishCurrent,
            transitionUrls = ReferenceCustomTabDbConfig.getManualTransitionUrls(activity),
        )
        openCurrentUrl(activity)
    }

    fun launchSequence(activity: Activity, onComplete: (() -> Unit)? = null) {
        pendingTransition = PendingManualTransition(
            sourceToken = System.identityHashCode(activity),
            nextIntent = Intent(),
            finishCurrent = false,
            transitionUrls = ReferenceCustomTabDbConfig.getManualTransitionUrls(activity),
            onComplete = onComplete,
        )
        openCurrentUrl(activity)
    }

    fun consume(activity: Activity) {
        val transition = pendingTransition ?: return
        if (transition.sourceToken != System.identityHashCode(activity)) return
        if (transition.transitionUrls.isEmpty()) {
            completeTransition(activity, transition)
            return
        }
        if (transition.currentUrlIndex < transition.transitionUrls.lastIndex) {
            pendingTransition = transition.copy(currentUrlIndex = transition.currentUrlIndex + 1)
            openCurrentUrl(activity)
            return
        }

        completeTransition(activity, transition)
    }

    private fun openCurrentUrl(activity: Activity) {
        val transition = pendingTransition ?: return
        if (transition.transitionUrls.isEmpty()) {
            completeTransition(activity, transition)
            return
        }
        val browseUrl = transition.transitionUrls.getOrElse(transition.currentUrlIndex) { transition.transitionUrls.last() }
        val toolbarColor = runCatching {
            android.graphics.Color.parseColor("#${Ad_SharedPref.getString(AdConstValue.Qureca_Toolbar_Color, "FFFFFF")}")
        }.getOrDefault(android.graphics.Color.WHITE)
        val customTabsIntent = CustomTabsIntent.Builder()
            .setShowTitle(true)
            .setToolbarColor(toolbarColor)
            .setUrlBarHidingEnabled(true)
            .setStartAnimations(activity, R.anim.fade_in, R.anim.fade_out)
            .setExitAnimations(activity, R.anim.fade_in, R.anim.fade_out)
            .build()
        customTabsIntent.intent.`package` = activity.resolveCustomTabsPackage()

        runCatching {
            MyFileApp.suppressNextResumeAppOpen()
            customTabsIntent.launchUrl(activity, Uri.parse(browseUrl))
        }.recoverCatching {
            MyFileApp.suppressNextResumeAppOpen()
            activity.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(browseUrl)))
        }.onFailure {
            consume(activity)
        }
    }

    private fun completeTransition(activity: Activity, transition: PendingManualTransition) {
        pendingTransition = null
        if (transition.nextIntent.component != null || transition.nextIntent.action != null || transition.nextIntent.data != null) {
            activity.startActivity(transition.nextIntent)
        }
        transition.onComplete?.invoke()
        if (transition.finishCurrent) activity.finish()
    }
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

internal fun launchWithManualCustomTab(activity: Activity, nextIntent: Intent, finishCurrent: Boolean = false) {
    ManualCustomTabNavigator.launch(activity, nextIntent, finishCurrent)
}

internal fun launchManualCustomTabSequence(activity: Activity, onComplete: (() -> Unit)? = null) {
    ManualCustomTabNavigator.launchSequence(activity, onComplete)
}

internal fun consumeManualCustomTabNavigation(activity: Activity) {
    ManualCustomTabNavigator.consume(activity)
}

internal fun navigateBackWithInterstitial(activity: Activity, onComplete: (() -> Unit)? = null) {
    FlowManage.showInterstitialBackView(activity) {
        launchManualCustomTabSequence(activity) {
            onComplete?.invoke()
            if (!activity.isFinishing && !activity.isDestroyed) {
                activity.finish()
            }
        }
    }
}

abstract class BaseLayoutActivity(
    @LayoutRes private val layoutResId: Int,
) : AppCompatActivity() {
    private val backPressedCallback = object : OnBackPressedCallback(true) {
        override fun handleOnBackPressed() {
            handleBackNavigation()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(layoutResId)
        bindReferenceAdContainers()
        onBackPressedDispatcher.addCallback(this, backPressedCallback)
    }

    override fun onResume() {
        super.onResume()
        consumeManualCustomTabNavigation(this)
    }

    protected inline fun <reified T> openScreen(finishCurrent: Boolean = false) {
        openIntent(Intent(this, T::class.java), finishCurrent)
    }

    protected inline fun <reified T> openScreenDirect(finishCurrent: Boolean = false) {
        startActivity(Intent(this, T::class.java))
        if (finishCurrent) finish()
    }

    protected fun openIntent(intent: Intent, finishCurrent: Boolean = false) {
        launchWithManualCustomTab(this, intent, finishCurrent)
    }

    protected fun openIntentDirect(intent: Intent, finishCurrent: Boolean = false) {
        startActivity(intent)
        if (finishCurrent) finish()
    }

    protected open fun handleBackNavigation() {
        finishWithInterstitial()
    }

    protected fun finishWithInterstitial() {
        navigateBackWithInterstitial(this)
    }

    protected fun bindReferenceAnimationAd() {
        FlowManage.showAnimationAd(
            container = findViewById(R.id.llAnimationAd),
            imageView = findViewById(R.id.ivAnimationAd),
        )
    }

    private fun bindReferenceAdContainers() {
        findViewById<View?>(R.id.llBannerAd)?.let { FlowManage.showBannerAds(this, it) }
        FlowManage.showNativeView(
            activity = this,
            container = findViewById(R.id.native_container),
            placeholder = findViewById(R.id.native_space_img),
            shouldShow = true,
            nativeType = FlowManage.NATIVE_MEDIUM,
        )
    }

    protected fun openPlayStore() {
        val packageName = applicationContext.packageName
        val marketIntent = Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=$packageName"))
        val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=$packageName"))
        try {
            startActivity(marketIntent)
        } catch (_: ActivityNotFoundException) {
            startActivity(webIntent)
        }
    }

    protected fun shareApp() {
        val packageName = applicationContext.packageName
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(
                Intent.EXTRA_TEXT,
                "Check out this awesome app: https://play.google.com/store/apps/details?id=$packageName",
            )
        }
        startActivity(Intent.createChooser(shareIntent, null))
    }
}

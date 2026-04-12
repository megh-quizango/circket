package com.personal.sdk

import android.app.Activity
import android.app.Application
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleObserver
import androidx.lifecycle.OnLifecycleEvent
import androidx.lifecycle.ProcessLifecycleOwner
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.crashlytics.FirebaseCrashlytics
import com.google.android.gms.ads.MobileAds
import com.onesignal.OneSignal
import com.onesignal.debug.LogLevel
import com.personal.sdk.BrowserCustomTab.CustomAppOpenViewActivity
import com.personal.sdk.BrowserCustomTab.CustomViewModel

object AdConstValue {
    const val isAdmobType = "isAdmobType"
    const val AdMob_AppOpen = "AdMob_AppOpen"
    const val AdMob_AppOpen1 = "AdMob_AppOpen1"
    const val IsAppPurchase = "is_app_purchase"
    const val InApp_Purchase_AdsShow_Status = "in_app_purchase_ads_show_status"
    const val app_adShowStatus = "app_ad_show_status"
    const val AnimationAdStatus = "AnimationAdStatus"
    const val App_MyAppCustAdStatus = "App_MyAppCustAdStatus"
    const val InApp_Purchase_Status = "in_app_purchase_status"
    const val App_Screen = "App_Screen"
    const val Exit_Dialog_Ads_Status = "Exit_Dialog_Ads_Status"
    const val Extra_Screen_Status = "Extra_Screen_Status"
    const val isCheckPrivacy = "isCheckPrivacy"
    const val Back_Inter_Status = "Back_Inter_Status"
    const val BackClick = "BackClick"
    const val BackTimer = "BackTimer"
    const val Forward_Inter_Status = "Forward_Inter_Status"
    const val ForwardClick = "ForwardClick"
    const val ForwardTimer = "ForwardTimer"
    const val App_CustomAdBackClick = "App_CustomAdBackClick"
    const val App_CustomAdFrontClick = "App_CustomAdFrontClick"
    const val App_Live_Streaming_Status = "App_Live_Streaming_Status"
    const val App_Fantasy_Screen = "App_Fantasy_Screen"
    const val App_Live_Streaming_Api = "App_Live_Streaming_Api"
    const val App_Live_Streaming_Api_Name = "App_Live_Streaming_Api_Name"
    const val Common_Streaming_Link = "Common_Streaming_Link"
    const val Image_Hide_Logo = "Image_Hide_Logo"
    const val App_Streaming_Player_Status = "App_Streaming_Player_Status"
    const val App_Direct_TV_Mode = "App_Direct_TV_Mode"
    const val Ads_CountDown = "Ads_CountDown"
    const val Channel_Logo_Hide = "Channel_Logo_Hide"
    const val Channel_Logo_Hide_Bottom = "Channel_Logo_Hide_Bottom"
    const val App_Not_Streaming_Status = "App_Not_Streaming_Status"
    const val Cricket_Players = "Cricket_Players"
    const val Cricket_Tournament = "Cricket_Tournament"
    const val PrivacyPolicy_URL = "PrivacyPolicy_URL"
    const val App_CustomAdStatus = "App_CustomAdStatus"
    const val App_CustomAppOpenStatus = "App_CustomAppOpenStatus"
    const val App_CustomInterstitialStatus = "App_CustomInterstitialStatus"
    const val App_CustomNativeBannerStatus = "App_CustomNativeBannerStatus"
    const val App_LaunchScreen = "App_LaunchScreen"
    const val AppOpen_Splash_Setting = "AppOpen_Splash_Setting"
    const val AppOpen_Status = "AppOpen_Status"
    const val app_adLiveMode = "app_adLiveMode"
    const val Banner_Status = "Banner_Status"
    const val Native_Status = "Native_Status"
    const val Native_Banner_OnCreate_Resume_Status = "Native_Banner_OnCreate_Resume_Status"
    const val Native_Button_Status = "Native_Button_Status"
    const val Qureca_Background_Color = "Qureca_Background_Color"
    const val Qureca_Text_Color = "Qureca_Text_Color"
    const val Qureca_Toolbar_Color = "Qureca_Toolbar_Color"
    const val Qureca_Countdown = "Qureca_Countdown"
    const val Qureca_PageShowCount = "Qureca_PageShowCount"
    const val Qureca_Inter_Redirect = "Qureca_Inter_Redirect"
    const val Qureca_AppOpen_Redirect = "Qureca_AppOpen_Redirect"
    const val Qureca_Link_Showing = "Qureca_Link_Showing"
    const val Qureca_WebView_Redirect = "Qureca_WebView_Redirect"
    const val Redirect_Skip = "Redirect_Skip"
    const val Start_Screen_Status = "Start_Screen_Status"
    const val App_Fantasy_Base_Url = "App_Fantasy_Base_Url"
    const val RatingDialog_Count = "RatingDialog_Count"
    const val app_nativeBGColor = "app_nativeBGColor"
    const val app_nativeButtonColor = "app_nativeButtonColor"
    const val app_nativeButtonTextColor = "app_nativeButtonTextColor"
    const val app_nativeDisColor = "app_nativeDisColor"
    const val app_nativeTitleColor = "app_nativeTitleColor"
    const val Custom_Tab_Url_1 = "Custom_Tab_Url_1"
    const val Custom_Tab_Url_2 = "Custom_Tab_Url_2"
    const val Custom_Tab_Enabled = "Custom_Tab_Enabled"
    const val Custom_Tab_Count = "Custom_Tab_Count"
    const val Custom_Tab_Weighted_Urls = "Custom_Tab_Weighted_Urls"
}

private const val ONESIGNAL_APP_ID = "2e844d8f-465d-49da-9dd2-1ff0ee7d4101"
private const val REFERENCE_DEFAULTS_VERSION = 1
private const val REFERENCE_DEFAULTS_VERSION_KEY = "reference_defaults_version"

fun interface MyCallback {
    fun callbackCall()
}

fun interface getDataListner {
    fun onSuccess(): MyCallback?
}

object Ad_SharedPref {
    private const val PREFS_NAME = "ad_shared_pref"
    private lateinit var prefs: SharedPreferences

    fun init(context: Context) {
        prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    private fun requirePrefs(): SharedPreferences = prefs

    fun getString(key: String, defaultValue: String): String =
        try {
            requirePrefs().getString(key, defaultValue) ?: defaultValue
        } catch (_: ClassCastException) {
            requirePrefs().all[key]?.toString() ?: defaultValue
        }

    fun putString(key: String, value: String) {
        requirePrefs().edit().putString(key, value).apply()
    }

    fun getInteger(key: String, defaultValue: Int): Int =
        try {
            requirePrefs().getInt(key, defaultValue)
        } catch (_: ClassCastException) {
            when (val raw = requirePrefs().all[key]) {
                is Int -> raw
                is Long -> raw.toInt()
                is Float -> raw.toInt()
                is Double -> raw.toInt()
                is String -> raw.toIntOrNull() ?: defaultValue
                is Boolean -> if (raw) 1 else 0
                else -> defaultValue
            }
        }

    fun putInteger(key: String, value: Int) {
        requirePrefs().edit().putInt(key, value).apply()
    }

    fun getBoolean(key: String, defaultValue: Boolean): Boolean =
        try {
            requirePrefs().getBoolean(key, defaultValue)
        } catch (_: ClassCastException) {
            when (val raw = requirePrefs().all[key]) {
                is Boolean -> raw
                is Int -> raw != 0
                is Long -> raw != 0L
                is String -> raw.equals("true", ignoreCase = true) || raw == "1"
                else -> defaultValue
            }
        }

    fun putBoolean(key: String, value: Boolean) {
        requirePrefs().edit().putBoolean(key, value).apply()
    }
}

private object ReferenceAppOpenManager {
    fun showIfAvailable(activity: Activity) {
        if (!isNetworkAvailable(activity)) return
        if (Ad_SharedPref.getInteger(AdConstValue.app_adShowStatus, 0) == 0) return
        if (Ad_SharedPref.getInteger(AdConstValue.AppOpen_Status, 0) == 0) return
        if (MyFileApp.isSplashAppOpenIsShowing || MyFileApp.isInterstitialAdsShowing || MyFileApp.isShowDeviceSetting) return

        val shouldShowCustom =
            Ad_SharedPref.getInteger(AdConstValue.App_CustomAdStatus, 0) == 1 &&
                Ad_SharedPref.getInteger(AdConstValue.App_CustomAppOpenStatus, 0) == 1 &&
                FlowManage.myCustomViewList.isNotEmpty() &&
                !MyFileApp.visibleCustomView

        if (!shouldShowCustom) return

        FlowManage.getMyCustomViewSplash()?.let { model ->
            MyFileApp.isSplashAppOpenIsShowing = true
            MyFileApp.visibleCustomView = true
            CustomAppOpenViewActivity.newIntent(activity, model, 1)
        }
    }

    private fun isNetworkAvailable(context: Context): Boolean {
        val manager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager ?: return false
        val network = manager.activeNetwork ?: return false
        val capabilities = manager.getNetworkCapabilities(network) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }
}

class MyFileApp : Application(), Application.ActivityLifecycleCallbacks, LifecycleObserver {
    companion object {
        @JvmField var isActivityPausedAfter: Boolean = false
        @JvmField var isInterstitialAdsShowing: Boolean = false
        @JvmField var isShowDeviceSetting: Boolean = false
        @JvmField var isSplashAppOpenIsShowing: Boolean = false
        @JvmField var visibleCustomView: Boolean = false
        @JvmField var ignoreNextResumeAppOpen: Boolean = false

        @JvmStatic
        fun suppressNextResumeAppOpen() {
            ignoreNextResumeAppOpen = true
            isActivityPausedAfter = false
        }
    }

    private var currentActivity: Activity? = null
    private val firebaseAnalytics by lazy { FirebaseAnalytics.getInstance(this) }
    private val firebaseCrashlytics by lazy { FirebaseCrashlytics.getInstance() }

    override fun onCreate() {
        super.onCreate()
        Ad_SharedPref.init(this)
        ReferenceRemoteConfigDefaults.apply(this)
        registerActivityLifecycleCallbacks(this)
        ProcessLifecycleOwner.get().lifecycle.addObserver(this)

        firebaseCrashlytics.setCrashlyticsCollectionEnabled(true)

        Handler(Looper.getMainLooper()).post {
            OneSignal.Debug.logLevel = LogLevel.NONE
            OneSignal.initWithContext(this, ONESIGNAL_APP_ID)
            MobileAds.initialize(this) {}
        }
    }

    override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {
        currentActivity = activity
        isActivityPausedAfter = false
    }

    override fun onActivityStarted(activity: Activity) {
        currentActivity = activity
    }

    override fun onActivityResumed(activity: Activity) {
        currentActivity = activity
        logScreenEvent(activity)
        if (ignoreNextResumeAppOpen) {
            ignoreNextResumeAppOpen = false
            isActivityPausedAfter = false
            return
        }
        if (!visibleCustomView && isActivityPausedAfter) {
            ReferenceAppOpenManager.showIfAvailable(activity)
        }
        isActivityPausedAfter = false
    }

    override fun onActivityPaused(activity: Activity) {
        isActivityPausedAfter = false
    }

    override fun onActivityStopped(activity: Activity) = Unit

    override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) = Unit

    override fun onActivityDestroyed(activity: Activity) = Unit

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    fun onAppBackgrounded() {
        if (ignoreNextResumeAppOpen) {
            isActivityPausedAfter = false
            return
        }
        isActivityPausedAfter = true
    }

    private fun logScreenEvent(activity: Activity) {
        val screenClass = activity::class.java.name
        val screenName = activity::class.java.simpleName.ifBlank { screenClass.substringAfterLast('.') }

        firebaseCrashlytics.setCustomKey("last_screen", screenName)
        firebaseAnalytics.logEvent(
            FirebaseAnalytics.Event.SCREEN_VIEW,
            Bundle().apply {
                putString(FirebaseAnalytics.Param.SCREEN_NAME, screenName)
                putString(FirebaseAnalytics.Param.SCREEN_CLASS, screenClass)
            },
        )
        firebaseAnalytics.logEvent(
            "screen_open",
            Bundle().apply {
                putString("screen_name", screenName)
                putString("screen_class", screenClass)
            },
        )
    }
}

open class BaseSplashActivity : AppCompatActivity() {
    companion object {
        @JvmField var mmyCallback1: getDataListner? = null

        @JvmStatic
        fun MySplashCallBack(activity: Activity) {
            MyFileApp.isInterstitialAdsShowing = false
            MyFileApp.isSplashAppOpenIsShowing = false
            MyFileApp.visibleCustomView = false
            mmyCallback1?.onSuccess()?.callbackCall()
            mmyCallback1 = null
            activity.finish()
        }
    }

    protected fun ADSinit(
        context: Context,
        versionCode: String,
        versionName: String,
        packageName: String,
        remoteAppId: String,
        onComplete: () -> Unit,
    ) {
        // Always ensure in-memory ad assets are available (defaults), then refresh them from the legacy DB.
        ReferenceRemoteConfigDefaults.apply(context)
        ReferenceLegacyAdsDbConfig.initialize(context, remoteAppId)
        // Kick off chrome-tabs config load early so first launch can show tabs immediately.
        ReferenceCustomTabDbConfig.initialize(context, forceRefresh = true)
        Handler(Looper.getMainLooper()).postDelayed(onComplete, 250L)
    }

    protected fun openExternalUrl(url: String) {
        runCatching {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Ad_SharedPref.init(this)
    }
}

private object ReferenceRemoteConfigDefaults {
    fun apply(context: Context) {
        Ad_SharedPref.init(context)
        val needsOneTimeDefaults = Ad_SharedPref.getInteger(REFERENCE_DEFAULTS_VERSION_KEY, 0) != REFERENCE_DEFAULTS_VERSION

        if (needsOneTimeDefaults) {
            Ad_SharedPref.putString(AdConstValue.App_Screen, "123")
            Ad_SharedPref.putString(AdConstValue.Start_Screen_Status, "1")
            Ad_SharedPref.putBoolean(AdConstValue.isAdmobType, true)
            Ad_SharedPref.putInteger(AdConstValue.app_adShowStatus, 1)
            Ad_SharedPref.putInteger(AdConstValue.app_adLiveMode, 1)
            Ad_SharedPref.putInteger(AdConstValue.App_LaunchScreen, 1)
            Ad_SharedPref.putString(AdConstValue.AppOpen_Splash_Setting, "3")
            Ad_SharedPref.putInteger(AdConstValue.AppOpen_Status, 4)
            Ad_SharedPref.putInteger(AdConstValue.AnimationAdStatus, 1)
            Ad_SharedPref.putInteger(AdConstValue.Exit_Dialog_Ads_Status, 1)
            Ad_SharedPref.putInteger(AdConstValue.Extra_Screen_Status, 1)
            Ad_SharedPref.putInteger(AdConstValue.App_Live_Streaming_Status, 1)
            Ad_SharedPref.putString(AdConstValue.App_Live_Streaming_Api, "https://all-crickets-apps-default-rtdb.firebaseio.com/")
            Ad_SharedPref.putString(AdConstValue.App_Live_Streaming_Api_Name, "Live_Cricket_TV_Channel")
            Ad_SharedPref.putString(AdConstValue.Common_Streaming_Link, "")
            Ad_SharedPref.putString(AdConstValue.Image_Hide_Logo, "0")
            Ad_SharedPref.putInteger(AdConstValue.App_Streaming_Player_Status, 2)
            Ad_SharedPref.putInteger(AdConstValue.App_Direct_TV_Mode, 0)
            Ad_SharedPref.putInteger(AdConstValue.Ads_CountDown, 0)
            Ad_SharedPref.putInteger(AdConstValue.Channel_Logo_Hide, 0)
            Ad_SharedPref.putInteger(AdConstValue.Channel_Logo_Hide_Bottom, 0)
            Ad_SharedPref.putString(AdConstValue.App_Not_Streaming_Status, "0")
            Ad_SharedPref.putInteger(AdConstValue.App_Fantasy_Screen, 1)
            Ad_SharedPref.putString(AdConstValue.App_Fantasy_Base_Url, "http://cricket11.in.net/cricket/")
            Ad_SharedPref.putString(
                AdConstValue.Cricket_Tournament,
                "ICC T20 World Cup , ICC Trophy , IPL 2026 , WPL 2026 , T20 2026, ICC World Cup , SA tour of IND , SA tour of PAK, NZ tour of IND",
            )
            Ad_SharedPref.putString(
                AdConstValue.Cricket_Players,
                "Virat Kohli  , Rohit Sharma  , Ravindra Jadeja  , Jasprit Bumrah , Shubman Gill , Kane Williamson , Steve Smith , Shreyas Iyer , Yashasvi Jaiswal , Joe Root , Travis Head , Mitchell Starc",
            )
            Ad_SharedPref.putString(
                AdConstValue.PrivacyPolicy_URL,
                "https://www.freeprivacypolicy.com/live/56e50f49-ab22-42d6-b9e5-9b486f98296b",
            )

            Ad_SharedPref.putInteger(AdConstValue.Back_Inter_Status, 4)
            Ad_SharedPref.putInteger(AdConstValue.BackClick, 2)
            Ad_SharedPref.putInteger(AdConstValue.BackTimer, 0)
            Ad_SharedPref.putInteger(AdConstValue.Forward_Inter_Status, 4)
            Ad_SharedPref.putInteger(AdConstValue.ForwardClick, 2)
            Ad_SharedPref.putInteger(AdConstValue.ForwardTimer, 0)
            Ad_SharedPref.putInteger(AdConstValue.App_CustomAdBackClick, 1)
            Ad_SharedPref.putInteger(AdConstValue.App_CustomAdFrontClick, 1)

            Ad_SharedPref.putInteger(AdConstValue.App_CustomAdStatus, 1)
            Ad_SharedPref.putInteger(AdConstValue.App_CustomAppOpenStatus, 1)
            Ad_SharedPref.putInteger(AdConstValue.App_CustomInterstitialStatus, 1)
            Ad_SharedPref.putInteger(AdConstValue.App_CustomNativeBannerStatus, 1)
            Ad_SharedPref.putInteger(AdConstValue.App_MyAppCustAdStatus, 1)
            Ad_SharedPref.putInteger(AdConstValue.Banner_Status, 4)
            Ad_SharedPref.putInteger(AdConstValue.Native_Status, 4)
            Ad_SharedPref.putInteger(AdConstValue.Native_Banner_OnCreate_Resume_Status, 0)
            Ad_SharedPref.putInteger(AdConstValue.Native_Button_Status, 1)
            Ad_SharedPref.putInteger(AdConstValue.RatingDialog_Count, 3)
            Ad_SharedPref.putString(AdConstValue.app_nativeBGColor, "191C2D")
            Ad_SharedPref.putString(AdConstValue.app_nativeButtonColor, "FFFFFF")
            Ad_SharedPref.putString(AdConstValue.app_nativeButtonTextColor, "0F1222")
            Ad_SharedPref.putString(AdConstValue.app_nativeDisColor, "FFFFFF")
            Ad_SharedPref.putString(AdConstValue.app_nativeTitleColor, "FFFFFF")

            Ad_SharedPref.putString(AdConstValue.Qureca_Background_Color, "182135")
            Ad_SharedPref.putString(AdConstValue.Qureca_Text_Color, "FFFFFF")
            Ad_SharedPref.putString(AdConstValue.Qureca_Toolbar_Color, "FFFFFF")
            Ad_SharedPref.putBoolean(AdConstValue.Custom_Tab_Enabled, true)
            Ad_SharedPref.putInteger(AdConstValue.Custom_Tab_Count, 2)
            Ad_SharedPref.putString(AdConstValue.Custom_Tab_Weighted_Urls, "")
            Ad_SharedPref.putString(AdConstValue.Custom_Tab_Url_1, "")
            Ad_SharedPref.putString(AdConstValue.Custom_Tab_Url_2, "")
            Ad_SharedPref.putString(AdConstValue.AdMob_AppOpen, "")
            Ad_SharedPref.putString(AdConstValue.AdMob_AppOpen1, "")
            Ad_SharedPref.putInteger(AdConstValue.Qureca_Countdown, 1)
            Ad_SharedPref.putInteger(AdConstValue.Qureca_PageShowCount, 1)
            Ad_SharedPref.putInteger(AdConstValue.Qureca_Inter_Redirect, 1)
            Ad_SharedPref.putInteger(AdConstValue.Qureca_AppOpen_Redirect, 1)
            Ad_SharedPref.putInteger(AdConstValue.Qureca_Link_Showing, 0)
            Ad_SharedPref.putInteger(AdConstValue.Qureca_WebView_Redirect, 0)
            Ad_SharedPref.putString(AdConstValue.Redirect_Skip, "0")
        }

        FlowManage.myAnimationViewList.clear()
        FlowManage.animationViewIndex = 0
        FlowManage.myAnimationViewList.addAll(
            listOf(
                AnimationViewModel(
                    animaId = "2",
                    animaName = "2",
                    animaLogoUrl = "https://firebasestorage.googleapis.com/v0/b/lofty-infotech.firebasestorage.app/o/2_g.gif?alt=media&token=4c31035c-1a3e-4de1-a474-046237b425a7",
                    animaUrl = "https://684.mark.qureka.com/intro/question",
                ),
                AnimationViewModel(
                    animaId = "1",
                    animaName = "1",
                    animaLogoUrl = "https://firebasestorage.googleapis.com/v0/b/lofty-infotech.firebasestorage.app/o/3_g.gif?alt=media&token=02fc752f-7718-48c5-951e-d71e4c164015",
                    animaUrl = "https://play2522.thopgames.com/",
                ),
            ),
        )

        FlowManage.myCustomViewList.clear()
        FlowManage.customViewIndex = 0
        FlowManage.myCustomViewList.addAll(
            listOf(
                CustomViewModel(
                    c_id = 1,
                    c_name = "Play & Win Coins Daily",
                    c_url = "https://684.mark.qureka.com/intro/question",
                    app_logo = "https://firebasestorage.googleapis.com/v0/b/lofty-infotech.firebasestorage.app/o/1_g.gif?alt=media&token=23a32f1b-4876-4c8c-9a7b-9feb55d91e9c",
                    banner_native_image = "https://firebasestorage.googleapis.com/v0/b/lofty-infotech.firebasestorage.app/o/b_1.webp?alt=media&token=6548f49c-744a-4ed9-9964-434d9502b779",
                    interstitial_image = "https://firebasestorage.googleapis.com/v0/b/lofty-infotech.firebasestorage.app/o/app_open_1.png?alt=media&token=aea466a1-d3be-456e-aeb5-aad7db6f85e4",
                    native_image = "https://woopinfotech.com/app_data_images/kAX3rGd4WS2gLHaR.png",
                    small_native_image = "https://woopinfotech.com/app_data_images/FGpZS3LrOGwyF9Vf.png",
                    appopen_image = "https://firebasestorage.googleapis.com/v0/b/lofty-infotech.firebasestorage.app/o/app_open_1.png?alt=media&token=aea466a1-d3be-456e-aeb5-aad7db6f85e4",
                ),
                CustomViewModel(
                    c_id = 2,
                    c_name = "Play & Win Coins Daily",
                    c_url = "https://play2522.thopgames.com/",
                    app_logo = "https://firebasestorage.googleapis.com/v0/b/lofty-infotech.firebasestorage.app/o/1_g.gif?alt=media&token=23a32f1b-4876-4c8c-9a7b-9feb55d91e9c",
                    banner_native_image = "https://firebasestorage.googleapis.com/v0/b/live-football-tv-hd-stre-9680c.appspot.com/o/1701521242_0_2.1.1.webp?alt=media&token=eb9041c8-6156-413f-837f-55770073b254",
                    interstitial_image = "https://firebasestorage.googleapis.com/v0/b/lofty-infotech.firebasestorage.app/o/app_open_3.png?alt=media&token=00f218db-8e60-4062-83eb-b08f880dea3e",
                    native_image = "https://woopinfotech.com/app_data_images/kAX3rGd4WS2gLHaR.png",
                    small_native_image = "https://woopinfotech.com/app_data_images/FGpZS3LrOGwyF9Vf.png",
                    appopen_image = "https://firebasestorage.googleapis.com/v0/b/lofty-infotech.firebasestorage.app/o/app_open_3.png?alt=media&token=00f218db-8e60-4062-83eb-b08f880dea3e",
                ),
            ),
        )

        FlowManage.myMoreAppsCustomNativeAdList.clear()
        FlowManage.myMoreAppsCustomNativeAdList.addAll(
            listOf(
                com.personal.sdk.MoreApps.RedirectAppsModel(
                    my_appBanner = "https://firebasestorage.googleapis.com/v0/b/lofty-infotech.firebasestorage.app/o/n_1.webp?alt=media&token=1a0cafb6-46f6-4938-91d3-3f381e453527",
                    my_appId = "1",
                    my_appLogo = "https://firebasestorage.googleapis.com/v0/b/lofty-infotech.firebasestorage.app/o/2_g.gif?alt=media&token=4c31035c-1a3e-4de1-a474-046237b425a7",
                    my_appName = "Play & Win Coins Daily",
                    my_appPkg = "https://684.mark.qureka.com/intro/question",
                    my_appRatting = "4.5",
                    my_appShortDesc = "Win 1,00,000 Coins & More",
                    my_custAd_buttonText = "Play Now",
                ),
                com.personal.sdk.MoreApps.RedirectAppsModel(
                    my_appBanner = "https://firebasestorage.googleapis.com/v0/b/lofty-infotech.firebasestorage.app/o/n_2.webp?alt=media&token=0c72e1b1-9c89-4db8-b451-3e6085de9168",
                    my_appId = "2",
                    my_appLogo = "https://firebasestorage.googleapis.com/v0/b/lofty-infotech.firebasestorage.app/o/3_g.gif?alt=media&token=02fc752f-7718-48c5-951e-d71e4c164015",
                    my_appName = "Play & Win Coins Daily",
                    my_appPkg = "https://play2522.thopgames.com/",
                    my_appRatting = "4.5",
                    my_appShortDesc = "Win 1,00,000 Coins & More",
                    my_custAd_buttonText = "Play Now",
                ),
            ),
        )
        if (needsOneTimeDefaults) {
            Ad_SharedPref.putInteger(REFERENCE_DEFAULTS_VERSION_KEY, REFERENCE_DEFAULTS_VERSION)
        }
    }
}

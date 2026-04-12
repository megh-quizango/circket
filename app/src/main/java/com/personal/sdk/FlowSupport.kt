package com.personal.sdk

import android.app.Activity
import android.content.ActivityNotFoundException
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.BitmapFactory
import android.graphics.Color
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.Uri
import android.os.Build
import android.os.SystemClock
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RatingBar
import android.widget.TextView
import androidx.browser.customtabs.CustomTabsIntent
import androidx.cardview.widget.CardView
import android.animation.Animator
import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.view.animation.AccelerateDecelerateInterpolator
import android.view.animation.LinearInterpolator
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.R
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.core.launchManualCustomTabSequence
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.core.scheduleManualCustomTabSequenceOnNextResume
import com.personal.sdk.BrowserCustomTab.CustomIntViewActivity
import com.personal.sdk.BrowserCustomTab.CustomViewModel
import com.personal.sdk.BrowserCustomTab.CustomTabActivity
import com.personal.sdk.BrowserCustomTab.WebViewCustomAdActivity
import com.personal.sdk.MoreApps.RedirectAppsModel
import java.net.URL
import kotlin.random.Random
import java.util.concurrent.CopyOnWriteArrayList

data class AnimationViewModel(
    var animaId: String = "",
    var animaName: String = "",
    var animaLogoUrl: String = "",
    var animaUrl: String = "",
)

object FlowManage {
    const val NATIVE_BIG: Int = 1
    const val NATIVE_MEDIUM: Int = 2
    const val NATIVE_SMALL: Int = 3

    @JvmField var myCallback1: MyCallback? = null
    @JvmField var myRedirectAppsList: ArrayList<RedirectAppsModel> = arrayListOf()
    @JvmField var myCustomViewList: MutableList<CustomViewModel> = CopyOnWriteArrayList()
    @JvmField var myAnimationViewList: MutableList<AnimationViewModel> = CopyOnWriteArrayList()
    @JvmField var myMoreAppsCustomNativeAdList: MutableList<RedirectAppsModel> = CopyOnWriteArrayList()
    @JvmField var isInterstitialAdDialog: Dialog? = null
    @JvmField var frontInterCounter: Int = 0
    @JvmField var backInterCounter: Int = 0
    @JvmField var frontCustomCounter: Int = 0
    @JvmField var backCustomCounter: Int = 0
    @JvmField var customViewIndex: Int = 0
    @JvmField var animationViewIndex: Int = 0
    @JvmField var lastClickTime: Long = 0L

    fun getInstance(activity: Activity): FlowManage = this

    fun getMyCustomView(): CustomViewModel? {
        if (myCustomViewList.isEmpty()) return null
        if (customViewIndex >= myCustomViewList.size) customViewIndex = 0
        val model = myCustomViewList[customViewIndex]
        customViewIndex = (customViewIndex + 1) % myCustomViewList.size
        return model
    }

    fun getMyCustomViewSplash(): CustomViewModel? {
        if (myCustomViewList.isEmpty()) return null
        customViewIndex = if (customViewIndex == myCustomViewList.size) {
            0
        } else {
            Random.nextInt(myCustomViewList.size)
        }
        return myCustomViewList.getOrNull(customViewIndex)
    }

    fun showInterstitialBackView(activity: Activity, callback: MyCallback) {
        myCallback1 = callback
        if (hasForcedCustomTransition(AdConstValue.Back_Inter_Status)) {
            showCustomInterAd(activity)
            return
        }

        if (!isNetworkAvailable(activity) ||
            Ad_SharedPref.getInteger(AdConstValue.app_adShowStatus, 0) == 0 ||
            Ad_SharedPref.getInteger(AdConstValue.Back_Inter_Status, 0) == 0
        ) {
            MyCallBackMethod()
            return
        }

        val backClick = Ad_SharedPref.getInteger(AdConstValue.BackClick, 0)
        val customBackClick = Ad_SharedPref.getInteger(AdConstValue.App_CustomAdBackClick, 0)
        if (shouldForceCustomRedirect(customBackClick)) {
            showCustomInterAd(activity)
            backInterCounter += 1
            backCustomCounter += 1
            return
        }

        when {
            backClick == 0 -> {
                showBackClickFlows(activity)
                return
            }
            Ad_SharedPref.getInteger(AdConstValue.BackTimer, 0) == 0 -> {
                if (shouldTrigger(backInterCounter, backClick)) {
                    showBackClickFlows(activity)
                } else if (customBackClick != 0) {
                    if (shouldTrigger(backCustomCounter, customBackClick)) {
                        showCustomInterAd(activity)
                    } else {
                        MyCallBackMethod()
                    }
                    backCustomCounter += 1
                } else {
                    MyCallBackMethod()
                }
                backInterCounter += 1
                return
            }
            else -> {
                if (shouldTrigger(backCustomCounter, customBackClick)) {
                    showCustomInterAd(activity)
                } else {
                    MyCallBackMethod()
                }
                backCustomCounter += 1
                return
            }
        }
    }

    fun showInterstitialView(activity: Activity, callback: MyCallback) {
        myCallback1 = callback
        if (hasForcedCustomTransition(AdConstValue.Forward_Inter_Status)) {
            showCustomInterAd(activity)
            return
        }

        if (!isNetworkAvailable(activity) ||
            Ad_SharedPref.getInteger(AdConstValue.app_adShowStatus, 0) == 0 ||
            Ad_SharedPref.getInteger(AdConstValue.Forward_Inter_Status, 0) == 0
        ) {
            MyCallBackMethod()
            return
        }

        val forwardClick = Ad_SharedPref.getInteger(AdConstValue.ForwardClick, 0)
        val customForwardClick = Ad_SharedPref.getInteger(AdConstValue.App_CustomAdFrontClick, 0)
        if (shouldForceCustomRedirect(customForwardClick)) {
            showCustomInterAd(activity)
            frontInterCounter += 1
            frontCustomCounter += 1
            return
        }

        when {
            forwardClick == 0 -> {
                showFrontClickFlows(activity)
                return
            }
            Ad_SharedPref.getInteger(AdConstValue.ForwardTimer, 0) == 0 -> {
                if (shouldTrigger(frontInterCounter, forwardClick)) {
                    showFrontClickFlows(activity)
                } else if (customForwardClick != 0) {
                    if (shouldTrigger(frontCustomCounter, customForwardClick)) {
                        showCustomInterAd(activity)
                    } else {
                        MyCallBackMethod()
                    }
                    frontCustomCounter += 1
                } else {
                    MyCallBackMethod()
                }
                frontInterCounter += 1
                return
            }
            else -> {
                if (shouldTrigger(frontCustomCounter, customForwardClick)) {
                    showCustomInterAd(activity)
                } else {
                    MyCallBackMethod()
                }
                frontCustomCounter += 1
                return
            }
        }
    }

    fun showBannerAds(activity: Activity, container: View?) {
        if (!shouldShowAdSurface(activity, AdConstValue.Banner_Status)) return
        if (Ad_SharedPref.getInteger(AdConstValue.Native_Banner_OnCreate_Resume_Status, 0) == 1) return
        val target = container as? ViewGroup ?: return
        if (Ad_SharedPref.getInteger(AdConstValue.Banner_Status, 0) == 4) {
            showMoreAppsCustomNativeAd(activity, target, null, true, NATIVE_SMALL, true)
            return
        }
        val model = myCustomViewList.firstOrNull() ?: return
        val imageUrl = resolveNativeImageUrl(model, NATIVE_SMALL)
        renderCustomAd(target, imageUrl, model.c_url, compactHeightDp = 88, useManualTransitionChain = true)
    }

    fun showNativeView(
        activity: Activity,
        container: View?,
        placeholder: View?,
        shouldShow: Boolean,
        nativeType: Int,
    ) {
        if (!shouldShowAdSurface(activity, AdConstValue.Native_Status)) {
            container?.visibility = View.GONE
            placeholder?.visibility = View.VISIBLE
            return
        }
        if (Ad_SharedPref.getInteger(AdConstValue.Native_Banner_OnCreate_Resume_Status, 0) == 1) return
        container?.visibility = View.VISIBLE
        placeholder?.visibility = View.GONE

        val target = container as? ViewGroup ?: return
        if (Ad_SharedPref.getInteger(AdConstValue.Native_Status, 0) == 4) {
            showMoreAppsCustomNativeAd(
                activity = activity,
                container = target,
                placeholder = placeholder as? ImageView,
                useAltButton = shouldShow,
                nativeType = nativeType,
                useManualTransitionChain = true,
            )
            return
        }
        val model = myCustomViewList.firstOrNull() ?: return
        val imageUrl = resolveNativeImageUrl(model, nativeType)
        renderCustomAd(
            container = target,
            imageUrl = imageUrl,
            targetUrl = model.c_url,
            useManualTransitionChain = true,
        )
    }

    fun showOnResumeBannerAds(activity: Activity, container: View?) {
        if (!shouldShowAdSurface(activity, AdConstValue.Banner_Status)) return
        if (Ad_SharedPref.getInteger(AdConstValue.Native_Banner_OnCreate_Resume_Status, 0) == 0) return
        val target = container as? ViewGroup ?: return
        if (Ad_SharedPref.getInteger(AdConstValue.Banner_Status, 0) == 4) {
            showMoreAppsCustomNativeAd(activity, target, null, true, NATIVE_SMALL, true)
            return
        }
        val model = myCustomViewList.firstOrNull() ?: return
        val imageUrl = resolveNativeImageUrl(model, NATIVE_SMALL)
        renderCustomAd(target, imageUrl, model.c_url, compactHeightDp = 88, useManualTransitionChain = true)
    }

    fun showOnResumeNativeView(
        activity: Activity,
        container: View?,
        placeholder: View?,
        shouldShow: Boolean,
        nativeType: Int,
    ) {
        if (!shouldShowAdSurface(activity, AdConstValue.Native_Status)) {
            container?.visibility = View.GONE
            placeholder?.visibility = View.VISIBLE
            return
        }
        if (Ad_SharedPref.getInteger(AdConstValue.Native_Banner_OnCreate_Resume_Status, 0) == 0) return
        container?.visibility = View.VISIBLE
        placeholder?.visibility = View.GONE
        val target = container as? ViewGroup ?: return
        if (Ad_SharedPref.getInteger(AdConstValue.Native_Status, 0) == 4) {
            showMoreAppsCustomNativeAd(
                activity = activity,
                container = target,
                placeholder = placeholder as? ImageView,
                useAltButton = shouldShow,
                nativeType = nativeType,
                useManualTransitionChain = true,
            )
            return
        }
        val model = myCustomViewList.firstOrNull() ?: return
        val imageUrl = resolveNativeImageUrl(model, nativeType)
        renderCustomAd(
            container = target,
            imageUrl = imageUrl,
            targetUrl = model.c_url,
            useManualTransitionChain = true,
        )
    }

    fun showAnimationAd(container: View?, imageView: ImageView?) {
        val targetContainer = container ?: return
        val targetImage = imageView ?: return
        val model = if (myAnimationViewList.isEmpty()) {
            null
        } else {
            if (animationViewIndex >= myAnimationViewList.size) animationViewIndex = 0
            myAnimationViewList[animationViewIndex].also {
                animationViewIndex = (animationViewIndex + 1) % myAnimationViewList.size
            }
        }
        val shouldShow = Ad_SharedPref.getInteger(AdConstValue.AnimationAdStatus, 0) == 1 && model != null
        targetContainer.visibility = if (shouldShow) View.VISIBLE else View.INVISIBLE
        if (!shouldShow) return
        targetImage.loadRemoteImage(model?.animaLogoUrl)
        startCoinAxisAnimation(targetImage)
        targetImage.setOnClickListener {
            val clickContext = targetImage.context
            if (clickContext is Activity) {
                launchManualCustomTabSequence(clickContext)
            } else {
                model?.animaUrl?.takeIf(String::isNotBlank)?.let { url ->
                    openChromeCustomTabUrl(clickContext, url)
                }
            }
        }
    }

    fun openChromeCustomTabUrl(context: Context, url: String) {
        if (url.isBlank()) return
        launchReferenceBrowser(context, url)
    }

    fun showPrivacyPolicyLink(context: Context) {
        val url = Ad_SharedPref.getString(AdConstValue.PrivacyPolicy_URL, "")
        if (url.isBlank()) return
        val activity = context as? Activity
        if (activity == null) {
            openChromeCustomTabUrl(context, url)
            return
        }

        // After user closes the privacy policy, show the manual custom tab URLs (loaded from RTDB).
        scheduleManualCustomTabSequenceOnNextResume(activity)

        // Open privacy policy without using `CustomTabActivity` to avoid chaining into Qureca/Thop redirects.
        val customTabsIntent = CustomTabsIntent.Builder()
            .setShowTitle(true)
            .setUrlBarHidingEnabled(true)
            .build()
        runCatching {
            MyFileApp.suppressNextResumeAppOpen()
            customTabsIntent.launchUrl(activity, Uri.parse(url))
        }.recoverCatching {
            MyFileApp.suppressNextResumeAppOpen()
            activity.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        }
    }

    fun isShowingInterstitialAdDialog(activity: Activity) {
        isInterstitialAdDialog?.dismiss()
        isInterstitialAdDialog = null
    }

    fun isDismissInterstitialAdDialog(activity: Activity) {
        isInterstitialAdDialog?.dismiss()
        isInterstitialAdDialog = null
    }

    fun MyCallBackMethod() {
        myCallback1?.callbackCall()
        myCallback1 = null
    }

    private fun showFrontClickFlows(activity: Activity) {
        when (Ad_SharedPref.getInteger(AdConstValue.Forward_Inter_Status, 0)) {
            1, 2 -> showCustomInterAd(activity)
            else -> showCustomInterAd(activity)
        }
    }

    private fun showBackClickFlows(activity: Activity) {
        when (Ad_SharedPref.getInteger(AdConstValue.Back_Inter_Status, 0)) {
            1, 2 -> showCustomInterAd(activity)
            else -> showCustomInterAd(activity)
        }
    }

    private fun showCustomInterAd(activity: Activity) {
        val model = getMyCustomView()
        val shouldShowCustomInterstitial =
            myCustomViewList.isNotEmpty() &&
                Ad_SharedPref.getInteger(AdConstValue.App_CustomAdStatus, 0) == 1 &&
                Ad_SharedPref.getInteger(AdConstValue.App_CustomInterstitialStatus, 0) == 1 &&
                model != null

        if (shouldShowCustomInterstitial) {
            MyFileApp.isInterstitialAdsShowing = true
            MyFileApp.visibleCustomView = true
            // Show the legacy custom-interstitial surface (images + optional click-through URL).
            // When URLs are blank (legacy DB now provides only images), the ad simply closes on click.
            CustomIntViewActivity.customViewModel = model
            CustomIntViewActivity.myCallback = MyCallback { MyCallBackMethod() }
            CustomIntViewActivity.myCallback1 = null
            activity.startActivity(Intent(activity, CustomIntViewActivity::class.java))
        } else {
            MyFileApp.isInterstitialAdsShowing = false
            MyFileApp.visibleCustomView = false
            MyCallBackMethod()
        }
    }

    private fun hasForcedCustomTransition(interStatusKey: String): Boolean =
        Ad_SharedPref.getInteger(AdConstValue.app_adShowStatus, 0) != 0 &&
            Ad_SharedPref.getInteger(interStatusKey, 0) != 0 &&
            Ad_SharedPref.getInteger(AdConstValue.App_CustomAdStatus, 0) == 1 &&
            Ad_SharedPref.getInteger(AdConstValue.App_CustomInterstitialStatus, 0) == 1 &&
            myCustomViewList.isNotEmpty()

    private fun shouldTrigger(counter: Int, interval: Int): Boolean =
        interval > 0 && counter % interval == 0

    private fun shouldForceCustomRedirect(customClick: Int): Boolean =
        customClick != 0 &&
            Ad_SharedPref.getInteger(AdConstValue.App_CustomAdStatus, 0) == 1 &&
            Ad_SharedPref.getInteger(AdConstValue.App_CustomInterstitialStatus, 0) == 1 &&
            myCustomViewList.isNotEmpty()

    private fun shouldShowAdSurface(context: Context, statusKey: String): Boolean =
        isNetworkAvailable(context) &&
            Ad_SharedPref.getInteger(AdConstValue.app_adShowStatus, 0) != 0 &&
            Ad_SharedPref.getInteger(statusKey, 0) != 0

    private fun isNetworkAvailable(context: Context): Boolean {
        val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
            ?: return true
        val network = connectivityManager.activeNetwork ?: return false
        val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }

    private fun renderCustomAd(
        container: ViewGroup,
        imageUrl: String,
        targetUrl: String,
        compactHeightDp: Int? = null,
        useManualTransitionChain: Boolean = false,
    ) {
        if (imageUrl.isBlank()) return
        container.removeAllViews()
        val imageView = ImageView(container.context).apply {
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                compactHeightDp?.let { dpToPx(container.context, it) } ?: ViewGroup.LayoutParams.WRAP_CONTENT,
            )
            adjustViewBounds = true
            scaleType = if (compactHeightDp != null) ImageView.ScaleType.CENTER_CROP else ImageView.ScaleType.FIT_XY
            setOnClickListener {
                val clickContext = context
                if (useManualTransitionChain && clickContext is Activity) {
                    launchManualCustomTabSequence(clickContext)
                } else if (targetUrl.isNotBlank()) {
                    launchReferenceBrowser(clickContext, targetUrl)
                }
            }
        }
        container.addView(imageView)
        imageView.loadRemoteImage(imageUrl)
    }

    private fun showMoreAppsCustomNativeAd(
        activity: Activity,
        container: ViewGroup,
        placeholder: ImageView?,
        useAltButton: Boolean,
        nativeType: Int,
        useManualTransitionChain: Boolean,
    ) {
        if (Ad_SharedPref.getInteger(AdConstValue.App_MyAppCustAdStatus, 0) != 1 || myMoreAppsCustomNativeAdList.isEmpty()) {
            container.visibility = View.GONE
            placeholder?.visibility = View.VISIBLE
            return
        }

        placeholder?.visibility = View.GONE
        container.visibility = View.VISIBLE

        val layoutRes = when (nativeType) {
            NATIVE_BIG -> R.layout.ad_more_app_big_native_layout
            NATIVE_MEDIUM -> R.layout.ad_more_app_med_native_layout
            else -> R.layout.ad_more_app_small_native_layout
        }
        val itemView = LayoutInflater.from(activity).inflate(layoutRes, container, false)
        val model = myMoreAppsCustomNativeAdList.random()

        itemView.findViewById<TextView?>(R.id.ad_call_to_action)?.apply {
            text = model.my_custAd_buttonText.ifBlank { "Play Now" }
            setBackgroundColor(colorFromPref(AdConstValue.app_nativeButtonColor, "FFFFFF"))
            setTextColor(colorFromPref(AdConstValue.app_nativeButtonTextColor, "0F1222"))
        }
        itemView.findViewById<TextView?>(R.id.ad_call_to_action2)?.apply {
            text = model.my_custAd_buttonText.ifBlank { "Play Now" }
            setBackgroundColor(colorFromPref(AdConstValue.app_nativeButtonColor, "FFFFFF"))
            setTextColor(colorFromPref(AdConstValue.app_nativeButtonTextColor, "0F1222"))
        }
        itemView.findViewById<TextView?>(R.id.adText)?.apply {
            setBackgroundColor(colorFromPref(AdConstValue.app_nativeButtonColor, "FFFFFF"))
            setTextColor(colorFromPref(AdConstValue.app_nativeButtonTextColor, "0F1222"))
        }
        itemView.findViewById<TextView?>(R.id.adTitle)?.apply {
            text = model.my_appName
            setTextColor(colorFromPref(AdConstValue.app_nativeTitleColor, "FFFFFF"))
        }
        itemView.findViewById<TextView?>(R.id.adDic)?.apply {
            text = model.my_appShortDesc
            setTextColor(colorFromPref(AdConstValue.app_nativeDisColor, "FFFFFF"))
        }
        itemView.findViewById<CardView?>(R.id.adview_card)?.setCardBackgroundColor(
            colorFromPref(AdConstValue.app_nativeBGColor, "191C2D"),
        )
        itemView.findViewById<RatingBar?>(R.id.rbAppsRating)?.rating = model.my_appRatting.toFloatOrNull() ?: 4.5f
        itemView.findViewById<ImageView?>(R.id.adAppLogo)?.apply {
            visibility = View.VISIBLE
            loadRemoteImage(model.my_appLogo)
            startCoinAxisAnimation(this)
        }
        itemView.findViewById<ImageView?>(R.id.ad_media)?.apply {
            loadRemoteImage(model.my_appBanner)
            if (nativeType == NATIVE_SMALL) {
                layoutParams = layoutParams.apply {
                    height = dpToPx(activity, 88)
                }
                scaleType = ImageView.ScaleType.CENTER_CROP
            }
        }

        val showAltInstall = Ad_SharedPref.getInteger(AdConstValue.Native_Button_Status, 0) != 1 && useAltButton
        itemView.findViewById<LinearLayout?>(R.id.btnInstall1)?.visibility =
            if (showAltInstall) View.VISIBLE else View.GONE
        itemView.findViewById<LinearLayout?>(R.id.btnInstall)?.visibility =
            if (showAltInstall) View.GONE else View.VISIBLE

        val clickAction = View.OnClickListener {
            if (useManualTransitionChain) {
                launchManualCustomTabSequence(activity)
            } else {
                openRedirectTarget(activity, model.my_appPkg.ifBlank { model.my_appId })
            }
        }
        itemView.findViewById<View?>(R.id.adview_card)?.setOnClickListener(clickAction)
        itemView.findViewById<View?>(R.id.btnInstall)?.setOnClickListener(clickAction)
        itemView.findViewById<View?>(R.id.btnInstall1)?.setOnClickListener(clickAction)
        itemView.findViewById<View?>(R.id.ad_call_to_action)?.setOnClickListener(clickAction)
        itemView.findViewById<View?>(R.id.ad_call_to_action2)?.setOnClickListener(clickAction)

        container.removeAllViews()
        container.addView(itemView)
    }

    private fun openRedirectTarget(activity: Activity, target: String) {
        if (target.isBlank()) return
        val now = SystemClock.elapsedRealtime()
        if (now - lastClickTime < 1000L) return
        lastClickTime = now

        if (target.startsWith("http", ignoreCase = true)) {
            openChromeCustomTabUrl(activity, target)
            return
        }

        val marketIntent = Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=$target"))
        runCatching {
            activity.startActivity(marketIntent)
        }.recoverCatching {
            activity.startActivity(
                Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=$target")),
            )
        }.getOrElse {
            throw ActivityNotFoundException(it.message)
        }
    }

    private fun colorFromPref(key: String, fallback: String): Int =
        runCatching { Color.parseColor("#${Ad_SharedPref.getString(key, fallback)}") }
            .getOrElse { Color.parseColor("#$fallback") }

    private fun resolveNativeImageUrl(model: CustomViewModel, nativeType: Int): String =
        when (nativeType) {
            NATIVE_BIG -> model.native_image.ifBlank { model.banner_native_image.ifBlank { model.small_native_image } }
            NATIVE_MEDIUM -> model.small_native_image.ifBlank { model.banner_native_image.ifBlank { model.native_image } }
            else -> model.banner_native_image.ifBlank { model.small_native_image.ifBlank { model.native_image } }
        }

    private fun dpToPx(context: Context, dp: Int): Int =
        (dp * context.resources.displayMetrics.density).toInt()

    fun startCoinAxisAnimation(view: View) {
        (view.getTag(R.id.tag_coin_axis_animator) as? Animator)?.cancel()
        view.clearAnimation()
        view.rotation = 0f
        view.rotationY = 0f
        view.rotationX = 0f
        view.scaleX = 1f
        view.scaleY = 1f
        view.alpha = 1f
        view.cameraDistance = view.resources.displayMetrics.density * 12000f

        val revolve = ObjectAnimator.ofFloat(view, View.ROTATION_Y, 0f, 360f).apply {
            duration = 2200L
            repeatCount = ValueAnimator.INFINITE
            repeatMode = ValueAnimator.RESTART
            interpolator = LinearInterpolator()
        }
        val squeeze = ObjectAnimator.ofFloat(view, View.SCALE_X, 1f, 0.82f, 1f).apply {
            duration = 2200L
            repeatCount = ValueAnimator.INFINITE
            repeatMode = ValueAnimator.RESTART
            interpolator = LinearInterpolator()
        }
        val drift = ObjectAnimator.ofFloat(view, View.TRANSLATION_X, 0f, 1.5f, 0f).apply {
            duration = 2200L
            repeatCount = ValueAnimator.INFINITE
            repeatMode = ValueAnimator.RESTART
            interpolator = AccelerateDecelerateInterpolator()
        }

        AnimatorSet().apply {
            playTogether(revolve, squeeze, drift)
            start()
            view.setTag(R.id.tag_coin_axis_animator, this)
        }
    }

    private fun launchReferenceBrowser(context: Context, url: String) {
        val target = if (Ad_SharedPref.getInteger(AdConstValue.Qureca_WebView_Redirect, 0) == 1) {
            WebViewCustomAdActivity::class.java
        } else {
            CustomTabActivity::class.java
        }
        val intent = Intent(context, target).putExtra("browseUrl", url)
        if (context !is Activity) {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        runCatching {
            context.startActivity(intent)
        }.recoverCatching {
            val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            if (context !is Activity) {
                browserIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(browserIntent)
        }.getOrElse { throw it }
    }
}

object c0 {
    fun b(context: Context) {
        Ad_SharedPref.init(context)
    }
}

private fun ImageView.loadRemoteImage(url: String?) {
    if (url.isNullOrBlank()) return
    Thread {
        runCatching { URL(url).openStream().use(BitmapFactory::decodeStream) }
            .getOrNull()
            ?.let { bitmap -> post { setImageBitmap(bitmap) } }
    }.start()
}

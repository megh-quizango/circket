package com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.SplashExit

import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager.widget.PagerAdapter
import androidx.viewpager.widget.ViewPager
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.Activity.ReferenceCatalog
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.Activity.FirstPageActivity
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.Activity.showReferenceExitBottomSheet
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.R
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.SplashExit.X_Utils.AppSharedPref
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.core.BaseLayoutActivity
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.core.consumeManualCustomTabNavigation
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.core.launchManualCustomTabSequence
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.core.launchWithManualCustomTab
import com.personal.sdk.AdConstValue
import com.personal.sdk.Ad_SharedPref
import com.personal.sdk.BaseSplashActivity
import com.personal.sdk.FlowManage
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator

class Ad_SplashActivity : BaseSplashActivity() {
    private fun gotoHome() {
        if (AppSharedPref.getBoolean(AdConstValue.IsAppPurchase, false) &&
            Ad_SharedPref.getString(AdConstValue.InApp_Purchase_AdsShow_Status, "") == "0"
        ) {
            Ad_SharedPref.putInteger(AdConstValue.app_adShowStatus, 0)
            Ad_SharedPref.putInteger(AdConstValue.AnimationAdStatus, 0)
            Ad_SharedPref.putInteger(AdConstValue.App_MyAppCustAdStatus, 0)
            Ad_SharedPref.putString(AdConstValue.InApp_Purchase_Status, "0")
            Ad_SharedPref.putString(AdConstValue.App_Screen, "0")
            Ad_SharedPref.putInteger(AdConstValue.Exit_Dialog_Ads_Status, 0)
            Ad_SharedPref.putInteger(AdConstValue.Extra_Screen_Status, 0)
        } else if (Ad_SharedPref.getString(AdConstValue.InApp_Purchase_AdsShow_Status, "") == "1") {
            Ad_SharedPref.putString(AdConstValue.App_Screen, "123")
            Ad_SharedPref.putInteger(AdConstValue.Exit_Dialog_Ads_Status, 1)
            Ad_SharedPref.putInteger(AdConstValue.Extra_Screen_Status, 1)
        }

        when {
            Ad_SharedPref.getString(AdConstValue.App_Screen, "0").contains("1") &&
                !AppSharedPref.getBoolean(AdConstValue.isCheckPrivacy, false) -> openScreen<Privacy_Policy_Activity>()
            Ad_SharedPref.getString(AdConstValue.App_Screen, "0").contains("2") -> openScreen<SwipeScreenActivity>()
            shouldShowOnboardingFlow() -> openScreen<Extra_Country>()
            else -> openScreen<OneStartActivity>()
        }
    }

    private inline fun <reified T> openScreen(finishCurrent: Boolean = false) {
        launchWithManualCustomTab(this, Intent(this, T::class.java), finishCurrent)
    }

    private fun currentVersionCode(): Int = try {
        packageManager.getPackageInfo(packageName, 0).versionCode
    } catch (_: PackageManager.NameNotFoundException) {
        0
    }

    private fun currentVersionName(): String = try {
        packageManager.getPackageInfo(packageName, 0).versionName
    } catch (_: PackageManager.NameNotFoundException) {
        ""
    }

    override fun onBackPressed() = Unit

    override fun onResume() {
        super.onResume()
        consumeManualCustomTabNavigation(this)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.decorView.post { requestedOrientation = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_PORTRAIT }
        setContentView(R.layout.ad_activity_splash)
        AppSharedPref.init(this)
        ADSinit(
            this,
            currentVersionCode().toString(),
            currentVersionName(),
            packageName,
            getString(R.string.firebase_remote_appId),
        ) {
            gotoHome()
        }
    }
}

class OneStartActivity : BaseLayoutActivity(R.layout.activity_one_start) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppSharedPref.init(this)
        bindReferenceAnimationAd()

        findViewById<View>(R.id.ivPrivacy)?.setOnClickListener { FlowManage.showPrivacyPolicyLink(this) }
        findViewById<View>(R.id.ivShare)?.setOnClickListener { shareApp() }
        findViewById<View>(R.id.ivRate)?.setOnClickListener { openPlayStore() }
        findViewById<View>(R.id.ivStart)?.setOnClickListener {
            FlowManage.showInterstitialView(this) { openStartDestination() }
        }
    }

    private fun openStartDestination() {
        if (Ad_SharedPref.getString(AdConstValue.Start_Screen_Status, "0").equals("1", ignoreCase = true)) {
            openScreen<FirstPageActivity>()
        } else {
            openScreen<com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.Activity.MainActivity>()
        }
    }
}

class SwipeScreenActivity : BaseLayoutActivity(R.layout.ad_activity_swipe_screen) {
    private val pages = listOf(
        SwipePage("Live Cricket Updates", "Stay on top of live matches, scores, and momentum swings.", R.drawable.ic_ad_img1),
        SwipePage("Series Coverage", "Browse tournament highlights, fixtures, and fast score access.", R.drawable.ic_ad_img2),
        SwipePage("Built For Fans", "Move quickly from onboarding into scores, streams, and match details.", R.drawable.ic_ad_img3),
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val viewPager = findViewById<ViewPager>(R.id.innerguidePager)
        val continueButton = findViewById<TextView>(R.id.tv_continue)
        val skipButton = findViewById<TextView>(R.id.tvSkip)
        val dotsIndicator = findViewById<DotsIndicator>(R.id.dots_indicator)

        viewPager.adapter = SwipePagerAdapter(pages)
        dotsIndicator.setViewPager(viewPager)

        continueButton.setOnClickListener {
            val nextIndex = viewPager.currentItem + 1
            if (nextIndex < pages.size) {
                viewPager.currentItem = nextIndex
            } else {
                openPostDisclosureScreen()
            }
        }
        skipButton.setOnClickListener {
            openPostDisclosureScreen()
        }
    }

    override fun handleBackNavigation() {
        FlowManage.showInterstitialBackView(this) {
            launchManualCustomTabSequence(this) {
                showReferenceExitBottomSheet()
            }
        }
    }

    private data class SwipePage(val title: String, val description: String, val imageRes: Int)

    private inner class SwipePagerAdapter(
        private val items: List<SwipePage>,
    ) : PagerAdapter() {
        override fun getCount(): Int = items.size

        override fun isViewFromObject(view: View, `object`: Any): Boolean = view === `object`

        override fun instantiateItem(container: ViewGroup, position: Int): Any {
            val itemView = LayoutInflater.from(container.context)
                .inflate(R.layout.ad_swipe_adpater, container, false)
            val item = items[position]
            itemView.findViewById<ImageView>(R.id.imageGuide).setImageResource(item.imageRes)
            itemView.findViewById<TextView>(R.id.textInfo1).text = item.title
            itemView.findViewById<TextView>(R.id.textInfo).text = item.description
            container.addView(itemView)
            return itemView
        }

        override fun destroyItem(container: ViewGroup, position: Int, `object`: Any) {
            container.removeView(`object` as View)
        }
    }
}

class Extra_Country : BaseLayoutActivity(R.layout.activity_country) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppSharedPref.init(this)
        bindReferenceAnimationAd()
        val choices = mutableListOf(
            OnboardingOption("USA", R.drawable.ic_ic_usa),
            OnboardingOption("Germany", R.drawable.ic_ic_germany),
            OnboardingOption("India", R.drawable.ic_ic_india),
            OnboardingOption("France", R.drawable.ic_ic_france),
            OnboardingOption("Russia", R.drawable.ic_ic_russia),
            OnboardingOption("China", R.drawable.ic_ic_china),
            OnboardingOption("Japan", R.drawable.ic_ic_japan),
            OnboardingOption("Spain", R.drawable.ic_ic_spain),
            OnboardingOption("Perish", R.drawable.ic_ic_perish),
            OnboardingOption("Portugal", R.drawable.ic_ic_portugal),
            OnboardingOption("Turki", R.drawable.ic_ic_turki),
            OnboardingOption("Korea", R.drawable.ic_ic_korea),
        )
        val adapter = CountryAdapter(choices)
        findViewById<RecyclerView>(R.id.rvList).apply {
            layoutManager = LinearLayoutManager(this@Extra_Country)
            this.adapter = adapter
        }
        findViewById<View>(R.id.ivContinueBtn)?.setOnClickListener {
            val selected = adapter.currentSelection()
            if (selected == null) {
                Toast.makeText(this, "Please choose your country..!!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            AppSharedPref.putString(AppSharedPref.SELECTED_COUNTRY, selected.label)
            openScreen<SelectTournamentActivity>()
        }
    }

    override fun onBackPressed() {
        finishWithInterstitial()
    }
}

class Privacy_Policy_Activity : BaseLayoutActivity(R.layout.activity_ad_privacy_policy) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppSharedPref.init(this)

        val checkbox = findViewById<CheckBox>(R.id.cb_check1)
        val acceptButton = findViewById<TextView>(R.id.tv_agree)
        val linkText = findViewById<TextView>(R.id.ivTextPrivacy)
        val googlePlayServices = findViewById<TextView>(R.id.tvGooglePlayServices)
        val admob = findViewById<TextView>(R.id.tvAdmob)
        val firebase = findViewById<TextView>(R.id.tvFirebase)
        val facebook = findViewById<TextView>(R.id.tvFacebook)
        val oneSignal = findViewById<TextView>(R.id.tvOneSignal)

        linkText.text = getString(R.string.app_name)
        linkText.setOnClickListener { FlowManage.showPrivacyPolicyLink(this) }
        googlePlayServices?.setOnClickListener {
            FlowManage.openChromeCustomTabUrl(this, "https://policies.google.com/privacy")
        }
        admob?.setOnClickListener {
            FlowManage.openChromeCustomTabUrl(this, "https://support.google.com/admob/answer/6128543?hl=en")
        }
        firebase?.setOnClickListener {
            FlowManage.openChromeCustomTabUrl(this, "https://firebase.google.com/support/privacy/")
        }
        facebook?.setOnClickListener {
            FlowManage.openChromeCustomTabUrl(this, "https://www.facebook.com/about/privacy/update/printable")
        }
        oneSignal?.setOnClickListener {
            FlowManage.openChromeCustomTabUrl(this, "https://onesignal.com/privacy_policy")
        }
        acceptButton.isEnabled = false
        acceptButton.alpha = 0.6f

        checkbox.setOnCheckedChangeListener { _, isChecked ->
            acceptButton.isEnabled = isChecked
            acceptButton.alpha = if (isChecked) 1f else 0.6f
        }

        acceptButton.setOnClickListener {
            AppSharedPref.putBoolean(AdConstValue.isCheckPrivacy, true)
            openAfterPrivacyScreen()
        }
    }
}

class InApp_Purchase_Activity : BaseLayoutActivity(R.layout.activity_in_app_purchase)

class SelectTournamentActivity : BaseLayoutActivity(R.layout.activity_select_tournament) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppSharedPref.init(this)
        bindReferenceAnimationAd()
        val choices = mutableListOf<OnboardingOption>().apply {
            loadRemoteChoiceList(AdConstValue.Cricket_Tournament, ReferenceCatalog.tournaments.map { it.title })
                .forEach { add(OnboardingOption(it)) }
        }
        val adapter = ChipChoiceAdapter(choices)
        findViewById<RecyclerView>(R.id.rvList).apply {
            layoutManager = GridLayoutManager(this@SelectTournamentActivity, 2)
            this.adapter = adapter
        }
        findViewById<View>(R.id.ivContinueBtn)?.setOnClickListener {
            val selected = adapter.currentSelection()
            if (selected == null) {
                Toast.makeText(this, "Please choose your tournament..!!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            AppSharedPref.putString(AppSharedPref.SELECTED_TOURNAMENT, selected.label)
            openScreen<SelectPlayersActivity>()
        }
    }

    override fun onBackPressed() {
        finishWithInterstitial()
    }
}

class SelectPlayersActivity : BaseLayoutActivity(R.layout.activity_select_players) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppSharedPref.init(this)
        bindReferenceAnimationAd()
        val fallbackPlayers = (ReferenceCatalog.battingStats.map { it.name } + ReferenceCatalog.bowlingStats.map { it.name })
            .distinct()
        val choices = mutableListOf<OnboardingOption>().apply {
            loadRemoteChoiceList(AdConstValue.Cricket_Players, fallbackPlayers)
                .forEach { add(OnboardingOption(it)) }
        }
        val adapter = ChipChoiceAdapter(choices)
        findViewById<RecyclerView>(R.id.rvList).apply {
            layoutManager = GridLayoutManager(this@SelectPlayersActivity, 2)
            this.adapter = adapter
        }
        findViewById<View>(R.id.ivContinueBtn)?.setOnClickListener {
            val selected = adapter.currentSelection()
            if (selected == null) {
                Toast.makeText(this, "Please choose your player..!!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            AppSharedPref.putString(AppSharedPref.SELECTED_PLAYER, selected.label)
            AppSharedPref.putBoolean(AppSharedPref.ONBOARDING_COMPLETE, true)
            openScreen<OneStartActivity>()
        }
    }

    override fun onBackPressed() {
        finishWithInterstitial()
    }
}

private data class OnboardingOption(
    val label: String,
    val iconRes: Int = 0,
    var selected: Boolean = false,
)

private abstract class BaseOnboardingAdapter(
    protected val items: MutableList<OnboardingOption>,
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    protected var selectedPosition: Int = -1

    protected fun select(position: Int) {
        if (selectedPosition != -1) {
            items[selectedPosition].selected = false
            notifyItemChanged(selectedPosition)
        }
        items[position].selected = true
        notifyItemChanged(position)
        selectedPosition = position
    }

    fun currentSelection(): OnboardingOption? = items.getOrNull(selectedPosition)
}

private class CountryAdapter(
    items: MutableList<OnboardingOption>,
) : BaseOnboardingAdapter(items) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item, parent, false)
        return CountryHolder(view)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val option = items[position]
        (holder as CountryHolder).bind(option)
        holder.itemView.setOnClickListener { select(position) }
    }

    override fun getItemCount(): Int = items.size
}

private class ChipChoiceAdapter(
    items: MutableList<OnboardingOption>,
) : BaseOnboardingAdapter(items) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout._item_name, parent, false)
        return ChipHolder(view)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val option = items[position]
        (holder as ChipHolder).bind(option)
        holder.itemView.setOnClickListener { select(position) }
    }

    override fun getItemCount(): Int = items.size
}

private class CountryHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    fun bind(option: OnboardingOption) {
        itemView.findViewById<ImageView>(R.id.ivCountry)?.setImageResource(option.iconRes)
        itemView.findViewById<TextView>(R.id.tvCountryName)?.text = option.label
        itemView.findViewById<ImageView>(R.id.ivBg)?.setImageResource(
            if (option.selected) R.drawable.ic_bg_selected else R.drawable.ic_bg_unselect,
        )
        itemView.findViewById<TextView>(R.id.tvCountryName)?.setTextColor(0xFFFFFFFF.toInt())
    }
}

private class ChipHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    fun bind(option: OnboardingOption) {
        itemView.findViewById<TextView>(R.id.tvCountryName)?.apply {
            text = option.label
            isSelected = true
            setBackgroundResource(
                if (option.selected) R.drawable.ic_btn_extra_unselected else R.drawable.ic_btn_extra_selected,
            )
            setTextColor(
                if (option.selected) 0xFF000000.toInt() else 0xFFFFFFFF.toInt(),
            )
        }
    }
}

private fun loadRemoteChoiceList(key: String, fallback: List<String>): List<String> {
    val remote = Ad_SharedPref.getString(key, "")
    return if (remote.isBlank()) {
        fallback
    } else {
        remote.split(",").map { it.trim() }.filter { it.isNotEmpty() }.ifEmpty { fallback }
    }
}

private fun BaseLayoutActivity.openAfterPrivacyScreen(finishCurrent: Boolean = false) {
    val destination = when {
        shouldShowSwipeScreen() -> SwipeScreenActivity::class.java
        shouldShowOnboardingFlow() -> Extra_Country::class.java
        else -> OneStartActivity::class.java
    }
    launchWithManualCustomTab(this, Intent(this, destination), finishCurrent)
}

private fun BaseLayoutActivity.openPostDisclosureScreen(finishCurrent: Boolean = false) {
    val destination = when {
        shouldShowOnboardingFlow() -> Extra_Country::class.java
        else -> OneStartActivity::class.java
    }
    launchWithManualCustomTab(this, Intent(this, destination), finishCurrent)
}

private fun shouldShowSwipeScreen(): Boolean =
    Ad_SharedPref.getString(AdConstValue.App_Screen, "0").contains("2")

private fun shouldShowOnboardingFlow(): Boolean =
    Ad_SharedPref.getInteger(AdConstValue.Extra_Screen_Status, 0) == 1

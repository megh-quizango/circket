package com.personal.sdk

import android.content.Context
import android.os.Handler
import android.os.Looper
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.personal.sdk.BrowserCustomTab.CustomViewModel
import com.personal.sdk.MoreApps.RedirectAppsModel
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.CopyOnWriteArrayList
import kotlin.random.Random

private data class WeightedCustomTabUrl(
    val url: String,
    val weight: Int,
)

object ReferenceLegacyAdsDbConfig {
    // Legacy database: banner/icon/custom app-open assets live here.
    private const val DATABASE_URL = "https://live-cricket-2026-default-rtdb.firebaseio.com/"

    @Volatile
    private var initialized = false

    fun initialize(context: Context, remoteAppId: String) {
        Ad_SharedPref.init(context)
        if (initialized) return
        initialized = true

        val appId = remoteAppId.trim()
        FirebaseDatabase.getInstance(DATABASE_URL)
            .reference
            .addListenerForSingleValueEvent(
                object : ValueEventListener {
                    override fun onDataChange(snapshot: DataSnapshot) {
                        val configRoot = resolveConfigNode(snapshot, appId)
                        val customAds = parseCustomAds(configRoot)
                        val moreApps = parseMoreAppsCustomNative(configRoot)

                        if (customAds.isNotEmpty()) {
                            FlowManage.myCustomViewList.clear()
                            FlowManage.customViewIndex = 0
                            FlowManage.myCustomViewList.addAll(customAds)
                        }

                        if (moreApps.isNotEmpty()) {
                            FlowManage.myMoreAppsCustomNativeAdList.clear()
                            FlowManage.myMoreAppsCustomNativeAdList.addAll(moreApps)
                        }
                    }

                    override fun onCancelled(error: DatabaseError) = Unit
                },
            )
    }

    private fun resolveConfigNode(root: DataSnapshot, remoteAppId: String): DataSnapshot {
        val candidates = listOfNotNull(
            root.child(remoteAppId).takeIf { remoteAppId.isNotBlank() },
            root.child("data").child(remoteAppId).takeIf { remoteAppId.isNotBlank() },
            root.child("apps").child(remoteAppId).takeIf { remoteAppId.isNotBlank() },
            root.child("app").child(remoteAppId).takeIf { remoteAppId.isNotBlank() },
            root.child("config").child(remoteAppId).takeIf { remoteAppId.isNotBlank() },
            root.child("data"),
            root,
        )

        return candidates.firstOrNull { candidate ->
            candidate.exists() &&
                (candidate.child("app_customAdData").exists() ||
                    candidate.child("myAppCustomeAd").exists() ||
                    candidate.child("custom_ads").exists() ||
                    candidate.child("more_apps_custom_native").exists())
        } ?: root
    }

    private fun parseCustomAds(configRoot: DataSnapshot): List<CustomViewModel> {
        val node = when {
            configRoot.child("app_customAdData").exists() -> configRoot.child("app_customAdData")
            configRoot.child("custom_ads").exists() -> configRoot.child("custom_ads")
            configRoot.child("customAds").exists() -> configRoot.child("customAds")
            else -> null
        } ?: return emptyList()

        parseJsonArrayString(node.value)?.let { json ->
            return json.mapNotNull { parseCustomViewFromJson(it) }
        }

        return node.children.mapNotNull { child ->
            val id = child.intChild("id", "c_id")
            val name = child.stringChild("name", "c_name")
            if (name.isBlank()) return@mapNotNull null
            CustomViewModel(
                c_id = id,
                c_name = name,
                // Legacy DB is used only for images; navigation uses the current custom-tabs config.
                c_url = "",
                app_logo = child.stringChild("app_logo", "logo"),
                banner_native_image = child.stringChild("banner_native_image", "banner"),
                interstitial_image = child.stringChild("interstitial_image"),
                native_image = child.stringChild("native_image"),
                small_native_image = child.stringChild("small_native_image"),
                appopen_image = child.stringChild("appopen_image", "app_open_image"),
            )
        }.toList()
    }

    private fun parseMoreAppsCustomNative(configRoot: DataSnapshot): List<RedirectAppsModel> {
        val node = when {
            configRoot.child("myAppCustomeAd").exists() -> configRoot.child("myAppCustomeAd")
            configRoot.child("more_apps_custom_native").exists() -> configRoot.child("more_apps_custom_native")
            configRoot.child("my_app_custom_native").exists() -> configRoot.child("my_app_custom_native")
            else -> null
        } ?: return emptyList()

        parseJsonArrayString(node.value)?.let { json ->
            return json.mapNotNull { parseMoreAppsFromJson(it) }
        }

        return node.children.mapNotNull { child ->
            val appName = child.stringChild("my_custAd_appName", "my_appName")
            val logo = child.stringChild("my_custAd_appLogo", "my_appLogo")
            val banner = child.stringChild("my_custAd_appBanner", "my_appBanner")

            if (appName.isBlank()) return@mapNotNull null
            RedirectAppsModel(
                // Legacy DB is used only for images; navigation uses the current custom-tabs config.
                my_appId = "",
                my_appName = appName,
                my_appPkg = "",
                my_appLogo = logo,
                my_appBanner = banner,
                my_appShortDesc = child.stringChild("my_custAd_appShortDesc", "my_appShortDesc"),
                my_appRatting = child.stringChild("my_custAd_appRatting", "my_appRatting"),
                my_custAd_buttonText = child.stringChild("my_custAd_buttonText", "my_custAd_button_text"),
            )
        }.toList()
    }

    private fun parseJsonArrayString(value: Any?): List<JSONObject>? {
        val raw = (value as? String)?.trim()?.takeIf { it.startsWith("[") && it.endsWith("]") } ?: return null
        return runCatching {
            val array = JSONArray(raw)
            List(array.length()) { index ->
                array.optJSONObject(index) ?: JSONObject(array.optString(index))
            }.filter { it.length() > 0 }
        }.getOrNull()
    }

    private fun parseCustomViewFromJson(json: JSONObject): CustomViewModel? {
        val name = json.optString("name").ifBlank { json.optString("c_name") }.trim()
        if (name.isBlank()) return null
        return CustomViewModel(
            c_id = json.optInt("id", json.optInt("c_id", 0)),
            c_name = name,
            // Legacy DB is used only for images; navigation uses the current custom-tabs config.
            c_url = "",
            app_logo = json.optString("app_logo").trim(),
            banner_native_image = json.optString("banner_native_image").trim(),
            interstitial_image = json.optString("interstitial_image").trim(),
            native_image = json.optString("native_image").trim(),
            small_native_image = json.optString("small_native_image").trim(),
            appopen_image = json.optString("appopen_image").trim(),
        )
    }

    private fun parseMoreAppsFromJson(json: JSONObject): RedirectAppsModel? {
        val name = json.optString("my_custAd_appName").ifBlank { json.optString("my_appName") }.trim()
        if (name.isBlank()) return null
        return RedirectAppsModel(
            // Legacy DB is used only for images; navigation uses the current custom-tabs config.
            my_appId = "",
            my_appName = name,
            my_appPkg = "",
            my_appLogo = json.optString("my_custAd_appLogo").ifBlank { json.optString("my_appLogo") }.trim(),
            my_appBanner = json.optString("my_custAd_appBanner").ifBlank { json.optString("my_appBanner") }.trim(),
            my_appShortDesc = json.optString("my_custAd_appShortDesc").ifBlank { json.optString("my_appShortDesc") }.trim(),
            my_appRatting = json.optString("my_custAd_appRatting").ifBlank { json.optString("my_appRatting") }.trim(),
            my_custAd_buttonText = json.optString("my_custAd_buttonText").trim(),
        )
    }

    private fun DataSnapshot.stringChild(vararg names: String): String {
        for (name in names) {
            val value = child(name).value?.toString()?.trim().orEmpty()
            if (value.isNotBlank() && !value.equals("null", ignoreCase = true)) return value
        }
        return ""
    }

    private fun DataSnapshot.intChild(vararg names: String): Int {
        for (name in names) {
            val raw = child(name).value ?: continue
            val resolved = when (raw) {
                is Int -> raw
                is Long -> raw.toInt()
                is Double -> raw.toInt()
                is Float -> raw.toInt()
                is String -> raw.toIntOrNull()
                is Boolean -> if (raw) 1 else 0
                else -> null
            }
            if (resolved != null) return resolved
        }
        return 0
    }
}

object ReferenceCustomTabDbConfig {
    // Custom chrome tabs URLs must always come from this RTDB.
    private const val DATABASE_URL = "https://cricket-34f2d-default-rtdb.firebaseio.com/"
    private const val DEFAULT_TABS_PER_TRIGGER = 2
    private const val ENTRY_SEPARATOR = "\u001E"
    private const val PART_SEPARATOR = "\u001F"

    private val defaultWeightedUrls = emptyList<WeightedCustomTabUrl>()

    private val mainHandler = Handler(Looper.getMainLooper())
    private val pendingCallbacks = CopyOnWriteArrayList<(Boolean) -> Unit>()

    @Volatile
    private var isLoading = false

    @Volatile
    private var hasLoaded = false

    fun applyStoredDefaults(context: Context) {
        Ad_SharedPref.init(context)
        if (Ad_SharedPref.getString(AdConstValue.Custom_Tab_Url_1, "").isBlank()) {
            Ad_SharedPref.putString(AdConstValue.Custom_Tab_Url_1, "")
        }
        if (Ad_SharedPref.getString(AdConstValue.Custom_Tab_Url_2, "").isBlank()) {
            Ad_SharedPref.putString(AdConstValue.Custom_Tab_Url_2, "")
        }
        if (Ad_SharedPref.getString(AdConstValue.Custom_Tab_Weighted_Urls, "").isBlank()) {
            Ad_SharedPref.putString(AdConstValue.Custom_Tab_Weighted_Urls, "")
        }
        Ad_SharedPref.putBoolean(
            AdConstValue.Custom_Tab_Enabled,
            Ad_SharedPref.getBoolean(AdConstValue.Custom_Tab_Enabled, true),
        )
        if (Ad_SharedPref.getInteger(AdConstValue.Custom_Tab_Count, 0) <= 0) {
            Ad_SharedPref.putInteger(AdConstValue.Custom_Tab_Count, DEFAULT_TABS_PER_TRIGGER)
        }
    }

    fun initialize(context: Context, forceRefresh: Boolean = false, onLoaded: ((Boolean) -> Unit)? = null) {
        applyStoredDefaults(context)
        if (hasLoaded && !forceRefresh) {
            onLoaded?.let { callback -> mainHandler.post { callback(true) } }
            return
        }

        onLoaded?.let { pendingCallbacks += it }
        if (isLoading) return
        isLoading = true

        FirebaseDatabase.getInstance(DATABASE_URL)
            .reference
            .addListenerForSingleValueEvent(
                object : ValueEventListener {
                    override fun onDataChange(snapshot: DataSnapshot) {
                        persistResolvedConfig(context, resolveConfigNode(snapshot))
                        finishLoad(success = true)
                    }

                    override fun onCancelled(error: DatabaseError) {
                        finishLoad(success = false)
                    }
                },
            )
    }

    fun getManualTransitionUrls(context: Context): List<String> {
        initialize(context)
        return resolveManualTransitionUrlsFromPrefs(context)
    }

    internal fun resolveManualTransitionUrlsFromPrefs(context: Context, maxCount: Int? = null): List<String> {
        Ad_SharedPref.init(context)
        if (!Ad_SharedPref.getBoolean(AdConstValue.Custom_Tab_Enabled, true)) return emptyList()
        val configuredTabsPerTrigger = Ad_SharedPref.getInteger(
            AdConstValue.Custom_Tab_Count,
            DEFAULT_TABS_PER_TRIGGER,
        ).coerceAtLeast(0)
        val tabsPerTrigger = maxCount?.coerceAtLeast(0) ?: configuredTabsPerTrigger
        if (tabsPerTrigger == 0) return emptyList()

        val weightedUrls = decodeWeightedUrls(
            Ad_SharedPref.getString(AdConstValue.Custom_Tab_Weighted_Urls, ""),
        )

        if (weightedUrls.isEmpty()) return emptyList()

        return List(tabsPerTrigger) { weightedUrls.selectWeightedUrl() }
            .filter { it.isNotBlank() }
    }

    private fun finishLoad(success: Boolean) {
        isLoading = false
        if (success) {
            hasLoaded = true
        }
        if (pendingCallbacks.isEmpty()) return
        val callbacks = pendingCallbacks.toList()
        pendingCallbacks.clear()
        mainHandler.post { callbacks.forEach { callback -> callback(success) } }
    }

    private fun persistResolvedConfig(context: Context, snapshot: DataSnapshot) {
        Ad_SharedPref.init(context)
        val enabled = snapshot.child("enabled").getValue(Boolean::class.java) ?: true
        val tabsPerTrigger = snapshot.child("tabsPerTrigger").getValue(Int::class.java)
            ?: snapshot.child("tabs_per_trigger").getValue(Int::class.java)
            ?: DEFAULT_TABS_PER_TRIGGER

        val urlsNode = when {
            snapshot.child("urls").exists() -> snapshot.child("urls")
            snapshot.child("links").exists() -> snapshot.child("links")
            snapshot.child("url_list").exists() -> snapshot.child("url_list")
            snapshot.child("urlList").exists() -> snapshot.child("urlList")
            else -> snapshot.child("urls")
        }

        val urls = urlsNode.children.mapNotNull { child ->
            val url = child.child("url").getValue(String::class.java)?.trim()
                ?: child.getValue(String::class.java)?.trim()
                ?: child.key?.trim().orEmpty()
            if (url.isBlank()) return@mapNotNull null

            val weight = child.child("weight").getValue(Int::class.java)
                ?: when (val raw = child.getValue(Any::class.java)) {
                    is Int -> raw
                    is Long -> raw.toInt()
                    is Double -> raw.toInt()
                    is Float -> raw.toInt()
                    is String -> raw.toIntOrNull()
                    else -> null
                }
                ?: 1

            WeightedCustomTabUrl(url = url, weight = weight)
        }

        val primaryUrl = urls.getOrNull(0)?.url.orEmpty()
        val secondaryUrl = urls.getOrNull(1)?.url.orEmpty()
        Ad_SharedPref.putBoolean(AdConstValue.Custom_Tab_Enabled, enabled)
        Ad_SharedPref.putInteger(AdConstValue.Custom_Tab_Count, tabsPerTrigger.coerceAtLeast(0))
        Ad_SharedPref.putString(AdConstValue.Custom_Tab_Weighted_Urls, encodeWeightedUrls(urls))
        Ad_SharedPref.putString(AdConstValue.Custom_Tab_Url_1, primaryUrl)
        Ad_SharedPref.putString(AdConstValue.Custom_Tab_Url_2, secondaryUrl)
    }

    private fun resolveConfigNode(root: DataSnapshot): DataSnapshot =
        when {
            root.child("enabled").exists() || root.child("urls").exists() || root.child("links").exists() -> root
            root.child("custom_tabs").exists() -> root.child("custom_tabs")
            root.child("chrome_tabs").exists() -> root.child("chrome_tabs")
            root.child("custom_chrome_tabs").exists() -> root.child("custom_chrome_tabs")
            root.child("customChromeTabs").exists() -> root.child("customChromeTabs")
            root.child("chromeTabs").exists() -> root.child("chromeTabs")
            root.child("data").child("custom_tabs").exists() -> root.child("data").child("custom_tabs")
            root.child("data").child("chrome_tabs").exists() -> root.child("data").child("chrome_tabs")
            root.child("data").child("custom_chrome_tabs").exists() -> root.child("data").child("custom_chrome_tabs")
            root.child("data").child("customChromeTabs").exists() -> root.child("data").child("customChromeTabs")
            root.child("data").child("chromeTabs").exists() -> root.child("data").child("chromeTabs")
            root.child("config").child("custom_tabs").exists() -> root.child("config").child("custom_tabs")
            root.child("config").child("chrome_tabs").exists() -> root.child("config").child("chrome_tabs")
            root.child("config").child("custom_chrome_tabs").exists() -> root.child("config").child("custom_chrome_tabs")
            else -> root
        }

    private fun encodeWeightedUrls(urls: List<WeightedCustomTabUrl>): String =
        urls.joinToString(ENTRY_SEPARATOR) { "${it.weight}$PART_SEPARATOR${it.url}" }

    private fun decodeWeightedUrls(raw: String): List<WeightedCustomTabUrl> =
        raw.split(ENTRY_SEPARATOR)
            .mapNotNull { entry ->
                val parts = entry.split(PART_SEPARATOR)
                val weight = parts.getOrNull(0)?.toIntOrNull() ?: return@mapNotNull null
                val url = parts.getOrNull(1).orEmpty().trim()
                if (url.isBlank()) null else WeightedCustomTabUrl(url, weight.coerceAtLeast(1))
            }

    private fun List<WeightedCustomTabUrl>.selectWeightedUrl(): String {
        if (isEmpty()) return ""
        val totalWeight = sumOf { it.weight.coerceAtLeast(1) }
        if (totalWeight <= 0) return first().url
        var target = Random.nextInt(totalWeight)
        for (entry in this) {
            target -= entry.weight.coerceAtLeast(1)
            if (target < 0) return entry.url
        }
        return last().url
    }
}

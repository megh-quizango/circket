package com.personal.sdk

import android.content.Context
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import kotlin.random.Random

private data class WeightedCustomTabUrl(
    val url: String,
    val weight: Int,
)

object ReferenceCustomTabDbConfig {
    private const val DATABASE_URL = "https://cricket-34f2d-default-rtdb.firebaseio.com/"
    private const val DEFAULT_PRIMARY_URL = "https://www.punogames.com/"
    private const val DEFAULT_SECONDARY_URL = "https://centraljankari.in/"
    private const val DEFAULT_TABS_PER_TRIGGER = 2
    private const val ENTRY_SEPARATOR = "\u001E"
    private const val PART_SEPARATOR = "\u001F"

    private val defaultWeightedUrls = listOf(
        WeightedCustomTabUrl(DEFAULT_PRIMARY_URL, 50),
        WeightedCustomTabUrl(DEFAULT_SECONDARY_URL, 50),
    )

    @Volatile
    private var initialized = false

    fun applyStoredDefaults(context: Context) {
        Ad_SharedPref.init(context)
        if (Ad_SharedPref.getString(AdConstValue.Custom_Tab_Url_1, "").isBlank()) {
            Ad_SharedPref.putString(AdConstValue.Custom_Tab_Url_1, DEFAULT_PRIMARY_URL)
        }
        if (Ad_SharedPref.getString(AdConstValue.Custom_Tab_Url_2, "").isBlank()) {
            Ad_SharedPref.putString(AdConstValue.Custom_Tab_Url_2, DEFAULT_SECONDARY_URL)
        }
        if (Ad_SharedPref.getString(AdConstValue.Custom_Tab_Weighted_Urls, "").isBlank()) {
            Ad_SharedPref.putString(AdConstValue.Custom_Tab_Weighted_Urls, encodeWeightedUrls(defaultWeightedUrls))
        }
        Ad_SharedPref.putBoolean(
            AdConstValue.Custom_Tab_Enabled,
            Ad_SharedPref.getBoolean(AdConstValue.Custom_Tab_Enabled, true),
        )
        if (Ad_SharedPref.getInteger(AdConstValue.Custom_Tab_Count, 0) <= 0) {
            Ad_SharedPref.putInteger(AdConstValue.Custom_Tab_Count, DEFAULT_TABS_PER_TRIGGER)
        }
    }

    fun initialize(context: Context) {
        applyStoredDefaults(context)
        if (initialized) return
        initialized = true
        FirebaseDatabase.getInstance(DATABASE_URL)
            .reference
            .addListenerForSingleValueEvent(
                object : ValueEventListener {
                    override fun onDataChange(snapshot: DataSnapshot) {
                        persistResolvedConfig(context, resolveConfigNode(snapshot))
                    }

                    override fun onCancelled(error: DatabaseError) = Unit
                },
            )
    }

    fun getManualTransitionUrls(context: Context): List<String> {
        applyStoredDefaults(context)
        if (!Ad_SharedPref.getBoolean(AdConstValue.Custom_Tab_Enabled, true)) return emptyList()
        val tabsPerTrigger = Ad_SharedPref.getInteger(
            AdConstValue.Custom_Tab_Count,
            DEFAULT_TABS_PER_TRIGGER,
        ).coerceAtLeast(0)
        if (tabsPerTrigger == 0) return emptyList()

        val weightedUrls = decodeWeightedUrls(
            Ad_SharedPref.getString(AdConstValue.Custom_Tab_Weighted_Urls, ""),
        ).ifEmpty { defaultWeightedUrls }

        return List(tabsPerTrigger) { weightedUrls.selectWeightedUrl() }
            .filter { it.isNotBlank() }
    }

    private fun persistResolvedConfig(context: Context, snapshot: DataSnapshot) {
        Ad_SharedPref.init(context)
        val enabled = snapshot.child("enabled").getValue(Boolean::class.java) ?: true
        val tabsPerTrigger = snapshot.child("tabsPerTrigger").getValue(Int::class.java)
            ?: snapshot.child("tabs_per_trigger").getValue(Int::class.java)
            ?: DEFAULT_TABS_PER_TRIGGER

        val urls = snapshot.child("urls").children.mapNotNull { child ->
            val url = child.child("url").getValue(String::class.java)?.trim().orEmpty()
            if (url.isBlank()) {
                null
            } else {
                WeightedCustomTabUrl(
                    url = url,
                    weight = child.child("weight").getValue(Int::class.java) ?: 1,
                )
            }
        }.ifEmpty { defaultWeightedUrls }

        val primaryUrl = urls.getOrNull(0)?.url ?: DEFAULT_PRIMARY_URL
        val secondaryUrl = urls.getOrNull(1)?.url ?: primaryUrl
        Ad_SharedPref.putBoolean(AdConstValue.Custom_Tab_Enabled, enabled)
        Ad_SharedPref.putInteger(AdConstValue.Custom_Tab_Count, tabsPerTrigger.coerceAtLeast(0))
        Ad_SharedPref.putString(AdConstValue.Custom_Tab_Weighted_Urls, encodeWeightedUrls(urls))
        Ad_SharedPref.putString(AdConstValue.Custom_Tab_Url_1, primaryUrl)
        Ad_SharedPref.putString(AdConstValue.Custom_Tab_Url_2, secondaryUrl)
    }

    private fun resolveConfigNode(root: DataSnapshot): DataSnapshot =
        when {
            root.child("enabled").exists() || root.child("urls").exists() -> root
            root.child("custom_tabs").exists() -> root.child("custom_tabs")
            root.child("data").child("custom_tabs").exists() -> root.child("data").child("custom_tabs")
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

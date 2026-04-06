package com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.Activity

import android.os.Handler
import android.os.Looper
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.personal.sdk.AdConstValue
import com.personal.sdk.Ad_SharedPref
import java.io.Serializable
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit

internal data class FirebaseUrlOption(
    val name: String,
    val link: String,
    val hideLogo: String,
    val hideBottomLogo: String,
    val web: String,
    val banner: String,
    val isRedirect: Boolean,
) : Serializable

internal data class FirebaseLiveMatch(
    val matchName: String,
    val tvName: String,
    val banner: String,
    val urls: List<FirebaseUrlOption>,
) : Serializable

internal data class FirebaseLeagueData(
    val leagueName: String,
    val banner: String,
    val commonStreamingLink: String,
    val imageHideLogo: String,
    val appStreamingPlayerStatus: Int,
    val appDirectTvMode: Int,
    val adsCountdown: Int,
    val channelLogoHide: Int,
    val channelLogoHideBottom: Int,
    val matches: List<FirebaseLiveMatch>,
) : Serializable

internal object ReferenceFirebaseLiveStore {
    private val mainHandler = Handler(Looper.getMainLooper())
    private val pendingCallbacks = CopyOnWriteArrayList<(Result<FirebaseLeagueData>) -> Unit>()

    @Volatile
    private var cachedLeague: FirebaseLeagueData? = null

    @Volatile
    private var isLoading: Boolean = false

    fun peekLeague(): FirebaseLeagueData? = cachedLeague

    fun findMatch(index: Int): FirebaseLiveMatch? = cachedLeague?.matches?.getOrNull(index)

    fun loadLeague(
        forceRefresh: Boolean = false,
        onResult: (Result<FirebaseLeagueData>) -> Unit,
    ) {
        val snapshot = cachedLeague
        if (snapshot != null && !forceRefresh) {
            mainHandler.post { onResult(Result.success(snapshot)) }
            return
        }

        pendingCallbacks += onResult
        if (isLoading) return
        isLoading = true

        Thread {
            val result = runCatching { fetchLeague() }
            result.onSuccess { league -> cachedLeague = league }
            val callbacks = pendingCallbacks.toList()
            pendingCallbacks.clear()
            isLoading = false
            mainHandler.post {
                callbacks.forEach { callback -> callback(result) }
            }
        }.start()
    }

    private fun fetchLeague(): FirebaseLeagueData {
        val baseUrl = Ad_SharedPref.getString(
            AdConstValue.App_Live_Streaming_Api,
            "https://all-crickets-apps-default-rtdb.firebaseio.com/",
        )
        val nodeName = Ad_SharedPref.getString(
            AdConstValue.App_Live_Streaming_Api_Name,
            "Live_Cricket_TV_Channel",
        )
        val latch = CountDownLatch(1)
        var result: Result<FirebaseLeagueData>? = null

        FirebaseDatabase.getInstance(baseUrl)
            .getReference(nodeName)
            .addListenerForSingleValueEvent(
                object : ValueEventListener {
                    override fun onDataChange(snapshot: DataSnapshot) {
                        result = if (snapshot.exists()) {
                            runCatching { parseLeague(snapshot) }
                        } else {
                            Result.failure(IllegalStateException("Live streaming node is empty"))
                        }
                        latch.countDown()
                    }

                    override fun onCancelled(error: DatabaseError) {
                        result = Result.failure(error.toException())
                        latch.countDown()
                    }
                },
            )

        if (!latch.await(20, TimeUnit.SECONDS)) {
            throw IllegalStateException("Timed out while loading live streaming configuration")
        }

        return result?.getOrThrow()
            ?: throw IllegalStateException("Live streaming configuration did not return a result")
    }

    private fun parseLeague(snapshot: DataSnapshot): FirebaseLeagueData {
        val league = FirebaseLeagueData(
            leagueName = snapshot.stringChild("league_name", "Live Cricket TV HD"),
            banner = snapshot.stringChild("banner"),
            commonStreamingLink = snapshot.stringChild("Common_Streaming_Link"),
            imageHideLogo = snapshot.stringChild("Image_Hide_Logo", "0"),
            appStreamingPlayerStatus = snapshot.intChild("App_Streaming_Player_Status"),
            appDirectTvMode = snapshot.intChild("App_Direct_TV_Mode"),
            adsCountdown = snapshot.intChild("Ads_CountDown"),
            channelLogoHide = snapshot.intChild("Channel_Logo_Hide"),
            channelLogoHideBottom = snapshot.intChild("Channel_Logo_Hide_Bottom"),
            matches = snapshot.child("match").children.mapNotNull { matchSnapshot ->
                val urls = matchSnapshot.child("urls").children.mapNotNull { urlSnapshot ->
                    FirebaseUrlOption(
                        name = urlSnapshot.stringChild("name"),
                        link = urlSnapshot.stringChild("link"),
                        hideLogo = urlSnapshot.stringChild("hide_logo"),
                        hideBottomLogo = urlSnapshot.stringChild("hide_logo_bottom"),
                        web = urlSnapshot.stringChild("web"),
                        banner = urlSnapshot.stringChild("banner"),
                        isRedirect = urlSnapshot.booleanChild("isRedirect"),
                    )
                }
                if (urls.isEmpty()) return@mapNotNull null
                FirebaseLiveMatch(
                    matchName = matchSnapshot.stringChild("match_name", "Live Match"),
                    tvName = matchSnapshot.stringChild("tv_name"),
                    banner = matchSnapshot.stringChild("banner"),
                    urls = urls,
                )
            },
        )

        Ad_SharedPref.putString(AdConstValue.Common_Streaming_Link, league.commonStreamingLink)
        Ad_SharedPref.putString(AdConstValue.Image_Hide_Logo, league.imageHideLogo)
        Ad_SharedPref.putInteger(AdConstValue.App_Streaming_Player_Status, league.appStreamingPlayerStatus)
        Ad_SharedPref.putInteger(AdConstValue.App_Direct_TV_Mode, league.appDirectTvMode)
        Ad_SharedPref.putInteger(AdConstValue.Ads_CountDown, league.adsCountdown)
        Ad_SharedPref.putInteger(AdConstValue.Channel_Logo_Hide, league.channelLogoHide)
        Ad_SharedPref.putInteger(AdConstValue.Channel_Logo_Hide_Bottom, league.channelLogoHideBottom)
        Ad_SharedPref.putString(AdConstValue.App_Not_Streaming_Status, if (league.matches.isEmpty()) "1" else "0")

        return league
    }
}

private fun DataSnapshot.stringChild(name: String, default: String = ""): String =
    child(name).value?.toString()?.takeUnless { it.equals("null", ignoreCase = true) } ?: default

private fun DataSnapshot.intChild(name: String, default: Int = 0): Int =
    when (val value = child(name).value) {
        is Int -> value
        is Long -> value.toInt()
        is Double -> value.toInt()
        is Float -> value.toInt()
        is String -> value.toIntOrNull() ?: default
        is Boolean -> if (value) 1 else 0
        else -> default
    }

private fun DataSnapshot.booleanChild(name: String, default: Boolean = false): Boolean =
    when (val value = child(name).value) {
        is Boolean -> value
        is Int -> value != 0
        is Long -> value != 0L
        is String -> value.equals("true", ignoreCase = true) || value == "1"
        else -> default
    }

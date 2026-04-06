package com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.SplashExit.X_Utils

import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.IBinder

object AppSharedPref {
    private const val PREFS_NAME = "app_shared_pref"
    const val ONBOARDING_COMPLETE = "onboarding_complete"
    const val SELECTED_COUNTRY = "selected_country"
    const val SELECTED_TOURNAMENT = "selected_tournament"
    const val SELECTED_PLAYER = "selected_player"
    private lateinit var prefs: SharedPreferences

    fun init(context: Context) {
        prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    fun getBoolean(key: String, defaultValue: Boolean): Boolean =
        prefs.getBoolean(key, defaultValue)

    fun putBoolean(key: String, value: Boolean) {
        prefs.edit().putBoolean(key, value).apply()
    }

    fun getString(key: String, defaultValue: String): String =
        prefs.getString(key, defaultValue) ?: defaultValue

    fun putString(key: String, value: String) {
        prefs.edit().putString(key, value).apply()
    }
}

class MyFirebaseMessagingService : Service() {
    override fun onBind(intent: Intent?): IBinder? = null
}

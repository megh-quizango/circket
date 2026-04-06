package com.personal.sdk.MoreApps

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.R
import com.makeramen.roundedimageview.RoundedImageView
import com.personal.sdk.AdConstValue
import com.personal.sdk.Ad_SharedPref
import com.personal.sdk.BaseSplashActivity
import com.personal.sdk.FlowManage
import com.personal.sdk.c0
import java.net.URL
import android.graphics.BitmapFactory

data class RedirectAppsModel(
    var my_appBanner: String = "",
    var my_appId: String = "",
    var my_appLogo: String = "",
    var my_appName: String = "",
    var my_appPkg: String = "",
    var my_appRatting: String = "",
    var my_appShortDesc: String = "",
    var my_custAd_buttonText: String = "",
)

private fun ImageView.loadRemoteImage(url: String?) {
    if (url.isNullOrBlank()) return
    Thread {
        runCatching { URL(url).openStream().use(BitmapFactory::decodeStream) }
            .getOrNull()
            ?.let { bitmap -> post { setImageBitmap(bitmap) } }
    }.start()
}

class AdRedirectActivity : AppCompatActivity() {
    private lateinit var rvRedirectApps: RecyclerView
    private lateinit var tvTitle: TextView
    private lateinit var icSkip: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestWindowFeature(1)
        window.setFlags(1024, 1024)
        if (Build.VERSION.SDK_INT < 26) {
            requestedOrientation = 1
        }
        setContentView(R.layout.activity_ad_redirect)
        c0.b(this)
        initView()
    }

    private fun initView() {
        rvRedirectApps = findViewById(R.id.rvRedirectApps)
        tvTitle = findViewById(R.id.tvTitle)
        icSkip = findViewById(R.id.icSkip)
        rvRedirectApps.layoutManager = GridLayoutManager(this, 3)
        if (FlowManage.myRedirectAppsList.isNotEmpty()) {
            rvRedirectApps.adapter = MyRedirectAppsAdapter(this, FlowManage.myRedirectAppsList)
        }
        icSkip.setOnClickListener { onBackPressedDispatcher.onBackPressed() }
    }

    override fun onBackPressed() {
        if (Ad_SharedPref.getInteger(AdConstValue.Redirect_Skip, 0) == 1) {
            BaseSplashActivity.MySplashCallBack(this)
        } else {
            finishAffinity()
            kotlin.system.exitProcess(0)
        }
    }

    private class MyRedirectAppsAdapter(
        private val activity: Activity,
        private val items: List<RedirectAppsModel>,
    ) : RecyclerView.Adapter<MyRedirectAppsAdapter.MyViewHolder>() {

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder =
            MyViewHolder(
                LayoutInflater.from(parent.context).inflate(R.layout.layout_redirect_apps_adp, parent, false),
            )

        override fun getItemCount(): Int = items.size

        override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
            val item = items[position]
            holder.title.text = item.my_appName
            holder.install.text = item.my_custAd_buttonText.ifBlank { "Install" }
            holder.logo.loadRemoteImage(item.my_appLogo)
            holder.rating.visibility = if (item.my_appRatting.isBlank()) View.GONE else View.VISIBLE
            holder.rating.rating = item.my_appRatting.toFloatOrNull() ?: 0f
            holder.itemView.setOnClickListener { openStore(activity, item) }
            holder.install.setOnClickListener { openStore(activity, item) }
        }

        private fun openStore(activity: Activity, item: RedirectAppsModel) {
            val storeId = item.my_appPkg.ifBlank { item.my_appId }
            if (storeId.isBlank()) return
            val market = Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=$storeId"))
            val web = Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=$storeId"))
            try {
                activity.startActivity(market)
            } catch (_: ActivityNotFoundException) {
                activity.startActivity(web)
            }
        }

        class MyViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val logo: RoundedImageView = view.findViewById(R.id.rvAppLogo)
            val title: TextView = view.findViewById(R.id.rvAppTitle)
            val rating: RatingBar = view.findViewById(R.id.rbAppsRating)
            val install: TextView = view.findViewById(R.id.btnAppInstall)
        }
    }
}

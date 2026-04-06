package com.personal.sdk;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.personal.sdk.BrowserCustomTab.CustomAppOpenViewActivity;
import com.personal.sdk.BrowserCustomTab.CustomViewModel;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f1749a;
    public static boolean b;
    public static long c;

    public static void a(Activity activity, u0 u0Var) {
        CustomViewModel myCustomViewSplash;
        try {
            if (FlowManage.isNetworkAvailable(activity) && Ad_SharedPref.getInteger(AdConstValue.app_adShowStatus, 0).intValue() != 0 && Ad_SharedPref.getInteger(AdConstValue.AppOpen_Status, 0).intValue() != 0 && !MyFileApp.isSplashAppOpenIsShowing && !MyFileApp.isInterstitialAdsShowing && !MyFileApp.isShowDeviceSetting && !b) {
                if (MyFileApp.appOpenAd != null && new Date().getTime() - c < 14400000) {
                    MyFileApp.appOpenAd.setFullScreenContentCallback(new o0(activity, u0Var));
                    b = true;
                    MyFileApp.appOpenAd.show(activity);
                    return;
                }
                u0Var.getClass();
                b(activity);
                if (Ad_SharedPref.getInteger(AdConstValue.app_adShowStatus, 0).intValue() != 1 || Ad_SharedPref.getInteger(AdConstValue.App_CustomAdStatus, 0).intValue() != 1 || Ad_SharedPref.getInteger(AdConstValue.App_CustomAppOpenStatus, 0).intValue() != 1 || FlowManage.myCustomViewList.size() == 0 || MyFileApp.visibleCustomView || (myCustomViewSplash = FlowManage.getMyCustomViewSplash()) == null) {
                    return;
                }
                CustomAppOpenViewActivity.newIntent(activity, myCustomViewSplash, 1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void b(Context context) {
        if (!FlowManage.isNetworkAvailable(context) || MyFileApp.appOpenAd != null || Ad_SharedPref.getInteger(AdConstValue.app_adShowStatus, 0).intValue() == 0 || Ad_SharedPref.getInteger(AdConstValue.AppOpen_Status, 0).intValue() == 0 || Ad_SharedPref.getInteger(AdConstValue.AppOpen_Status, 0).intValue() == 2 || MyFileApp.isSplashAppOpenIsShowing || MyFileApp.isShowDeviceSetting || MyFileApp.isInterstitialAdsShowing || f1749a) {
            return;
        }
        if (MyFileApp.appOpenAd == null || new Date().getTime() - c >= 14400000) {
            String string = Ad_SharedPref.getBoolean(AdConstValue.isAdmobType, false) ? Ad_SharedPref.getString(AdConstValue.AdMob_AppOpen, "") : Ad_SharedPref.getString(AdConstValue.AdMob_AppOpen1, "");
            f1749a = true;
            AppOpenAd.load(context, string, new AdRequest.Builder().build(), new i0());
        }
    }
}

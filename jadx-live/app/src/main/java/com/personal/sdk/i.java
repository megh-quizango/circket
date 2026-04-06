package com.personal.sdk;

import android.app.Activity;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdListener;
import com.personal.sdk.BrowserCustomTab.CustomIntViewActivity;
import com.personal.sdk.BrowserCustomTab.CustomViewModel;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements InterstitialAdListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f1726a;
    public final /* synthetic */ getDataListner b;
    public final /* synthetic */ InterstitialAd c;

    public i(Activity activity, getDataListner getdatalistner, InterstitialAd interstitialAd) {
        this.f1726a = activity;
        this.b = getdatalistner;
        this.c = interstitialAd;
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdClicked(Ad ad) {
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdLoaded(Ad ad) {
        MyFileApp.isInterstitialAdsShowing = true;
        this.c.show();
    }

    @Override // com.facebook.ads.AdListener
    public final void onError(Ad ad, AdError adError) {
        int iIntValue = Ad_SharedPref.getInteger(AdConstValue.FacebookFailToAdmob, 0).intValue();
        getDataListner getdatalistner = this.b;
        Activity activity = this.f1726a;
        if (iIntValue == 1) {
            BaseSplashActivity.isLoadAndShowAdmobInterAdsFlow(activity, getdatalistner);
            return;
        }
        if (Ad_SharedPref.getInteger(AdConstValue.App_CustomAdStatus, 0).intValue() != 1 || Ad_SharedPref.getInteger(AdConstValue.App_CustomInterstitialStatus, 0).intValue() != 1 || FlowManage.myCustomViewList.size() == 0) {
            MyFileApp.isInterstitialAdsShowing = false;
            BaseSplashActivity.MySplashCallBack(activity);
            return;
        }
        CustomViewModel myCustomView = FlowManage.getMyCustomView();
        if (myCustomView != null) {
            MyFileApp.isInterstitialAdsShowing = true;
            CustomIntViewActivity.newIntent(activity, getdatalistner, myCustomView);
        } else {
            MyFileApp.isInterstitialAdsShowing = false;
            BaseSplashActivity.MySplashCallBack(activity);
        }
    }

    @Override // com.facebook.ads.InterstitialAdListener
    public final void onInterstitialDismissed(Ad ad) {
        MyFileApp.isInterstitialAdsShowing = false;
        Activity activity = this.f1726a;
        r0.b(activity);
        BaseSplashActivity.MySplashCallBack(activity);
    }

    @Override // com.facebook.ads.InterstitialAdListener
    public final void onInterstitialDisplayed(Ad ad) {
    }

    @Override // com.facebook.ads.AdListener
    public final void onLoggingImpression(Ad ad) {
    }
}

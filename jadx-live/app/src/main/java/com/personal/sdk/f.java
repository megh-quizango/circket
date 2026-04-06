package com.personal.sdk;

import android.app.Activity;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.personal.sdk.BrowserCustomTab.CustomIntViewActivity;
import com.personal.sdk.BrowserCustomTab.CustomViewModel;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends InterstitialAdLoadCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f1718a;
    public final /* synthetic */ getDataListner b;

    public f(Activity activity, getDataListner getdatalistner) {
        this.f1718a = activity;
        this.b = getdatalistner;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        int iIntValue = Ad_SharedPref.getInteger(AdConstValue.FacebookFailToAdmob, 0).intValue();
        getDataListner getdatalistner = this.b;
        Activity activity = this.f1718a;
        if (iIntValue != 1) {
            BaseSplashActivity.isLoadAndShowFBInterAds(activity, getdatalistner);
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

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdLoaded(InterstitialAd interstitialAd) {
        InterstitialAd interstitialAd2 = interstitialAd;
        MyFileApp.isInterstitialAdsShowing = true;
        interstitialAd2.show(this.f1718a);
        interstitialAd2.setFullScreenContentCallback(new c(this));
    }
}

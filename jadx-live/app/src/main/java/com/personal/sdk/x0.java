package com.personal.sdk;

import android.app.Activity;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class x0 extends InterstitialAdLoadCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f1759a;
    public final /* synthetic */ getDataListner b;

    public x0(Activity activity, getDataListner getdatalistner) {
        this.f1759a = activity;
        this.b = getdatalistner;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        BaseSplashActivity.isLoadAndShowInterAds1(this.f1759a, this.b);
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdLoaded(InterstitialAd interstitialAd) {
        InterstitialAd interstitialAd2 = interstitialAd;
        MyFileApp.isInterstitialAdsShowing = true;
        interstitialAd2.show(this.f1759a);
        interstitialAd2.setFullScreenContentCallback(new v0(this));
    }
}

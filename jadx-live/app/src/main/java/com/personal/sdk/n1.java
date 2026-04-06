package com.personal.sdk;

import android.app.Activity;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n1 extends InterstitialAdLoadCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f1740a;

    public n1(Activity activity) {
        this.f1740a = activity;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        MyFileApp.isInterstitialAdsShowing = false;
        Activity activity = this.f1740a;
        FlowManage.isDismissInterstitialAdDialog(activity);
        FlowManage.showCustomInterAd(activity);
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdLoaded(InterstitialAd interstitialAd) {
        InterstitialAd interstitialAd2 = interstitialAd;
        MyFileApp.isInterstitialAdsShowing = true;
        Activity activity = this.f1740a;
        FlowManage.isDismissInterstitialAdDialog(activity);
        interstitialAd2.show(activity);
        interstitialAd2.setFullScreenContentCallback(new l1(this));
    }
}

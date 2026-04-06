package com.personal.sdk;

import android.app.Activity;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class v extends InterstitialAdLoadCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f1755a;

    public v(Activity activity) {
        this.f1755a = activity;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        int iIntValue = Ad_SharedPref.getInteger(AdConstValue.FacebookFailToAdmob, 0).intValue();
        Activity activity = this.f1755a;
        if (iIntValue != 1) {
            FlowManage.showBackFBInterAd(activity);
            return;
        }
        FlowManage.isDismissInterstitialAdDialog(activity);
        FlowManage.showCustomInterAd(activity);
        FlowManage.isBackAdsTimerStart();
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdLoaded(InterstitialAd interstitialAd) {
        InterstitialAd interstitialAd2 = interstitialAd;
        MyFileApp.isInterstitialAdsShowing = true;
        Activity activity = this.f1755a;
        FlowManage.isDismissInterstitialAdDialog(activity);
        interstitialAd2.show(activity);
        interstitialAd2.setFullScreenContentCallback(new s(this));
    }
}

package com.personal.sdk;

import android.app.Activity;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends InterstitialAdLoadCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f1714a;

    public d(Activity activity) {
        this.f1714a = activity;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        int iIntValue = Ad_SharedPref.getInteger(AdConstValue.FacebookFailToAdmob, 0).intValue();
        Activity activity = this.f1714a;
        if (iIntValue != 1) {
            FlowManage.showFrontFBInterAd(activity);
            return;
        }
        FlowManage.isDismissInterstitialAdDialog(activity);
        FlowManage.showCustomInterAd(activity);
        FlowManage.isFrontAdsTimerStart();
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdLoaded(InterstitialAd interstitialAd) {
        InterstitialAd interstitialAd2 = interstitialAd;
        MyFileApp.isInterstitialAdsShowing = true;
        Activity activity = this.f1714a;
        FlowManage.isDismissInterstitialAdDialog(activity);
        interstitialAd2.show(activity);
        interstitialAd2.setFullScreenContentCallback(new a(this));
    }
}

package com.personal.sdk;

import android.app.Activity;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdListener;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k1 implements InterstitialAdListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f1732a;
    public final /* synthetic */ InterstitialAd b;

    public k1(Activity activity, InterstitialAd interstitialAd) {
        this.f1732a = activity;
        this.b = interstitialAd;
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdClicked(Ad ad) {
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdLoaded(Ad ad) {
        MyFileApp.isInterstitialAdsShowing = true;
        FlowManage.isDismissInterstitialAdDialog(this.f1732a);
        this.b.show();
    }

    @Override // com.facebook.ads.AdListener
    public final void onError(Ad ad, AdError adError) {
        int iIntValue = Ad_SharedPref.getInteger(AdConstValue.FacebookFailToAdmob, 0).intValue();
        Activity activity = this.f1732a;
        if (iIntValue == 1) {
            FlowManage.isLoadAndShowAdmobInterAdsFrontFlow(activity);
            return;
        }
        FlowManage.isDismissInterstitialAdDialog(activity);
        FlowManage.showCustomInterAd(activity);
        FlowManage.isFrontAdsTimerStart();
    }

    @Override // com.facebook.ads.InterstitialAdListener
    public final void onInterstitialDismissed(Ad ad) {
        MyFileApp.isInterstitialAdsShowing = false;
        FlowManage.MyCallBackMethod();
        FlowManage.isFrontAdsTimerStart();
    }

    @Override // com.facebook.ads.InterstitialAdListener
    public final void onInterstitialDisplayed(Ad ad) {
    }

    @Override // com.facebook.ads.AdListener
    public final void onLoggingImpression(Ad ad) {
    }
}

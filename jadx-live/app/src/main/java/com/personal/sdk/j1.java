package com.personal.sdk;

import android.app.Activity;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.RewardedVideoAdListener;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j1 implements RewardedVideoAdListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f1729a;
    public final /* synthetic */ RewardedVideoAd b;

    public j1(Activity activity, RewardedVideoAd rewardedVideoAd) {
        this.f1729a = activity;
        this.b = rewardedVideoAd;
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdClicked(Ad ad) {
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdLoaded(Ad ad) {
        FlowManage.isDismissInterstitialAdDialog(this.f1729a);
        MyFileApp.isInterstitialAdsShowing = true;
        this.b.show();
    }

    @Override // com.facebook.ads.AdListener
    public final void onError(Ad ad, AdError adError) {
        MyFileApp.isInterstitialAdsShowing = false;
        FlowManage.showFBInterAd(this.f1729a);
    }

    @Override // com.facebook.ads.AdListener
    public final void onLoggingImpression(Ad ad) {
    }

    @Override // com.facebook.ads.RewardedVideoAdListener
    public final void onRewardedVideoClosed() {
        MyFileApp.isInterstitialAdsShowing = false;
        FlowManage.isDismissInterstitialAdDialog(this.f1729a);
        FlowManage.MyCallBackMethod();
    }

    @Override // com.facebook.ads.RewardedVideoAdListener
    public final void onRewardedVideoCompleted() {
    }
}

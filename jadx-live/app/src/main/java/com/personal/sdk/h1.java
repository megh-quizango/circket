package com.personal.sdk;

import android.app.Activity;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.android.gms.ads.rewarded.ServerSideVerificationOptions;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h1 extends RewardedAdLoadCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f1725a;

    public h1(Activity activity) {
        this.f1725a = activity;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        MyFileApp.isInterstitialAdsShowing = false;
        FlowManage.rewardedAd = null;
        FlowManage.showAdmobInterAd(this.f1725a);
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdLoaded(RewardedAd rewardedAd) {
        Activity activity = this.f1725a;
        FlowManage.isDismissInterstitialAdDialog(activity);
        FlowManage.rewardedAd = rewardedAd;
        FlowManage.rewardedAd.setServerSideVerificationOptions(new ServerSideVerificationOptions.Builder().setCustomData("SAMPLE_CUSTOM_DATA_STRING").build());
        if (FlowManage.rewardedAd == null) {
            MyFileApp.isInterstitialAdsShowing = false;
            FlowManage.showAdmobInterAd(activity);
        } else {
            MyFileApp.isInterstitialAdsShowing = true;
            FlowManage.rewardedAd.show(activity, new d1());
            FlowManage.rewardedAd.setFullScreenContentCallback(new f1(this));
        }
    }
}

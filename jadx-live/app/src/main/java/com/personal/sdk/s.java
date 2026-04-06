package com.personal.sdk;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.FullScreenContentCallback;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class s extends FullScreenContentCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f1750a;

    public s(v vVar) {
        this.f1750a = vVar;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdDismissedFullScreenContent() {
        MyFileApp.isInterstitialAdsShowing = false;
        FlowManage.MyCallBackMethod();
        FlowManage.isBackAdsTimerStart();
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdFailedToShowFullScreenContent(AdError adError) {
        int iIntValue = Ad_SharedPref.getInteger(AdConstValue.FacebookFailToAdmob, 0).intValue();
        v vVar = this.f1750a;
        if (iIntValue != 1) {
            FlowManage.showBackFBInterAd(vVar.f1755a);
            return;
        }
        FlowManage.isDismissInterstitialAdDialog(vVar.f1755a);
        FlowManage.showCustomInterAd(vVar.f1755a);
        FlowManage.isBackAdsTimerStart();
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdShowedFullScreenContent() {
    }
}

package com.personal.sdk;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.FullScreenContentCallback;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends FullScreenContentCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f1706a;

    public a(d dVar) {
        this.f1706a = dVar;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdDismissedFullScreenContent() {
        MyFileApp.isInterstitialAdsShowing = false;
        FlowManage.MyCallBackMethod();
        FlowManage.isFrontAdsTimerStart();
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdFailedToShowFullScreenContent(AdError adError) {
        int iIntValue = Ad_SharedPref.getInteger(AdConstValue.FacebookFailToAdmob, 0).intValue();
        d dVar = this.f1706a;
        if (iIntValue != 1) {
            FlowManage.showFrontFBInterAd(dVar.f1714a);
            return;
        }
        FlowManage.isDismissInterstitialAdDialog(dVar.f1714a);
        FlowManage.showCustomInterAd(dVar.f1714a);
        FlowManage.isFrontAdsTimerStart();
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdShowedFullScreenContent() {
    }
}

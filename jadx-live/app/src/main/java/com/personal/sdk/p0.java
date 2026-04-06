package com.personal.sdk;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.FullScreenContentCallback;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class p0 extends FullScreenContentCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s0 f1745a;

    public p0(s0 s0Var) {
        this.f1745a = s0Var;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdDismissedFullScreenContent() {
        MyFileApp.isSplashAppOpenIsShowing = false;
        s0 s0Var = this.f1745a;
        r0.b(s0Var.f1751a);
        BaseSplashActivity.MySplashCallBack(s0Var.f1751a);
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdFailedToShowFullScreenContent(AdError adError) {
        MyFileApp.isSplashAppOpenIsShowing = false;
        s0 s0Var = this.f1745a;
        BaseSplashActivity.isLoadAndShowAdmobInterAdsFlow(s0Var.f1751a, s0Var.b);
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdShowedFullScreenContent() {
        MyFileApp.isSplashAppOpenIsShowing = true;
    }
}

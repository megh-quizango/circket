package com.personal.sdk;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.FullScreenContentCallback;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j0 extends FullScreenContentCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f1728a;

    public j0(m0 m0Var) {
        this.f1728a = m0Var;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdDismissedFullScreenContent() {
        MyFileApp.isSplashAppOpenIsShowing = false;
        m0 m0Var = this.f1728a;
        r0.b(m0Var.f1736a);
        BaseSplashActivity.MySplashCallBack(m0Var.f1736a);
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdFailedToShowFullScreenContent(AdError adError) {
        m0 m0Var = this.f1728a;
        BaseSplashActivity.isLoadAndShowAppOpenAds1(m0Var.f1736a, m0Var.b);
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdShowedFullScreenContent() {
        MyFileApp.isSplashAppOpenIsShowing = true;
    }
}

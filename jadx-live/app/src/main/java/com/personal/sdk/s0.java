package com.personal.sdk;

import android.app.Activity;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.appopen.AppOpenAd;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class s0 extends AppOpenAd.AppOpenAdLoadCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f1751a;
    public final /* synthetic */ getDataListner b;

    public s0(Activity activity, getDataListner getdatalistner) {
        this.f1751a = activity;
        this.b = getdatalistner;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        MyFileApp.isSplashAppOpenIsShowing = false;
        BaseSplashActivity.isLoadAndShowAdmobInterAdsFlow(this.f1751a, this.b);
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdLoaded(AppOpenAd appOpenAd) {
        AppOpenAd appOpenAd2 = appOpenAd;
        appOpenAd2.show(this.f1751a);
        appOpenAd2.setFullScreenContentCallback(new p0(this));
    }
}

package com.personal.sdk;

import android.app.Activity;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.appopen.AppOpenAd;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class m0 extends AppOpenAd.AppOpenAdLoadCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f1736a;
    public final /* synthetic */ getDataListner b;

    public m0(Activity activity, getDataListner getdatalistner) {
        this.f1736a = activity;
        this.b = getdatalistner;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        BaseSplashActivity.isLoadAndShowAppOpenAds1(this.f1736a, this.b);
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdLoaded(AppOpenAd appOpenAd) {
        AppOpenAd appOpenAd2 = appOpenAd;
        appOpenAd2.show(this.f1736a);
        appOpenAd2.setFullScreenContentCallback(new j0(this));
    }
}

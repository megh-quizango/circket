package com.personal.sdk;

import android.app.Activity;
import com.facebook.ads.NativeAdLayout;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends AdListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Activity f1730j;
    public final /* synthetic */ NativeAdLayout k;
    public final /* synthetic */ AdView l;
    public final /* synthetic */ FlowManage m;

    public k(FlowManage flowManage, Activity activity, NativeAdLayout nativeAdLayout, AdView adView) {
        this.m = flowManage;
        this.f1730j = activity;
        this.k = nativeAdLayout;
        this.l = adView;
    }

    @Override // com.google.android.gms.ads.AdListener, com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdClosed() {
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        FlowManage.preloadBanner = null;
        FlowManage.isBannerLoading = "failed";
        int iIntValue = Ad_SharedPref.getInteger(AdConstValue.FacebookFailToAdmob, 0).intValue();
        NativeAdLayout nativeAdLayout = this.k;
        Activity activity = this.f1730j;
        if (iIntValue == 1) {
            FlowManage.showMoreAppsCustomNativeAd(activity, nativeAdLayout, null, false, FlowManage.NATIVE_SMALL);
        } else {
            this.m.showFbBanner(activity, nativeAdLayout);
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdImpression() {
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdLoaded() {
        NativeAdLayout nativeAdLayout = this.k;
        nativeAdLayout.setVisibility(0);
        AdView adView = this.l;
        FlowManage.preloadBanner = adView;
        FlowManage.isBannerLoading = "showing";
        nativeAdLayout.removeAllViews();
        nativeAdLayout.addView(adView);
        FlowManage.preloadBanner = null;
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdOpened() {
    }
}

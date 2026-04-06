package com.personal.sdk;

import android.app.Activity;
import com.facebook.ads.NativeAdLayout;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b1 extends AdListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Activity f1710j;
    public final /* synthetic */ NativeAdLayout k;
    public final /* synthetic */ AdView l;
    public final /* synthetic */ FlowManage m;

    public b1(FlowManage flowManage, Activity activity, NativeAdLayout nativeAdLayout, AdView adView) {
        this.m = flowManage;
        this.f1710j = activity;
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
        this.m.showAdmobBannerFlow1(this.f1710j, this.k);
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

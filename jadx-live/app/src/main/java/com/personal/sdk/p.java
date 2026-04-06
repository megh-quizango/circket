package com.personal.sdk;

import android.app.Activity;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.AdListener;
import com.facebook.ads.AdView;
import com.facebook.ads.NativeAdLayout;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class p implements AdListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f1744a;
    public final /* synthetic */ NativeAdLayout b;
    public final /* synthetic */ AdView c;
    public final /* synthetic */ FlowManage d;

    public p(FlowManage flowManage, Activity activity, NativeAdLayout nativeAdLayout, AdView adView) {
        this.d = flowManage;
        this.f1744a = activity;
        this.b = nativeAdLayout;
        this.c = adView;
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdClicked(Ad ad) {
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdLoaded(Ad ad) {
        FlowManage.preloadBannerFb = this.c;
        NativeAdLayout nativeAdLayout = this.b;
        nativeAdLayout.setVisibility(0);
        FlowManage.isFbBannerLoading = "showing";
        nativeAdLayout.removeAllViews();
        nativeAdLayout.addView(FlowManage.preloadBannerFb);
        FlowManage.preloadBannerFb = null;
    }

    @Override // com.facebook.ads.AdListener
    public final void onError(Ad ad, AdError adError) {
        FlowManage.isFbBannerLoading = "Error";
        FlowManage.preloadBannerFb = null;
        int iIntValue = Ad_SharedPref.getInteger(AdConstValue.FacebookFailToAdmob, 0).intValue();
        NativeAdLayout nativeAdLayout = this.b;
        Activity activity = this.f1744a;
        if (iIntValue == 1) {
            this.d.showAdmobBanner(activity, nativeAdLayout);
        } else {
            FlowManage.showMoreAppsCustomNativeAd(activity, nativeAdLayout, null, false, FlowManage.NATIVE_SMALL);
        }
    }

    @Override // com.facebook.ads.AdListener
    public final void onLoggingImpression(Ad ad) {
    }
}

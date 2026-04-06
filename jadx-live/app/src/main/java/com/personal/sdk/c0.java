package com.personal.sdk;

import android.app.Activity;
import android.widget.ImageView;
import com.facebook.ads.NativeAdLayout;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 extends AdListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1712j;
    public final /* synthetic */ Activity k;
    public final /* synthetic */ NativeAdLayout l;
    public final /* synthetic */ ImageView m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ AdView o;
    public final /* synthetic */ FlowManage p;

    public c0(FlowManage flowManage, int i10, Activity activity, NativeAdLayout nativeAdLayout, ImageView imageView, boolean z10, AdView adView) {
        this.p = flowManage;
        this.f1712j = i10;
        this.k = activity;
        this.l = nativeAdLayout;
        this.m = imageView;
        this.n = z10;
        this.o = adView;
    }

    @Override // com.google.android.gms.ads.AdListener, com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdClosed() {
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        FlowManage.isNativeOrRectangleAdAlternative = true;
        FlowManage.isRectangleLoading = "failed";
        int i10 = FlowManage.NATIVE_BIG;
        int i11 = this.f1712j;
        if (i11 == i10) {
            FlowManage.preloadBigRectangle = null;
        } else if (i11 != FlowManage.NATIVE_MEDIUM && i11 == FlowManage.NATIVE_SMALL) {
            FlowManage.preloadSmallRectangle = null;
        } else {
            FlowManage.preloadMidRectangle = null;
        }
        int iIntValue = Ad_SharedPref.getInteger(AdConstValue.FacebookFailToAdmob, 0).intValue();
        boolean z10 = this.n;
        ImageView imageView = this.m;
        NativeAdLayout nativeAdLayout = this.l;
        Activity activity = this.k;
        if (iIntValue == 1) {
            FlowManage.showMoreAppsCustomNativeAd(activity, nativeAdLayout, imageView, z10, i11);
            return;
        }
        int i12 = FlowManage.NATIVE_BIG;
        int i13 = this.f1712j;
        if (i13 == i12) {
            this.p.showFBRectangleBigAd(this.k, this.l, this.m, this.n, i13);
        } else if (i13 == FlowManage.NATIVE_MEDIUM) {
            this.p.showFBRectangleMediumAd(this.k, this.l, this.m, this.n, i13);
        } else if (i13 == FlowManage.NATIVE_SMALL) {
            this.p.showFbBanner(activity, nativeAdLayout);
        } else {
            FlowManage.showMoreAppsCustomNativeAd(activity, nativeAdLayout, imageView, z10, i13);
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdImpression() {
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdLoaded() {
        FlowManage.isNativeOrRectangleAdAlternative = true;
        int i10 = FlowManage.NATIVE_BIG;
        AdView adView = this.o;
        int i11 = this.f1712j;
        if (i11 == i10) {
            FlowManage.preloadBigRectangle = adView;
        } else if (i11 != FlowManage.NATIVE_MEDIUM && i11 == FlowManage.NATIVE_SMALL) {
            FlowManage.preloadSmallRectangle = adView;
        } else {
            FlowManage.preloadMidRectangle = adView;
        }
        ImageView imageView = this.m;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        NativeAdLayout nativeAdLayout = this.l;
        nativeAdLayout.setVisibility(0);
        nativeAdLayout.removeAllViews();
        FlowManage.isRectangleLoading = "showing";
        nativeAdLayout.addView(adView);
        if (i11 == FlowManage.NATIVE_BIG) {
            FlowManage.preloadBigRectangle = null;
            return;
        }
        if (i11 == FlowManage.NATIVE_MEDIUM) {
            FlowManage.preloadMidRectangle = null;
        } else if (i11 == FlowManage.NATIVE_SMALL) {
            FlowManage.preloadSmallRectangle = null;
        } else {
            FlowManage.preloadMidRectangle = null;
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdOpened() {
    }
}

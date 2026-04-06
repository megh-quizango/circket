package com.personal.sdk;

import android.app.Activity;
import android.widget.ImageView;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeBannerAd;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n implements NativeAdListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f1738a;
    public final /* synthetic */ NativeAdLayout b;
    public final /* synthetic */ ImageView c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ NativeBannerAd f;
    public final /* synthetic */ FlowManage g;

    public n(FlowManage flowManage, Activity activity, NativeAdLayout nativeAdLayout, ImageView imageView, boolean z10, int i10, NativeBannerAd nativeBannerAd) {
        this.g = flowManage;
        this.f1738a = activity;
        this.b = nativeAdLayout;
        this.c = imageView;
        this.d = z10;
        this.e = i10;
        this.f = nativeBannerAd;
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdClicked(Ad ad) {
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdLoaded(Ad ad) {
        FlowManage.isNativeOrRectangleAdAlternative = false;
        NativeBannerAd nativeBannerAd = this.f;
        FlowManage.preloadNativeMediumFb = nativeBannerAd;
        this.g.PopulateMediumNativeAdViewFBInflate(this.f1738a, nativeBannerAd, this.b, this.c);
    }

    @Override // com.facebook.ads.AdListener
    public final void onError(Ad ad, AdError adError) {
        FlowManage.isNativeOrRectangleAdAlternative = false;
        FlowManage.isFbNativeMediumLoading = "Error";
        FlowManage.preloadNativeMediumFb = null;
        if (Ad_SharedPref.getInteger(AdConstValue.FacebookFailToAdmob, 0).intValue() == 1) {
            this.g.showAdmobNativeAd(this.f1738a, this.b, this.c, this.d, this.e);
        } else {
            FlowManage.showMoreAppsCustomNativeAd(this.f1738a, this.b, this.c, this.d, this.e);
        }
    }

    @Override // com.facebook.ads.AdListener
    public final void onLoggingImpression(Ad ad) {
    }

    @Override // com.facebook.ads.NativeAdListener
    public final void onMediaDownloaded(Ad ad) {
    }
}

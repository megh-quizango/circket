package com.personal.sdk;

import android.app.Activity;
import android.widget.ImageView;
import com.facebook.ads.NativeAdLayout;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g1 extends AdListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Activity f1722j;
    public final /* synthetic */ NativeAdLayout k;
    public final /* synthetic */ ImageView l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ int n;
    public final /* synthetic */ FlowManage o;

    public g1(FlowManage flowManage, Activity activity, NativeAdLayout nativeAdLayout, ImageView imageView, boolean z10, int i10) {
        this.o = flowManage;
        this.f1722j = activity;
        this.k = nativeAdLayout;
        this.l = imageView;
        this.m = z10;
        this.n = i10;
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        FlowManage.isNativeOrRectangleAdAlternative = false;
        FlowManage.isNativeLoading = "failed";
        FlowManage.preloadNative = null;
        int iIntValue = Ad_SharedPref.getInteger(AdConstValue.FacebookFailToAdmob, 0).intValue();
        boolean z10 = this.m;
        ImageView imageView = this.l;
        NativeAdLayout nativeAdLayout = this.k;
        Activity activity = this.f1722j;
        if (iIntValue == 1) {
            FlowManage.showMoreAppsCustomNativeAd(activity, nativeAdLayout, imageView, z10, this.n);
            return;
        }
        int i10 = FlowManage.NATIVE_BIG;
        int i11 = this.n;
        if (i11 == i10) {
            this.o.showFBNativeAd(this.f1722j, this.k, this.l, this.m, i11);
        } else if (i11 == FlowManage.NATIVE_MEDIUM) {
            this.o.showFBNativeMediumAd(this.f1722j, this.k, this.l, this.m, i11);
        } else if (i11 == FlowManage.NATIVE_SMALL) {
            this.o.showFbBanner(activity, nativeAdLayout);
        } else {
            FlowManage.showMoreAppsCustomNativeAd(activity, nativeAdLayout, imageView, z10, i11);
        }
    }
}

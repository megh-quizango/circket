package com.personal.sdk;

import android.app.Activity;
import android.widget.ImageView;
import com.facebook.ads.NativeAdLayout;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c1 extends AdListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Activity f1713j;
    public final /* synthetic */ NativeAdLayout k;
    public final /* synthetic */ ImageView l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ int n;
    public final /* synthetic */ FlowManage o;

    public c1(FlowManage flowManage, Activity activity, NativeAdLayout nativeAdLayout, ImageView imageView, boolean z10, int i10) {
        this.o = flowManage;
        this.f1713j = activity;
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
        this.o.showAdmobNativeFlow1(this.f1713j, this.k, this.l, this.m, this.n);
    }
}

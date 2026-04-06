package com.personal.sdk;

import android.app.Activity;
import android.graphics.Color;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import com.facebook.ads.NativeAdLayout;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e1 implements NativeAd.OnNativeAdLoadedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f1717a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ NativeAdLayout d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ FlowManage f;

    public e1(FlowManage flowManage, Activity activity, NativeAdLayout nativeAdLayout, ImageView imageView, boolean z10, int i10) {
        this.f = flowManage;
        this.f1717a = imageView;
        this.b = i10;
        this.c = activity;
        this.d = nativeAdLayout;
        this.e = z10;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd.OnNativeAdLoadedListener
    public final void onNativeAdLoaded(NativeAd nativeAd) {
        LinearLayout linearLayout;
        FlowManage.isNativeOrRectangleAdAlternative = false;
        FlowManage.preloadNative = nativeAd;
        ImageView imageView = this.f1717a;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        int i10 = FlowManage.NATIVE_BIG;
        int i11 = this.b;
        NativeAdLayout nativeAdLayout = this.d;
        Activity activity = this.c;
        if (i11 == i10) {
            linearLayout = (LinearLayout) activity.getLayoutInflater().inflate(R$layout.ad_layout_admob_big_native, (ViewGroup) nativeAdLayout, false);
            linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, (activity.getResources().getDisplayMetrics().heightPixels * FlowManage.isNativeHeight) / 100));
        } else if (i11 == FlowManage.NATIVE_MEDIUM) {
            linearLayout = (LinearLayout) activity.getLayoutInflater().inflate(R$layout.ad_layout_admob_medium_native, (ViewGroup) nativeAdLayout, false);
        } else if (i11 == FlowManage.NATIVE_SMALL) {
            linearLayout = (LinearLayout) activity.getLayoutInflater().inflate(R$layout.ad_layout_admob_small_native, (ViewGroup) nativeAdLayout, false);
        } else {
            linearLayout = (LinearLayout) activity.getLayoutInflater().inflate(R$layout.ad_layout_admob_big_native, (ViewGroup) nativeAdLayout, false);
            linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, (activity.getResources().getDisplayMetrics().heightPixels * FlowManage.isNativeHeight) / 100));
        }
        ((CardView) linearLayout.findViewById(R$id.adview_card)).setCardBackgroundColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_nativeBGColor, "FFFFFF")));
        this.f.populateNativeAdView(nativeAd, (NativeAdView) linearLayout.findViewById(R$id.adview), this.e, i11);
        nativeAdLayout.removeAllViews();
        nativeAdLayout.addView(linearLayout);
        FlowManage.isNativeLoading = "showing";
        FlowManage.preloadNative = null;
    }
}

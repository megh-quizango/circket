package com.instagram.common.viewpoint.core;

import android.widget.FrameLayout;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdLayout;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7C, reason: invalid class name */
/* JADX INFO: loaded from: assets.dex */
public final class C7C extends C2019hB {
    public InterfaceC1862ee A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 16 out of bounds for length 16
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:645)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A08(NativeAdLayout nativeAdLayout, C1990gi c1990gi, NativeAd nativeAd, C1454Vd c1454Vd) {
        C1684bk c1684bk = new C1684bk(c1990gi);
        MediaView mediaView = new MediaView(c1990gi);
        AdOptionsView adOptionsView = new AdOptionsView(c1990gi, nativeAd, nativeAdLayout);
        c1454Vd.A09(adOptionsView, 28);
        this.A00 = new F2(c1990gi, nativeAd, c1454Vd, UK.A0L(nativeAd.getInternalNativeAd()).A1C(), c1684bk, mediaView, adOptionsView);
        YB.A0N(nativeAdLayout, c1454Vd.A00());
        nativeAd.registerViewForInteraction(nativeAdLayout, mediaView, c1684bk, this.A00.getViewsForInteraction());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        nativeAdLayout.addView(this.A00.getView(), layoutParams);
    }

    @Override // com.instagram.common.viewpoint.core.C1360Rm, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A00.unregisterView();
    }
}

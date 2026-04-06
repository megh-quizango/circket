package com.instagram.common.viewpoint.core;

import android.view.View;
import com.facebook.ads.NativeAdLayout;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public abstract class AbstractC1600aO {
    public static C1595aJ A00(C1990gi c1990gi, boolean z10, AbstractC2155jd abstractC2155jd, VI vi, InterfaceC1531Yh interfaceC1531Yh, EnumC1598aM enumC1598aM, InterfaceC1596aK interfaceC1596aK, EnumC1601aP enumC1601aP) {
        return new C1595aJ(c1990gi, z10, abstractC2155jd, vi, interfaceC1531Yh, enumC1598aM, interfaceC1596aK, enumC1601aP);
    }

    public static C1595aJ A01(C1990gi c1990gi, boolean z10, AbstractC2155jd abstractC2155jd, VI vi, InterfaceC1531Yh interfaceC1531Yh, EnumC1598aM enumC1598aM, EnumC1601aP enumC1601aP) {
        return new C1595aJ(c1990gi, z10, abstractC2155jd, vi, interfaceC1531Yh, enumC1598aM, enumC1601aP);
    }

    public static C1599aN A02(C1990gi c1990gi, EnumC1598aM enumC1598aM, AbstractC2155jd abstractC2155jd) {
        return new C1599aN(c1990gi, enumC1598aM, abstractC2155jd);
    }

    public static C1608aW A03(C1990gi c1990gi, EnumC1598aM enumC1598aM, AbstractC2155jd abstractC2155jd, View view, YM ym, NativeAdLayout nativeAdLayout, InterfaceC1596aK interfaceC1596aK) {
        return new C1608aW(c1990gi, enumC1598aM, abstractC2155jd, view, ym, nativeAdLayout, interfaceC1596aK);
    }
}

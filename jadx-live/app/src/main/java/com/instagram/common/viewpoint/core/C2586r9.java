package com.instagram.common.viewpoint.core;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.r9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C2586r9 {
    public final InterfaceC2590rD A00;
    public final String A01;
    public final Collection<C2599rN> A02;
    public final Collection<C2599rN> A03;
    public final List<Rect> A04;

    public C2586r9(String str, InterfaceC2590rD interfaceC2590rD, List<Rect> rects, Collection<C2599rN> collection, Collection<C2599rN> collection2) {
        this.A01 = str;
        this.A00 = interfaceC2590rD;
        this.A04 = new ArrayList(rects);
        this.A02 = collection;
        this.A03 = collection2;
    }
}

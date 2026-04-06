package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ec, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C1019Ec implements Comparable<C1019Ec> {
    public final boolean A00;
    public final boolean A01;

    public C1019Ec(C2550qI c2550qI, int i10) {
        this.A00 = (c2550qI.A0H & 1) != 0;
        this.A01 = C09079h.A0S(i10, false);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C1019Ec c1019Ec) {
        return AbstractC2402ns.A01().A09(this.A01, c1019Ec.A01).A09(this.A00, c1019Ec.A00).A05();
    }
}

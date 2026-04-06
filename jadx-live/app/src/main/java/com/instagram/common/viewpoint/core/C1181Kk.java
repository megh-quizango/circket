package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C1181Kk implements Comparable<C1181Kk> {
    public final int A00;
    public final C1172Kb A01;

    public C1181Kk(int i10, C1172Kb c1172Kb) {
        this.A00 = i10;
        this.A01 = c1172Kb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C1181Kk c1181Kk) {
        return Integer.compare(this.A00, c1181Kk.A00);
    }
}

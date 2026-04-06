package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C2336mn implements HY {
    public final long A00;
    public final HX A01;

    public C2336mn(long j10) {
        this(j10, 0L);
    }

    public C2336mn(long j10, long j11) {
        this.A00 = j10;
        this.A01 = new HX(j11 == 0 ? HZ.A04 : new HZ(0L, j11));
    }

    @Override // com.instagram.common.viewpoint.core.HY
    public final long A7t() {
        return this.A00;
    }

    @Override // com.instagram.common.viewpoint.core.HY
    public final HX A91(long j10) {
        return this.A01;
    }

    @Override // com.instagram.common.viewpoint.core.HY
    public final boolean AAj() {
        return false;
    }
}

package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ni, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C2392ni implements InterfaceC1042Ez {
    public long A00;
    public long A01;
    public C2392ni A02;
    public C1041Ey A03;

    public C2392ni(long j10, int i10) {
        A02(j10, i10);
    }

    public final int A00(long j10) {
        return ((int) (j10 - this.A01)) + this.A03.A00;
    }

    public final C2392ni A01() {
        this.A03 = null;
        C2392ni c2392ni = this.A02;
        this.A02 = null;
        return c2392ni;
    }

    public final void A02(long j10, int i10) {
        AbstractC07743y.A08(this.A03 == null);
        this.A01 = j10;
        this.A00 = ((long) i10) + j10;
    }

    public final void A03(C1041Ey c1041Ey, C2392ni c2392ni) {
        this.A03 = c1041Ey;
        this.A02 = c2392ni;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1042Ez
    public final C1041Ey A6u() {
        return (C1041Ey) AbstractC07743y.A01(this.A03);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1042Ez
    public final C2392ni ACc() {
        if (this.A02 == null || this.A02.A03 == null) {
            return null;
        }
        return this.A02;
    }
}

package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.do, reason: invalid class name */
/* JADX INFO: loaded from: assets.dex */
public final class Cdo {
    public String A02;
    public String A03;
    public String A04;
    public final NY A06;
    public final C1260Nm A07;
    public final C1990gi A08;
    public C1248Na A01 = C1248Na.A01(null);
    public int A00 = 1000;
    public boolean A05 = false;

    public Cdo(C1990gi c1990gi, NY ny, C1260Nm c1260Nm) {
        this.A08 = c1990gi;
        this.A06 = ny;
        this.A07 = c1260Nm;
    }

    public final Cdo A09(int i10) {
        this.A00 = i10;
        return this;
    }

    public final Cdo A0A(C1248Na c1248Na) {
        this.A01 = c1248Na;
        return this;
    }

    public final Cdo A0B(String str) {
        this.A04 = str;
        return this;
    }

    public final Cdo A0C(String str) {
        this.A02 = str;
        return this;
    }

    public final Cdo A0D(String str) {
        this.A03 = str;
        return this;
    }

    public final Cdo A0E(boolean z10) {
        this.A05 = z10;
        return this;
    }

    public final C1813dq A0F() {
        return new C1813dq(this, null);
    }
}

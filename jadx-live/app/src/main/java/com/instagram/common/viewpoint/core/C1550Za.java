package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Za, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1550Za {
    public int A00;
    public YM A01;
    public InterfaceC1555Zf A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public final C1990gi A0B;
    public boolean A09 = true;
    public boolean A0A = true;
    public boolean A08 = true;
    public boolean A07 = true;
    public final boolean A0C = true;

    public C1550Za(C1990gi c1990gi, InterfaceC1555Zf interfaceC1555Zf) {
        this.A0B = c1990gi;
        this.A02 = interfaceC1555Zf;
    }

    public final C1550Za A0C(int i10) {
        this.A00 = i10;
        return this;
    }

    public final C1550Za A0D(YM ym) {
        this.A01 = ym;
        return this;
    }

    public final C1550Za A0E(String str) {
        this.A03 = str;
        return this;
    }

    public final C1550Za A0F(String str) {
        this.A04 = str;
        return this;
    }

    public final C1550Za A0G(String str) {
        this.A05 = str;
        return this;
    }

    public final C1550Za A0H(String str) {
        this.A06 = str;
        return this;
    }

    public final C1550Za A0I(boolean z10) {
        this.A08 = z10;
        return this;
    }

    public final C1550Za A0J(boolean z10) {
        this.A09 = z10;
        return this;
    }

    public final C1550Za A0K(boolean z10) {
        this.A0A = z10;
        return this;
    }

    public final C1551Zb A0L() {
        return new C1551Zb(this, null);
    }
}

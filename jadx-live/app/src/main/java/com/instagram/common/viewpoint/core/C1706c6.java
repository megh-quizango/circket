package com.instagram.common.viewpoint.core;

import android.view.View;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.c6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1706c6 {
    public boolean A00;
    public View A03;
    public AbstractC1242Mt A04;
    public VI A05;
    public UK A06;
    public InterfaceC1505Xh A07;
    public AbstractC1525Yb A08;
    public InterfaceC1810dm A09;
    public DZ A0A;
    public String A0B;
    public final View A0C;
    public final AbstractC2155jd A0D;
    public final C1990gi A0E;
    public final VA A0F;
    public final Y2 A0G;
    public final InterfaceC1531Yh A0H;
    public final C1935fp A0I;
    public int A02 = 0;
    public int A01 = 1;

    public C1706c6(C1990gi c1990gi, VA va2, InterfaceC1531Yh interfaceC1531Yh, AbstractC2155jd abstractC2155jd, View view, C1935fp c1935fp, Y2 y22) {
        this.A0E = c1990gi;
        this.A0F = va2;
        this.A0H = interfaceC1531Yh;
        this.A0D = abstractC2155jd;
        this.A0C = view;
        this.A0I = c1935fp;
        this.A0G = y22;
    }

    public final C1706c6 A0I(int i10) {
        this.A01 = i10;
        return this;
    }

    public final C1706c6 A0J(int i10) {
        this.A02 = i10;
        return this;
    }

    public final C1706c6 A0K(View view) {
        this.A03 = view;
        return this;
    }

    public final C1706c6 A0L(AbstractC1242Mt abstractC1242Mt) {
        this.A04 = abstractC1242Mt;
        return this;
    }

    public final C1706c6 A0M(VI vi) {
        this.A05 = vi;
        return this;
    }

    public final C1706c6 A0N(UK uk) {
        this.A06 = uk;
        return this;
    }

    public final C1706c6 A0O(InterfaceC1505Xh interfaceC1505Xh) {
        this.A07 = interfaceC1505Xh;
        return this;
    }

    public final C1706c6 A0P(AbstractC1525Yb abstractC1525Yb) {
        this.A08 = abstractC1525Yb;
        return this;
    }

    public final C1706c6 A0Q(InterfaceC1810dm interfaceC1810dm) {
        this.A09 = interfaceC1810dm;
        return this;
    }

    public final C1706c6 A0R(DZ dz) {
        this.A0A = dz;
        return this;
    }

    public final C1706c6 A0S(String str) {
        this.A0B = str;
        return this;
    }

    public final C1706c6 A0T(boolean z10) {
        this.A00 = z10;
        return this;
    }

    public final C1707c7 A0U() {
        return new C1707c7(this);
    }
}

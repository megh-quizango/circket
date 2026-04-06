package com.instagram.common.viewpoint.core;

import java.io.IOException;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public final class JQ {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public J1 A06;
    public JP A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public long[] A0E = new long[0];
    public int[] A0C = new int[0];
    public int[] A0B = new int[0];
    public long[] A0D = new long[0];
    public boolean[] A0G = new boolean[0];
    public boolean[] A0F = new boolean[0];
    public final C07974v A0H = new C07974v();

    public final long A00(int i10) {
        return this.A0D[i10];
    }

    public final void A01() {
        this.A01 = 0;
        this.A05 = 0L;
        this.A09 = false;
        this.A08 = false;
        this.A0A = false;
        this.A07 = null;
    }

    public final void A02(int i10) {
        this.A0H.A0d(i10);
        this.A08 = true;
        this.A0A = true;
    }

    public final void A03(int i10, int i11) {
        this.A01 = i10;
        this.A00 = i11;
        if (this.A0C.length < i10) {
            this.A0E = new long[i10];
            this.A0C = new int[i10];
        }
        if (this.A0B.length < i11) {
            int i12 = (i11 * 125) / 100;
            this.A0B = new int[i12];
            this.A0D = new long[i12];
            this.A0G = new boolean[i12];
            this.A0F = new boolean[i12];
        }
    }

    public final void A04(C07974v c07974v) {
        c07974v.A0k(this.A0H.A0l(), 0, this.A0H.A0A());
        this.A0H.A0f(0);
        this.A0A = false;
    }

    public final void A05(InterfaceC2341ms interfaceC2341ms) throws IOException {
        interfaceC2341ms.readFully(this.A0H.A0l(), 0, this.A0H.A0A());
        this.A0H.A0f(0);
        this.A0A = false;
    }

    public final boolean A06(int i10) {
        return this.A08 && this.A0F[i10];
    }
}

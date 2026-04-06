package com.instagram.common.viewpoint.core;

import android.os.Bundle;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C2544qC implements AnonymousClass24 {
    public final long A00;
    public final long A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;
    public static final C2544qC A06 = new C07472v().A0A();
    public static final AnonymousClass23<AW> A05 = new AnonymousClass23() { // from class: com.facebook.ads.redexgen.X.qD
        @Override // com.instagram.common.viewpoint.core.AnonymousClass23
        public final AnonymousClass24 A6f(Bundle bundle) {
            return new C07472v().A06(bundle.getLong(C2544qC.A01(0), 0L)).A05(bundle.getLong(C2544qC.A01(1), Long.MIN_VALUE)).A08(bundle.getBoolean(C2544qC.A01(2), false)).A07(bundle.getBoolean(C2544qC.A01(3), false)).A09(bundle.getBoolean(C2544qC.A01(4), false)).A0B();
        }
    };

    public C2544qC(C07472v c07472v) {
        this.A01 = c07472v.A01;
        this.A00 = c07472v.A00;
        this.A03 = c07472v.A03;
        this.A02 = c07472v.A02;
        this.A04 = c07472v.A04;
    }

    public static String A01(int i10) {
        return Integer.toString(i10, 36);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2544qC)) {
            return false;
        }
        C2544qC c2544qC = (C2544qC) obj;
        return this.A01 == c2544qC.A01 && this.A00 == c2544qC.A00 && this.A03 == c2544qC.A03 && this.A02 == c2544qC.A02 && this.A04 == c2544qC.A04;
    }

    public final int hashCode() {
        return (((((((((int) (this.A01 ^ (this.A01 >>> 32))) * 31) + ((int) (this.A00 ^ (this.A00 >>> 32)))) * 31) + (this.A03 ? 1 : 0)) * 31) + (this.A02 ? 1 : 0)) * 31) + (this.A04 ? 1 : 0);
    }
}

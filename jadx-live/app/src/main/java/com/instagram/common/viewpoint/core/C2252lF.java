package com.instagram.common.viewpoint.core;

import androidx.media3.common.C;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C2252lF implements L8 {
    public C2550qI A00;
    public AnonymousClass53 A01;
    public InterfaceC1097Hd A02;

    public C2252lF(String str) {
        this.A00 = new C07412p().A11(str).A14();
    }

    @EnsuresNonNull({"timestampAdjuster", "output"})
    private void A00() {
        AbstractC07743y.A02(this.A01);
    }

    @Override // com.instagram.common.viewpoint.core.L8
    public final void A5A(C07974v c07974v) {
        A00();
        long jA03 = this.A01.A03();
        long jA04 = this.A01.A04();
        if (jA03 == C.TIME_UNSET || jA04 == C.TIME_UNSET) {
            return;
        }
        if (jA04 != this.A00.A0M) {
            this.A00 = this.A00.A07().A0s(jA04).A14();
            this.A02.A6e(this.A00);
        }
        int iA07 = c07974v.A07();
        this.A02.AIr(c07974v, iA07);
        this.A02.AIu(jA03, 1, iA07, 0, null);
    }

    @Override // com.instagram.common.viewpoint.core.L8
    public final void AAA(AnonymousClass53 anonymousClass53, HA ha2, LG lg) {
        this.A01 = anonymousClass53;
        lg.A05();
        this.A02 = ha2.AKS(lg.A03(), 5);
        this.A02.A6e(this.A00);
    }
}

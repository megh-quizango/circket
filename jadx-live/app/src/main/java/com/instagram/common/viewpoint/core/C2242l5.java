package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.l5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C2242l5 implements L8 {
    public final C07964u A00 = new C07964u(new byte[4]);
    public final /* synthetic */ C2240l3 A01;

    public C2242l5(C2240l3 c2240l3) {
        this.A01 = c2240l3;
    }

    @Override // com.instagram.common.viewpoint.core.L8
    public final void A5A(C07974v c07974v) {
        int tableId = c07974v.A0I();
        if (tableId != 0) {
            return;
        }
        int tableId2 = c07974v.A0I();
        if ((tableId2 & 128) == 0) {
            return;
        }
        c07974v.A0g(6);
        int iA07 = c07974v.A07() / 4;
        for (int i10 = 0; i10 < iA07; i10++) {
            c07974v.A0h(this.A00, 4);
            int programCount = this.A00.A04(16);
            this.A00.A09(3);
            if (programCount == 0) {
                this.A00.A09(13);
            } else {
                int iA04 = this.A00.A04(13);
                if (this.A01.A0B.get(iA04) == null) {
                    this.A01.A0B.put(iA04, new C2246l9(new C2241l4(this.A01, iA04)));
                    C2240l3.A02(this.A01);
                }
            }
        }
        int secondHeaderByte = this.A01.A09;
        if (secondHeaderByte != 2) {
            this.A01.A0B.remove(0);
        }
    }

    @Override // com.instagram.common.viewpoint.core.L8
    public final void AAA(AnonymousClass53 anonymousClass53, HA ha2, LG lg) {
    }
}

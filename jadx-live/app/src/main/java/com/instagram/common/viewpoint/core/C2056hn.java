package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C2056hn implements RR {
    public final /* synthetic */ C7M A00;

    public C2056hn(C7M c7m) {
        this.A00 = c7m;
    }

    @Override // com.instagram.common.viewpoint.core.RR
    public final void AH9(RK rk, C1345Qx c1345Qx, C1345Qx c1345Qx2) {
        this.A00.A1l(rk, c1345Qx, c1345Qx2);
    }

    @Override // com.instagram.common.viewpoint.core.RR
    public final void AHB(RK rk, C1345Qx c1345Qx, C1345Qx c1345Qx2) {
        this.A00.A0r.A0Y(rk);
        this.A00.A1m(rk, c1345Qx, c1345Qx2);
    }

    @Override // com.instagram.common.viewpoint.core.RR
    public final void AHD(RK rk, C1345Qx c1345Qx, C1345Qx c1345Qx2) {
        rk.A0d(false);
        if (this.A00.A0C) {
            if (this.A00.A05.A0R(rk, rk, c1345Qx, c1345Qx2)) {
                this.A00.A1O();
            }
        } else {
            if (!this.A00.A05.A0Q(rk, c1345Qx, c1345Qx2)) {
                return;
            }
            this.A00.A1O();
        }
    }

    @Override // com.instagram.common.viewpoint.core.RR
    public final void AKZ(RK rk) {
        this.A00.A06.A1F(rk.A0H, this.A00.A0r);
    }
}

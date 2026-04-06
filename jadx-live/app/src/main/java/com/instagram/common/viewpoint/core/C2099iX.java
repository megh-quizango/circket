package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.iX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C2099iX implements OR {
    public final /* synthetic */ C2100iY A00;
    public final /* synthetic */ C2097iV A01;

    public C2099iX(C2097iV c2097iV, C2100iY c2100iY) {
        this.A01 = c2097iV;
        this.A00 = c2100iY;
    }

    @Override // com.instagram.common.viewpoint.core.OR
    public final OQ A5S(OE oe, AbstractC2110ik abstractC2110ik, OL ol) {
        return new C2096iU(this.A00.A05(), this.A00, oe, ol);
    }
}

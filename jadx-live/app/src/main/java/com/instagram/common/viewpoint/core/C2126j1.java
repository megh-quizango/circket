package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.j1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C2126j1 extends AbstractRunnableC1477Wc {
    public final /* synthetic */ AbstractC2125j0 A00;
    public final /* synthetic */ C1462Vm A01;

    public C2126j1(AbstractC2125j0 abstractC2125j0, C1462Vm c1462Vm) {
        this.A00 = abstractC2125j0;
        this.A01 = c1462Vm;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractRunnableC1477Wc
    public final void A07() {
        this.A00.A0B.A0F().A5g(this.A01.A03().getErrorCode(), this.A01.A04());
        if (this.A00.A07 != null) {
            this.A00.A07.A0G(this.A01);
        }
    }
}

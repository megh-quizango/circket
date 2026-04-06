package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C2191kD extends AbstractRunnableC1477Wc {
    public final /* synthetic */ N8 A00;

    public C2191kD(N8 n82) {
        this.A00 = n82;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractRunnableC1477Wc
    public final void A07() {
        this.A00.A07();
        this.A00.A02.A06();
        this.A00.A05.countDown();
    }
}

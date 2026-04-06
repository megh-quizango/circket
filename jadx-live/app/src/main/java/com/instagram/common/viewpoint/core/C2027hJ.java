package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C2027hJ extends AbstractRunnableC1477Wc {
    public final /* synthetic */ C2026hI A00;
    public final /* synthetic */ AnonymousClass62 A01;

    public C2027hJ(C2026hI c2026hI, AnonymousClass62 anonymousClass62) {
        this.A00 = c2026hI;
        this.A01 = anonymousClass62;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractRunnableC1477Wc
    public final void A07() {
        this.A01.setAdViewabilityChecker(this.A00.A02.A1G());
        this.A00.A02.A1o(true, true);
    }
}

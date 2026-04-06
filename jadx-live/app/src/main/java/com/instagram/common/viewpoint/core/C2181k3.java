package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.k3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C2181k3 extends AbstractRunnableC1477Wc {
    public final /* synthetic */ C2180k2 A00;
    public final /* synthetic */ AnonymousClass62 A01;

    public C2181k3(C2180k2 c2180k2, AnonymousClass62 anonymousClass62) {
        this.A00 = c2180k2;
        this.A01 = anonymousClass62;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractRunnableC1477Wc
    public final void A07() {
        this.A00.A00.A0A();
        if (this.A00.A00.A0B != null) {
            this.A01.setAdViewabilityChecker(this.A00.A00.A0B);
            this.A00.A00.A0B.A0U();
        }
    }
}

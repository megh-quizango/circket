package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ep, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1032Ep extends AbstractRunnableC1477Wc {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C1027Ek A02;

    public C1032Ep(C1027Ek c1027Ek, int i10, int i11) {
        this.A02 = c1027Ek;
        this.A00 = i10;
        this.A01 = i11;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractRunnableC1477Wc
    public final void A07() {
        this.A02.A0C.A02(new C1015Dy(this.A00, this.A01));
    }
}

package com.instagram.common.viewpoint.core;

import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.it, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C2118it extends AbstractRunnableC1477Wc {
    public final /* synthetic */ C08767w A00;
    public final /* synthetic */ O8 A01;
    public final /* synthetic */ C08547a A02;

    public C2118it(C08547a c08547a, O8 o82, C08767w c08767w) {
        this.A02 = c08547a;
        this.A01 = o82;
        this.A00 = c08767w;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractRunnableC1477Wc
    public final void A07() {
        this.A02.A0T(this.A01);
        this.A02.A0Q(this.A00);
        this.A02.A00 = null;
        AdErrorType adErrorType = AdErrorType.RV_AD_TIMEOUT;
        this.A02.A0B.A0F().A5g(adErrorType.getErrorCode(), adErrorType.getDefaultErrorMessage());
        this.A02.A07.A0G(new C1462Vm(adErrorType, ""));
    }
}

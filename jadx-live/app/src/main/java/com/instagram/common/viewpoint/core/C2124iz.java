package com.instagram.common.viewpoint.core;

import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.iz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C2124iz extends AbstractRunnableC1477Wc {
    public final /* synthetic */ C2177jz A00;
    public final /* synthetic */ O8 A01;
    public final /* synthetic */ C08637j A02;

    public C2124iz(C08637j c08637j, O8 o82, C2177jz c2177jz) {
        this.A02 = c08637j;
        this.A01 = o82;
        this.A00 = c2177jz;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractRunnableC1477Wc
    public final void A07() {
        this.A02.A0T(this.A01);
        this.A02.A0Q(this.A00);
        this.A02.A00 = null;
        C1462Vm c1462VmA00 = C1462Vm.A00(AdErrorType.INTERSTITIAL_AD_TIMEOUT);
        this.A02.A0B.A0F().A5g(c1462VmA00.A03().getErrorCode(), c1462VmA00.A04());
        this.A02.A07.A0G(c1462VmA00);
    }
}

package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C1503Xf implements ViewpointAction<C1447Uw, V1> {
    public XM A00;

    public C1503Xf(XM xm) {
        this.A00 = xm;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.rN != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    @Override // com.instagram.common.viewpoint.core.ViewpointAction
    public final void A6R(C2599rN<C1447Uw, V1> c2599rN, InterfaceC2590rD interfaceC2590rD) {
        switch (interfaceC2590rD.A9U(c2599rN)) {
            case A02:
            case A04:
                this.A00.A02(c2599rN, interfaceC2590rD);
                break;
        }
    }
}

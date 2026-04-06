package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public class W2 implements InterfaceC1646b8 {
    public final /* synthetic */ C1474Vz A00;

    public W2(C1474Vz c1474Vz) {
        this.A00 = c1474Vz;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1646b8
    public final void AE7(C1645b7 c1645b7) {
        this.A00.A0G.set(c1645b7.A00() != null);
        if (this.A00.A0H.get() && this.A00.A05 != null) {
            this.A00.A05.AFB(c1645b7.A00() != null);
        }
    }
}

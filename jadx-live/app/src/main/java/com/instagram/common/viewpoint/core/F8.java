package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public class F8 implements InterfaceC1960gE {
    public final /* synthetic */ C1858ea A00;

    public F8(C1858ea c1858ea) {
        this.A00 = c1858ea;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1960gE
    public final void AHA() {
        if (this.A00.A02 != null) {
            this.A00.A02.A4j(this.A00.A03.A94());
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1960gE
    public final void AHC(C1962gG c1962gG) {
        if (this.A00.A02 == null) {
            return;
        }
        if (c1962gG == null || !c1962gG.A00()) {
            this.A00.A01.A0F().ABv();
            this.A00.A02.A4j(this.A00.A03.A94());
        } else {
            this.A00.A01.A0F().ABw();
            this.A00.A02.A4j(this.A00.A03.A95());
        }
    }
}

package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1155Jk implements InterfaceC1632au {
    public final /* synthetic */ C1153Ji A00;

    public C1155Jk(C1153Ji c1153Ji) {
        this.A00 = c1153Ji;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1632au
    public final void ADO() {
        this.A00.A0q(false);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1632au
    public final void AF0() {
        if (C1440Up.A15(this.A00.getAdContextWrapper())) {
            this.A00.A0M();
        }
    }
}

package com.instagram.common.viewpoint.core;

import java.lang.ref.WeakReference;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ke, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1175Ke implements InterfaceC1646b8 {
    public final WeakReference<C6M> A00;

    public C1175Ke(C6M c6m) {
        this.A00 = new WeakReference<>(c6m);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1646b8
    public final void AE7(C1645b7 c1645b7) {
        C6M c6m = this.A00.get();
        if (c6m != null) {
            c6m.A04 = c1645b7.A00() != null;
            c6m.A02();
        }
    }
}

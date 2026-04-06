package com.instagram.common.viewpoint.core;

import java.lang.ref.WeakReference;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1150Jf implements InterfaceC1646b8 {
    public final WeakReference<AnonymousClass67> A00;

    public C1150Jf(AnonymousClass67 anonymousClass67) {
        this.A00 = new WeakReference<>(anonymousClass67);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1646b8
    public final void AE7(C1645b7 c1645b7) {
        AnonymousClass67 anonymousClass67 = this.A00.get();
        if (anonymousClass67 != null) {
            anonymousClass67.A06 = c1645b7.A00() != null;
            anonymousClass67.A02();
        }
    }
}

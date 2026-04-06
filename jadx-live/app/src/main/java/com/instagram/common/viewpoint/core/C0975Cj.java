package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C0975Cj implements InterfaceC1977gV {
    @Override // com.instagram.common.viewpoint.core.InterfaceC1977gV
    public final long A5m() {
        return System.nanoTime();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1977gV
    public final void AK4(Object obj, long j10) throws InterruptedException {
        obj.wait(j10);
    }
}

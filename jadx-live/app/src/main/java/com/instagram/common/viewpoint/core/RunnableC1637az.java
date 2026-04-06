package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.az, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class RunnableC1637az implements Runnable {
    public final /* synthetic */ C1638b0 A00;
    public final /* synthetic */ InterfaceC1639b1 A01;

    public RunnableC1637az(C1638b0 c1638b0, InterfaceC1639b1 interfaceC1639b1) {
        this.A00 = c1638b0;
        this.A01 = interfaceC1639b1;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (WU.A02(this)) {
            return;
        }
        try {
            this.A01.ACz();
        } catch (Throwable th) {
            WU.A00(th, this);
        }
    }
}

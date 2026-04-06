package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ds, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class RunnableC1815ds implements Runnable {
    public final /* synthetic */ GS A00;

    public RunnableC1815ds(GS gs) {
        this.A00 = gs;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (WU.A02(this)) {
            return;
        }
        try {
            this.A00.A00.A0H(VH.A0b);
        } catch (Throwable th) {
            WU.A00(th, this);
        }
    }
}

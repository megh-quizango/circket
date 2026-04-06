package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class RunnableC1786dO implements Runnable {
    public final /* synthetic */ C5S A00;

    public RunnableC1786dO(C5S c5s) {
        this.A00 = c5s;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (WU.A02(this)) {
            return;
        }
        try {
            this.A00.A08 = true;
            this.A00.A0P.AFw(true);
        } catch (Throwable th) {
            WU.A00(th, this);
        }
    }
}

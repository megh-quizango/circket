package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class RunnableC1804dg implements Runnable {
    public final /* synthetic */ AnonymousClass55 A00;

    public RunnableC1804dg(AnonymousClass55 anonymousClass55) {
        this.A00 = anonymousClass55;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (WU.A02(this)) {
            return;
        }
        try {
            this.A00.A0B = true;
            this.A00.A0Z.AFw(true);
        } catch (Throwable th) {
            WU.A00(th, this);
        }
    }
}

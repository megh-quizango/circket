package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class RunnableC1310Pl implements Runnable {
    public final /* synthetic */ Pv A00;

    public RunnableC1310Pl(Pv pv) {
        this.A00 = pv;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.setScrollState(0);
        this.A00.A0f();
    }
}

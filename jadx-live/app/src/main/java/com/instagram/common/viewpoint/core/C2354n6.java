package com.instagram.common.viewpoint.core;

import java.util.concurrent.Executor;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.n6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C2354n6 implements InterfaceExecutorC1044Fb {
    public final /* synthetic */ AnonymousClass49 A00;
    public final /* synthetic */ Executor A01;

    public C2354n6(Executor executor, AnonymousClass49 anonymousClass49) {
        this.A01 = executor;
        this.A00 = anonymousClass49;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceExecutorC1044Fb
    public final void AHb() {
        this.A00.A39(this.A01);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.A01.execute(runnable);
    }
}

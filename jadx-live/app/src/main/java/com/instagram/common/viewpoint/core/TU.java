package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public class TU implements Runnable {
    public final /* synthetic */ RuntimeException A00;

    public TU(RuntimeException runtimeException) {
        this.A00 = runtimeException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        throw this.A00;
    }
}

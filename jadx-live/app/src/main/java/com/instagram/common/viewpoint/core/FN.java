package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public final class FN implements Runnable {
    public final FM A00;

    public FN(FM fm) {
        this.A00 = fm;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (WU.A02(this)) {
            return;
        }
        try {
            this.A00.AEj();
        } catch (Throwable th) {
            WU.A00(th, this);
        }
    }
}

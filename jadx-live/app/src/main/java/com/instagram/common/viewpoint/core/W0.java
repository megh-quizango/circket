package com.instagram.common.viewpoint.core;

import java.lang.ref.WeakReference;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public class W0 implements VV {
    public WeakReference<UK> A00;

    public W0(UK uk) {
        this.A00 = new WeakReference<>(uk);
    }

    @Override // com.instagram.common.viewpoint.core.VV
    public final void AFB(boolean z10) {
        if (this.A00.get() != null) {
            this.A00.get().A1o(z10, false);
        }
    }
}

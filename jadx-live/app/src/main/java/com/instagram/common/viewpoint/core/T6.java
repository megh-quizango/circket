package com.instagram.common.viewpoint.core;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public final class T6 {
    public final AtomicBoolean A00 = new AtomicBoolean(false);

    public final void A00(boolean z10) {
        this.A00.set(z10);
    }

    public final boolean A01() {
        return this.A00.get();
    }
}

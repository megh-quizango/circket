package com.instagram.common.viewpoint.core;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public final class F4 {
    public final CopyOnWriteArrayList<F3> A00 = new CopyOnWriteArrayList<>();

    public final void A00(int i10, long j10, long j11) {
        Iterator<F3> it = this.A00.iterator();
        if (it.hasNext()) {
            it.next();
            F3.A02(null);
            throw null;
        }
    }
}

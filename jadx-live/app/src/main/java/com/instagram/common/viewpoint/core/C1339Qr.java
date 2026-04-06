package com.instagram.common.viewpoint.core;

import android.database.Observable;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1339Qr extends Observable<AbstractC1340Qs> {
    public final void A00() {
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC1340Qs) this.mObservers.get(size)).A00();
        }
    }
}

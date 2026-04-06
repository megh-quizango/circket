package com.instagram.common.viewpoint.core;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.es, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C1876es extends ContentObserver {
    public final EF A00;

    public C1876es(Handler handler, EF ef) {
        super(handler);
        this.A00 = ef;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        return false;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        this.A00.A0f();
    }
}

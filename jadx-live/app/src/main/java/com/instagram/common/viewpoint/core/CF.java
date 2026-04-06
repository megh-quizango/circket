package com.instagram.common.viewpoint.core;

import android.os.SystemClock;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public final class CF implements InterfaceC2046hc {
    public static final CF A00 = new CF();

    public static CF A00() {
        return A00;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2046hc
    public final long ACf() {
        return SystemClock.elapsedRealtime();
    }
}

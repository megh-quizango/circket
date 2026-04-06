package com.instagram.common.viewpoint.core;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C2492pL implements AnonymousClass45 {
    @Override // com.instagram.common.viewpoint.core.AnonymousClass45
    public final C2490pJ A5P(Looper looper, Handler.Callback callback) {
        return new C2490pJ(new Handler(looper, callback));
    }

    @Override // com.instagram.common.viewpoint.core.AnonymousClass45
    public final long A6J() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.instagram.common.viewpoint.core.AnonymousClass45
    public final long AKe() {
        return SystemClock.uptimeMillis();
    }
}

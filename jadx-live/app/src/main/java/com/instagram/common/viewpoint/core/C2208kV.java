package com.instagram.common.viewpoint.core;

import androidx.media3.datasource.cache.CacheDataSink;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C2208kV implements C5V {
    public MP A02;
    public long A01 = CacheDataSink.DEFAULT_FRAGMENT_SIZE;
    public int A00 = CacheDataSink.DEFAULT_BUFFER_SIZE;

    public final C2208kV A00(MP mp) {
        this.A02 = mp;
        return this;
    }

    @Override // com.instagram.common.viewpoint.core.C5V
    public final C2207kU A5H() {
        return new C2207kU((MP) AbstractC07743y.A01(this.A02), this.A01, this.A00);
    }
}

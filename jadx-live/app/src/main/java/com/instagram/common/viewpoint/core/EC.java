package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public abstract class EC extends UL {
    public float A00;
    public long A01;
    public long A02;
    public long A03;

    public EC(long j10, long j11, long j12, float f) {
        this.A03 = j10;
        this.A01 = j11;
        this.A02 = j12;
        this.A00 = f;
    }

    public final float A00() {
        return this.A00;
    }

    public final long A01() {
        return this.A01;
    }

    public final long A02() {
        return this.A02;
    }

    public final long A03() {
        return this.A03;
    }
}

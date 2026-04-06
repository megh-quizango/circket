package com.instagram.common.viewpoint.core;

import java.util.Objects;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C2331mi extends H2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2331mi(final HJ hj, int i10, long j10, long j11) {
        super(new InterfaceC1091Gx() { // from class: com.facebook.ads.redexgen.X.mk
            @Override // com.instagram.common.viewpoint.core.InterfaceC1091Gx
            public final long AKQ(long j12) {
                return hj.A07(j12);
            }
        }, new C2332mj(hj, i10), hj.A06(), 0L, hj.A09, j10, j11, hj.A05(), Math.max(6, hj.A06));
        Objects.requireNonNull(hj);
    }
}

package com.instagram.common.viewpoint.core;

import java.io.IOException;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public final class LO {
    public final int A00;
    public final long A01;

    public LO(int i10, long j10) {
        this.A00 = i10;
        this.A01 = j10;
    }

    public static LO A00(InterfaceC2341ms interfaceC2341ms, C07974v c07974v) throws IOException {
        interfaceC2341ms.AGt(c07974v.A0l(), 0, 8);
        c07974v.A0f(0);
        int iA0C = c07974v.A0C();
        long size = c07974v.A0O();
        return new LO(iA0C, size);
    }
}

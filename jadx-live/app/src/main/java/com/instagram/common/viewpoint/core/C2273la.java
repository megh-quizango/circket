package com.instagram.common.viewpoint.core;

import java.util.Collections;
import java.util.List;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.la, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C2273la implements InterfaceC1154Jj {
    public final List<C2500pT> A00;

    public C2273la(List<C2500pT> list) {
        this.A00 = Collections.unmodifiableList(list);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1154Jj
    public final List<C2500pT> A7X(long j10) {
        return j10 >= 0 ? this.A00 : Collections.emptyList();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1154Jj
    public final long A83(int i10) {
        AbstractC07743y.A07(i10 == 0);
        return 0L;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1154Jj
    public final int A84() {
        return 1;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1154Jj
    public final int A8a(long j10) {
        return j10 < 0 ? 0 : -1;
    }
}

package com.instagram.common.viewpoint.core;

import java.io.File;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C2232kv implements LU<String> {
    @Override // com.instagram.common.viewpoint.core.LU
    public final LT<String> A3x(File file, InterfaceC1209Lm interfaceC1209Lm) {
        String strA05 = AbstractC1210Ln.A05(file);
        return new LT<>(strA05 != null, strA05);
    }

    @Override // com.instagram.common.viewpoint.core.LU
    public final void A5D(File file, InterfaceC1209Lm interfaceC1209Lm) {
    }
}

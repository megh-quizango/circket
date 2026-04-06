package com.instagram.common.viewpoint.core;

import java.io.File;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C2233kw implements LU<File> {
    @Override // com.instagram.common.viewpoint.core.LU
    public final LT<File> A3x(File file, InterfaceC1209Lm interfaceC1209Lm) {
        if (file.exists()) {
            return new LT<>(true, file);
        }
        return new LT<>(false, null);
    }

    @Override // com.instagram.common.viewpoint.core.LU
    public final void A5D(File file, InterfaceC1209Lm interfaceC1209Lm) {
    }
}

package com.instagram.common.viewpoint.core;

import java.util.Map;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public abstract class AbstractC1688bo implements TB {
    public final T8 A00;

    public AbstractC1688bo(T8 t82) {
        this.A00 = t82;
    }

    @Override // com.instagram.common.viewpoint.core.TB
    public final Map<String, String> A5a() {
        return U8.A01(this.A00);
    }

    @Override // com.instagram.common.viewpoint.core.TB
    public final Map<String, String> A6w() {
        return C1412Tn.A02();
    }

    @Override // com.instagram.common.viewpoint.core.TB
    public final String A8L() {
        return C1412Tn.A00();
    }

    @Override // com.instagram.common.viewpoint.core.TB
    public final String A8N() {
        return SZ.A00().A03();
    }

    @Override // com.instagram.common.viewpoint.core.TB
    public final boolean AAU() {
        return X0.A00().A03();
    }
}

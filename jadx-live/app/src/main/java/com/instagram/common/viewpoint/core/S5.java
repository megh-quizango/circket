package com.instagram.common.viewpoint.core;

import com.facebook.ads.internal.api.NativeAdViewTypeApi;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public final class S5 implements NativeAdViewTypeApi {
    public final EnumC1455Ve A00;

    public S5(int i10) {
        this.A00 = EnumC1455Ve.A00(i10);
    }

    @Override // com.facebook.ads.internal.api.NativeAdViewTypeApi
    public final int getHeight() {
        return this.A00.A04();
    }

    @Override // com.facebook.ads.internal.api.NativeAdViewTypeApi
    public final int getValue() {
        return this.A00.A05();
    }

    @Override // com.facebook.ads.internal.api.NativeAdViewTypeApi
    public final int getWidth() {
        return this.A00.A06();
    }
}

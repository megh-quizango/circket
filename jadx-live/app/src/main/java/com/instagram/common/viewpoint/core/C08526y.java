package com.instagram.common.viewpoint.core;

import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6y, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C08526y implements InterfaceC1420Tv {
    public NativeAdBase A00;
    public NativeAdListener A01;

    public C08526y(NativeAdListener nativeAdListener, NativeAdBase nativeAdBase) {
        this.A01 = nativeAdListener;
        this.A00 = nativeAdBase;
    }

    @Override // com.instagram.common.viewpoint.core.VP
    public final void ACm() {
        WT.A00(new C1415Tq(this));
    }

    @Override // com.instagram.common.viewpoint.core.VP
    public final void ACq() {
        WT.A00(new C1416Tr(this));
    }

    @Override // com.instagram.common.viewpoint.core.VP
    public final void ADp(C1462Vm c1462Vm) {
        WT.A00(new C1418Tt(this, c1462Vm));
    }

    @Override // com.instagram.common.viewpoint.core.VP
    public final void AEl() {
        WT.A00(new C1414Tp(this));
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1420Tv
    public final void AEq() {
        WT.A00(new C1417Ts(this));
    }
}

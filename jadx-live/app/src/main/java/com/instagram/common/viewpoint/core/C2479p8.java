package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.p8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C2479p8 implements C5Y {
    public final InterfaceC08215t A00;

    public C2479p8() {
        this(null);
    }

    public C2479p8(InterfaceC08215t interfaceC08215t) {
        this.A00 = interfaceC08215t;
    }

    @Override // com.instagram.common.viewpoint.core.C5Y
    public final InterfaceC2486pF A5I() {
        C07111j c07111j = new C07111j();
        if (this.A00 != null) {
            c07111j.A43(this.A00);
        }
        return c07111j;
    }
}

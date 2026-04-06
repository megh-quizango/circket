package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public abstract class AbstractC1114Hu {
    public final InterfaceC1097Hd A00;

    public abstract boolean A0B(C07974v c07974v) throws C3K;

    public abstract boolean A0C(C07974v c07974v, long j10) throws C3K;

    public AbstractC1114Hu(InterfaceC1097Hd interfaceC1097Hd) {
        this.A00 = interfaceC1097Hd;
    }

    public final boolean A00(C07974v c07974v, long j10) throws C3K {
        return A0B(c07974v) && A0C(c07974v, j10);
    }
}

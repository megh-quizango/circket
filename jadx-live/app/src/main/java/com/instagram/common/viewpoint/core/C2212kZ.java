package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C2212kZ implements InterfaceC1220Lx {
    public final InterfaceC1217Lu A00;

    public C2212kZ(InterfaceC1217Lu interfaceC1217Lu) {
        this.A00 = interfaceC1217Lu;
    }

    public final InterfaceC1217Lu A00() {
        return this.A00;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1220Lx
    public final C8J ACL() {
        return new C8J(this);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1220Lx
    public final C2216kd ACM() {
        return new C2216kd(this);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1220Lx
    public final C2216kd ACN(String str) {
        return new C2216kd(this, str);
    }
}

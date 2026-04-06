package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1046Fd implements InterfaceC1358Rk {
    public final /* synthetic */ C1352Re A00;
    public final /* synthetic */ C4T A01;

    public C1046Fd(C4T c4t, C1352Re c1352Re) {
        this.A01 = c4t;
        this.A00 = c1352Re;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1358Rk
    public final boolean AAI() {
        if (!this.A01.A0i()) {
            if (this.A01.A0j()) {
                return true;
            }
            return this.A01.A0k();
        }
        this.A01.A0h(this.A00);
        return true;
    }
}

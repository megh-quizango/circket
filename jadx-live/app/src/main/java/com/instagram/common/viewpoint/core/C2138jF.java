package com.instagram.common.viewpoint.core;

import com.facebook.ads.AdError;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C2138jF implements SM {
    public final /* synthetic */ AbstractC2155jd A00;
    public final /* synthetic */ InterfaceC1267Nt A01;
    public final /* synthetic */ C1268Nu A02;
    public final /* synthetic */ C1990gi A03;
    public final /* synthetic */ boolean A04;

    public C2138jF(C1268Nu c1268Nu, C1990gi c1990gi, boolean z10, AbstractC2155jd abstractC2155jd, InterfaceC1267Nt interfaceC1267Nt) {
        this.A02 = c1268Nu;
        this.A03 = c1990gi;
        this.A04 = z10;
        this.A00 = abstractC2155jd;
        this.A01 = interfaceC1267Nt;
    }

    @Override // com.instagram.common.viewpoint.core.SM
    public final void ACx() {
        if (C1440Up.A1q(this.A03) && this.A04) {
            this.A02.A02.add(AbstractC1775dD.A01(this.A03, this.A00, 1, new C2139jG(this)));
        } else {
            this.A01.ACp();
        }
    }

    @Override // com.instagram.common.viewpoint.core.SM
    public final void ACy() {
        this.A01.ACo(AdError.CACHE_ERROR);
    }
}

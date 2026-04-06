package com.instagram.common.viewpoint.core;

import com.facebook.ads.AdError;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C2169jr implements SM {
    public final /* synthetic */ C08767w A00;
    public final /* synthetic */ boolean A01;

    public C2169jr(C08767w c08767w, boolean z10) {
        this.A00 = c08767w;
        this.A01 = z10;
    }

    @Override // com.instagram.common.viewpoint.core.SM
    public final void ACx() {
        if (!C1440Up.A1t(this.A00.A04) || !this.A01) {
            this.A00.A0C.set(true);
            this.A00.A01.AFm(this.A00);
        } else {
            this.A00.A06 = AbstractC1775dD.A01(this.A00.A04, (C08657l) this.A00.A03, 0, new C2170js(this));
        }
    }

    @Override // com.instagram.common.viewpoint.core.SM
    public final void ACy() {
        this.A00.A01.AFp(this.A00, AdError.CACHE_ERROR);
    }
}

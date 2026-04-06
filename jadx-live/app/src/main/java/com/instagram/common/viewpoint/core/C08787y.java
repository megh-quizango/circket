package com.instagram.common.viewpoint.core;

import com.facebook.ads.AdError;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7y, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C08787y extends AbstractC2129j4 {
    public final /* synthetic */ C08767w A00;
    public final /* synthetic */ AbstractC2159jh A01;
    public final /* synthetic */ C08657l A02;
    public final /* synthetic */ boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08787y(C08767w c08767w, boolean z10, boolean z11, C08657l c08657l, AbstractC2159jh abstractC2159jh) {
        super(z10);
        this.A00 = c08767w;
        this.A03 = z11;
        this.A02 = c08657l;
        this.A01 = abstractC2159jh;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2129j4
    public final void A00() {
        this.A00.A01.AFp(this.A01, AdError.CACHE_ERROR);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2129j4
    public final void A01(boolean z10) {
        if (!C1440Up.A1t(this.A00.A04) || !this.A03) {
            if (this.A00.A05 == WK.A0J) {
                this.A00.A04.A0F().AER();
            }
            this.A00.A0C.set(true);
            this.A00.A01.AFm(this.A01);
            return;
        }
        this.A00.A06 = AbstractC1775dD.A01(this.A00.A04, this.A02, 0, new C2168jq(this));
    }
}

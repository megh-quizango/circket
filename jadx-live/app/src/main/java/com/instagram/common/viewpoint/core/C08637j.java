package com.instagram.common.viewpoint.core;

import com.facebook.ads.CacheFlag;
import java.util.EnumSet;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7j, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C08637j extends AbstractC2125j0 {
    public C08637j(C1990gi c1990gi, O7 o72) {
        super(c1990gi, o72);
    }

    private C2123iy A00(Runnable runnable) {
        return new C2123iy(this, runnable);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2125j0
    public final NQ A0I() {
        C2177jz successfullyLoadedAdapter = (C2177jz) this.A01;
        if (successfullyLoadedAdapter != null) {
            return successfullyLoadedAdapter.A09();
        }
        return null;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2125j0
    public final void A0P() {
        C2177jz interstitialAdapter = (C2177jz) this.A01;
        interstitialAdapter.A0B();
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2125j0
    public final void A0R(N1 n12, C1421Tw c1421Tw, C1419Tu c1419Tu, O8 o82) {
        C2177jz c2177jz = (C2177jz) n12;
        C2124iz c2124iz = new C2124iz(this, o82, c2177jz);
        A0H().postDelayed(c2124iz, c1421Tw.A05().A05());
        EnumSet<CacheFlag> enumSet = this.A08.A0B;
        if (enumSet == null) {
            enumSet = CacheFlag.ALL;
        }
        c2177jz.A0A(this.A0B, A00(c2124iz), o82, enumSet, this.A08.A04, this.A08.A05, this.A08.A02);
    }
}

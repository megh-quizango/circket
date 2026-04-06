package com.instagram.common.viewpoint.core;

import java.util.Set;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1945fz {
    public C1949g3 A00;
    public Set<String> A01;
    public Set<String> A02;
    public boolean A03;
    public boolean A04 = true;

    public final C1945fz A00(C1949g3 c1949g3) {
        this.A00 = c1949g3;
        return this;
    }

    public final C1945fz A01(Set<String> pinnedCertificates) {
        this.A01 = pinnedCertificates;
        return this;
    }

    public final C1945fz A02(Set<String> pinnedPublicKeys) {
        this.A02 = pinnedPublicKeys;
        return this;
    }

    public final C1945fz A03(boolean z10) {
        this.A04 = z10;
        return this;
    }

    public final C1945fz A04(boolean z10) {
        this.A03 = z10;
        return this;
    }

    public final C1946g0 A05() {
        return new C1946g0(this.A00, this.A04, this.A02, this.A01, this.A03);
    }
}

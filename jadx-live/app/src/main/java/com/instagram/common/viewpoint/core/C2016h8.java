package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.h8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C2016h8 extends WP {
    public final /* synthetic */ C2013h5 A00;
    public final /* synthetic */ C1462Vm A01;

    public C2016h8(C2013h5 c2013h5, C1462Vm c1462Vm) {
        this.A00 = c2013h5;
        this.A01 = c1462Vm;
    }

    @Override // com.instagram.common.viewpoint.core.WP
    public final void A01() {
        if (this.A00.A01.A00() != null) {
            this.A00.A01.A00().onAdError(XE.A00(this.A01));
        }
    }
}

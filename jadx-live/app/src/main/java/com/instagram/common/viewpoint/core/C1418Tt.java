package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1418Tt extends WP {
    public final /* synthetic */ C08526y A00;
    public final /* synthetic */ C1462Vm A01;

    public C1418Tt(C08526y c08526y, C1462Vm c1462Vm) {
        this.A00 = c08526y;
        this.A01 = c1462Vm;
    }

    @Override // com.instagram.common.viewpoint.core.WP
    public final void A01() {
        this.A00.A01.onError(this.A00.A00, XE.A00(this.A01));
    }
}

package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1390Sr extends AbstractRunnableC1477Wc {
    public final /* synthetic */ long A00;
    public final /* synthetic */ WA A01;
    public final /* synthetic */ WD A02;
    public final /* synthetic */ String A03;

    public C1390Sr(WD wd, String str, long j10, WA wa2) {
        this.A02 = wd;
        this.A03 = str;
        this.A00 = j10;
        this.A01 = wa2;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractRunnableC1477Wc
    public final void A07() {
        this.A02.A0N(this.A03, this.A00, this.A01);
    }
}

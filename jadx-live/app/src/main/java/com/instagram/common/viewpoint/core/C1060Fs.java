package com.instagram.common.viewpoint.core;

import android.text.TextUtils;
import java.util.Map;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1060Fs extends AbstractC1934fo {
    public final /* synthetic */ VA A00;
    public final /* synthetic */ Y2 A01;
    public final /* synthetic */ C1828e5 A02;
    public final /* synthetic */ C1058Fq A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ Map A05;

    public C1060Fs(C1058Fq c1058Fq, String str, C1828e5 c1828e5, VA va2, Map map, Y2 y22) {
        this.A03 = c1058Fq;
        this.A04 = str;
        this.A02 = c1828e5;
        this.A00 = va2;
        this.A05 = map;
        this.A01 = y22;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1934fo
    public final void A03() {
        if (!this.A03.A02.A0Z() && !TextUtils.isEmpty(this.A04) && !this.A03.A05.get(this.A02.A02())) {
            this.A00.ABJ(this.A04, new C1647b9(this.A05).A03(this.A03.A03).A02(this.A01).A05());
            C1254Ng.A07(this.A03.A00, this.A03.A06);
            this.A03.A05.put(this.A02.A02(), true);
        }
    }
}

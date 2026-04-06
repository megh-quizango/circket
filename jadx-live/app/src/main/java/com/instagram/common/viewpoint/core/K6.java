package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public class K6 extends AbstractRunnableC1477Wc {
    public final /* synthetic */ C1153Ji A00;
    public final /* synthetic */ boolean A01;

    public K6(C1153Ji c1153Ji, boolean z10) {
        this.A00 = c1153Ji;
        this.A01 = z10;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractRunnableC1477Wc
    public final void A07() {
        AbstractC1525Yb abstractC1525YbA0B = this.A00.A0b.A0B();
        if (abstractC1525YbA0B == null) {
            return;
        }
        abstractC1525YbA0B.setPageDetailsVisible((this.A01 || abstractC1525YbA0B.A0E()) ? false : true);
        abstractC1525YbA0B.setToolbarActionMode(this.A00.getCloseButtonStyle());
    }
}

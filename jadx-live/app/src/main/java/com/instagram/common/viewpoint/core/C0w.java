package com.instagram.common.viewpoint.core;

import java.util.ArrayList;
import java.util.List;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0w, reason: invalid class name */
/* JADX INFO: loaded from: assets.dex */
public final class C0w extends C1J {
    public C6X A00;
    public List<C1828e5> A01;

    public C0w(C1990gi c1990gi) {
        super(c1990gi);
        this.A00 = new C6X(this, 1, null, null, null);
    }

    public final void A20(C1935fp c1935fp) {
        if (this.A00 != null) {
            this.A00.A0c(c1935fp);
        }
    }

    public C6X getCarouselCardBehaviorHelper() {
        return this.A00;
    }

    public void setCardsInfo(ArrayList arrayList) {
        this.A01 = arrayList;
        this.A00.A0d(this.A01);
    }
}

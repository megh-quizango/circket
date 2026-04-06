package com.instagram.common.viewpoint.core;

import android.view.View;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public final class EE implements InterfaceC1875er {
    public final View A00;
    public final C1990gi A01;

    public EE(C1990gi c1990gi, View view) {
        this.A01 = c1990gi;
        this.A00 = view;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1875er
    public final double A9V() {
        C1936fq result = C1935fp.A0E(this.A00, 0, this.A01);
        return result.A00();
    }
}

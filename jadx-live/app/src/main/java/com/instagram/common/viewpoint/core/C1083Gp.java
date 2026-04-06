package com.instagram.common.viewpoint.core;

import android.widget.FrameLayout;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1083Gp implements InterfaceC1529Yf {
    public final /* synthetic */ AbstractC1077Gj A00;

    public C1083Gp(AbstractC1077Gj abstractC1077Gj) {
        this.A00 = abstractC1077Gj;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1529Yf
    public final void AEZ(int i10) {
        this.A00.A0d();
        if (this.A00.A01 != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.topMargin = i10;
            this.A00.A01.setLayoutParams(layoutParams);
        }
    }
}

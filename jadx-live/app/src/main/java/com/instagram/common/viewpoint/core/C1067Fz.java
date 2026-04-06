package com.instagram.common.viewpoint.core;

import android.view.View;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1067Fz implements InterfaceC1754cs {
    public final /* synthetic */ C1066Fy A00;

    public C1067Fz(C1066Fy c1066Fy) {
        this.A00 = c1066Fy;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1754cs
    public final void AGW(View view) {
        if (this.A00.A09) {
            this.A00.A07 = false;
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1754cs
    public final void AGY(View view) {
        AbstractC1151Jg abstractC1151Jg = (AbstractC1151Jg) view;
        abstractC1151Jg.A1T();
        if (this.A00.A09) {
            this.A00.A07 = true;
        }
        if (this.A00.A04.A0Z() && ((Integer) abstractC1151Jg.getTag(-1593835536)).intValue() == 0) {
            this.A00.A04.A0U();
        }
    }
}

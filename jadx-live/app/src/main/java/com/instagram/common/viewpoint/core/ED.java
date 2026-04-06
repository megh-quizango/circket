package com.instagram.common.viewpoint.core;

import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public abstract class ED extends RelativeLayout implements InterfaceC1878eu {
    public C1027Ek A00;

    public ED(C1990gi c1990gi) {
        super(c1990gi);
    }

    public ED(C1990gi c1990gi, AttributeSet attributeSet, int i10) {
        super(c1990gi, attributeSet, i10);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        setLayoutParams(params);
    }

    public void A07() {
    }

    public void A08() {
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1878eu
    public final void AAv(C1027Ek c1027Ek) {
        this.A00 = c1027Ek;
        A07();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1878eu
    public final void AKV(C1027Ek c1027Ek) {
        A08();
        this.A00 = null;
    }

    public C1027Ek getVideoView() {
        return this.A00;
    }
}

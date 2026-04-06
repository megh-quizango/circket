package com.instagram.common.viewpoint.core;

import android.view.View;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public class ZY implements View.OnClickListener {
    public final /* synthetic */ C1551Zb A00;

    public ZY(C1551Zb c1551Zb) {
        this.A00 = c1551Zb;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (WU.A02(this)) {
            return;
        }
        try {
            if (this.A00.A05) {
                this.A00.A04.A53();
            } else {
                this.A00.A04.A54();
            }
        } catch (Throwable th) {
            WU.A00(th, this);
        }
    }
}

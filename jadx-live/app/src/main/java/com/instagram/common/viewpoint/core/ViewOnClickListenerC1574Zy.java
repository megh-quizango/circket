package com.instagram.common.viewpoint.core;

import android.view.View;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class ViewOnClickListenerC1574Zy implements View.OnClickListener {
    public final /* synthetic */ C1557Zh A00;
    public final /* synthetic */ MC A01;

    public ViewOnClickListenerC1574Zy(MC mc, C1557Zh c1557Zh) {
        this.A01 = mc;
        this.A00 = c1557Zh;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (WU.A02(this)) {
            return;
        }
        try {
            this.A00.A01();
            this.A01.A0D.AEr(EnumC1282Oi.A06);
        } catch (Throwable th) {
            WU.A00(th, this);
        }
    }
}

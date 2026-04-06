package com.instagram.common.viewpoint.core;

import android.view.View;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class ViewOnClickListenerC1567Zr implements View.OnClickListener {
    public final /* synthetic */ C1284Ok A00;
    public final /* synthetic */ C1557Zh A01;
    public final /* synthetic */ MD A02;

    public ViewOnClickListenerC1567Zr(MD md, C1557Zh c1557Zh, C1284Ok c1284Ok) {
        this.A02 = md;
        this.A01 = c1557Zh;
        this.A00 = c1284Ok;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (WU.A02(this)) {
            return;
        }
        try {
            this.A01.A01();
            this.A02.A0D.AF4(this.A00);
        } catch (Throwable th) {
            WU.A00(th, this);
        }
    }
}

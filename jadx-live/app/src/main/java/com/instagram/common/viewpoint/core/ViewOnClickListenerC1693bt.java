package com.instagram.common.viewpoint.core;

import android.view.View;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class ViewOnClickListenerC1693bt implements View.OnClickListener {
    public final /* synthetic */ ViewOnClickListenerC1188Kr A00;
    public final /* synthetic */ String A01;

    public ViewOnClickListenerC1693bt(ViewOnClickListenerC1188Kr viewOnClickListenerC1188Kr, String str) {
        this.A00 = viewOnClickListenerC1188Kr;
        this.A01 = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (WU.A02(this)) {
            return;
        }
        try {
            this.A00.A0E(this.A01);
        } catch (Throwable th) {
            WU.A00(th, this);
        }
    }
}

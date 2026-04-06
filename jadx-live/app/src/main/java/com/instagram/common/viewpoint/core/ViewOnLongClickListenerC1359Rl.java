package com.instagram.common.viewpoint.core;

import android.view.View;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class ViewOnLongClickListenerC1359Rl implements View.OnLongClickListener {
    public final /* synthetic */ C2030hM A00;
    public final /* synthetic */ C1644b6 A01;

    public ViewOnLongClickListenerC1359Rl(C2030hM c2030hM, C1644b6 c1644b6) {
        this.A00 = c2030hM;
        this.A01 = c1644b6;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (this.A00.A00 != null) {
            this.A01.setBounds(0, 0, this.A00.A00.getWidth(), this.A00.A00.getHeight());
            this.A01.A0D(!this.A01.A0E());
        }
        return true;
    }
}

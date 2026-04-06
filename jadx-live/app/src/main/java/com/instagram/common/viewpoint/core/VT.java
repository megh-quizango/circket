package com.instagram.common.viewpoint.core;

import android.view.MotionEvent;
import android.view.View;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public class VT implements View.OnTouchListener {
    public final /* synthetic */ C1474Vz A00;
    public final /* synthetic */ boolean A01;
    public final /* synthetic */ boolean A02;

    public VT(C1474Vz c1474Vz, boolean z10, boolean z11) {
        this.A00 = c1474Vz;
        this.A02 = z10;
        this.A01 = z11;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.A02) {
            return false;
        }
        if (this.A01 && C1440Up.A1X(this.A00.A04)) {
            return false;
        }
        return true;
    }
}

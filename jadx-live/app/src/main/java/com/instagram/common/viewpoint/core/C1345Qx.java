package com.instagram.common.viewpoint.core;

import android.view.View;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1345Qx {
    public int A00;
    public int A01;
    public int A02;
    public int A03;

    private final C1345Qx A00(RK rk, int i10) {
        View view = rk.A0H;
        this.A01 = view.getLeft();
        this.A03 = view.getTop();
        this.A02 = view.getRight();
        this.A00 = view.getBottom();
        return this;
    }

    public final C1345Qx A01(RK rk) {
        return A00(rk, 0);
    }
}

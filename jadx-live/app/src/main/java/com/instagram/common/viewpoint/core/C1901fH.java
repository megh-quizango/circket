package com.instagram.common.viewpoint.core;

import android.graphics.Paint;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1901fH extends Paint {
    public final /* synthetic */ C1902fI A00;
    public final /* synthetic */ boolean A01;

    public C1901fH(C1902fI c1902fI, boolean z10) {
        this.A00 = c1902fI;
        this.A01 = z10;
        setStyle(Paint.Style.FILL_AND_STROKE);
        setStrokeCap(Paint.Cap.ROUND);
        setStrokeWidth(3.0f);
        setAntiAlias(true);
        setColor(this.A01 ? -1 : -10066330);
    }
}

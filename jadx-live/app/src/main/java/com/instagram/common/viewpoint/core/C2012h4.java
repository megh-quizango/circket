package com.instagram.common.viewpoint.core;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.h4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C2012h4 implements S8 {
    public final /* synthetic */ ImageView A00;
    public final /* synthetic */ SA A01;
    public final /* synthetic */ UK A02;

    public C2012h4(SA sa2, ImageView imageView, UK uk) {
        this.A01 = sa2;
        this.A00 = imageView;
        this.A02 = uk;
    }

    @Override // com.instagram.common.viewpoint.core.S8
    public final void AE8(Drawable drawable) {
        UK.A0f(drawable, this.A00);
        this.A02.A1P(drawable);
    }
}

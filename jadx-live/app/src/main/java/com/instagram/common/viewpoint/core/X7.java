package com.instagram.common.viewpoint.core;

import android.view.animation.Interpolator;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public final class X7 implements Interpolator {
    public final float A00;

    public X7(float f) {
        this.A00 = f;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return (float) Math.pow(f, this.A00);
    }
}

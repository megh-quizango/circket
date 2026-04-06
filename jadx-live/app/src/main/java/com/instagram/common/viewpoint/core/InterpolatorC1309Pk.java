package com.instagram.common.viewpoint.core;

import android.view.animation.Interpolator;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class InterpolatorC1309Pk implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        float f8 = f - 1.0f;
        return (f8 * f8 * f8 * f8 * f8) + 1.0f;
    }
}

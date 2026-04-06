package com.instagram.common.viewpoint.core;

import android.media.AudioAttributes;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1z, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C07271z {
    public final AudioAttributes A00;

    public C07271z(C2556qQ c2556qQ) {
        AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(c2556qQ.A02).setFlags(c2556qQ.A03).setUsage(c2556qQ.A05);
        if (C5C.A02 >= 29) {
            C07251x.A00(usage, c2556qQ.A01);
        }
        if (C5C.A02 >= 32) {
            C07261y.A00(usage, c2556qQ.A04);
        }
        this.A00 = usage.build();
    }
}

package com.instagram.common.viewpoint.core;

import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ee, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1021Ee implements Spatializer$OnSpatializerStateChangedListener {
    public final /* synthetic */ C1022Ef A00;
    public final /* synthetic */ C09079h A01;

    public C1021Ee(C1022Ef c1022Ef, C09079h c09079h) {
        this.A00 = c1022Ef;
        this.A01 = c09079h;
    }

    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z10) {
        this.A01.A0L();
    }

    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z10) {
        this.A01.A0L();
    }
}

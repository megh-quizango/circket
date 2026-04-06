package com.instagram.common.viewpoint.core;

import com.instagram.common.viewpoint.core.AbstractC1024Eh;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Eh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public abstract class AbstractC1024Eh<T extends AbstractC1024Eh<T>> {
    public final int A00;
    public final int A01;
    public final C2550qI A02;
    public final C2513pg A03;

    public abstract int A08();

    public abstract boolean A09(T t2);

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Eh != com.facebook.ads.androidx.media3.exoplayer.trackselection.DefaultTrackSelector$TrackInfo<T extends com.facebook.ads.redexgen.X.Eh<T>> */
    public AbstractC1024Eh(int i10, C2513pg c2513pg, int i11) {
        this.A00 = i10;
        this.A03 = c2513pg;
        this.A01 = i11;
        this.A02 = c2513pg.A08(i11);
    }
}

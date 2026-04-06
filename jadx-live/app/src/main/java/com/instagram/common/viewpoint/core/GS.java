package com.instagram.common.viewpoint.core;

import androidx.media3.exoplayer.ExoPlayer;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public class GS implements InterfaceC1505Xh {
    public final /* synthetic */ C4V A00;

    public GS(C4V c4v) {
        this.A00 = c4v;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1505Xh
    public final void AF5(String str) {
        this.A00.A0G.postDelayed(new RunnableC1815ds(this), ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1505Xh
    public final void AF6(String str) {
        this.A00.A0H(VH.A0c);
    }
}

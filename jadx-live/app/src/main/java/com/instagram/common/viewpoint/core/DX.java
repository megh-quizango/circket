package com.instagram.common.viewpoint.core;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public interface DX {
    @MetaExoPlayerCustomization
    void A4s(long j10);

    long A76(long j10);

    @MetaExoPlayerCustomization("D19875605 Prevent further error loading once pausing video")
    void AJc(boolean z10);

    @MetaExoPlayerCustomization("D13267633")
    void AKb(byte b);
}

package com.instagram.common.viewpoint.core;

import com.facebook.ads.MediaViewListener;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C2022hE implements InterfaceC1545Yv {
    public final /* synthetic */ MediaViewListener A00;
    public final /* synthetic */ C2020hC A01;

    public C2022hE(C2020hC c2020hC, MediaViewListener mediaViewListener) {
        this.A01 = c2020hC;
        this.A00 = mediaViewListener;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1545Yv
    public final void ADQ() {
        this.A00.onComplete(this.A01.A07);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1545Yv
    public final void ADn() {
        this.A00.onEnterFullscreen(this.A01.A07);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1545Yv
    public final void ADt() {
        this.A00.onExitFullscreen(this.A01.A07);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1545Yv
    public final void AE1() {
        this.A00.onFullscreenBackground(this.A01.A07);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1545Yv
    public final void AE3() {
        this.A00.onFullscreenForeground(this.A01.A07);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1545Yv
    public final void AFC() {
        this.A00.onPlay(this.A01.A07);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1545Yv
    public final void AGe() {
        this.A00.onVolumeChange(this.A01.A07, this.A01.A09.getVolume());
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1545Yv
    public final void onPause() {
        this.A00.onPause(this.A01.A07);
    }
}

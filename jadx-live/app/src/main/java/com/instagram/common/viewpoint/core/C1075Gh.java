package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1075Gh implements InterfaceC1810dm {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1072Ge A01;

    public C1075Gh(C1072Ge c1072Ge, int i10) {
        this.A01 = c1072Ge;
        this.A00 = i10;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1810dm
    public final void ACQ() {
        this.A01.A0G();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1810dm
    public final void ADA() {
        this.A01.A0X(false, this.A00);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1810dm
    public final void ADc(int i10) {
        C1072Ge.A03(this.A01, i10);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1810dm
    public final void ADw(float f) {
        if (!this.A01.A08) {
            this.A01.A0L(f);
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1810dm
    public final void AFw(boolean z10) {
        this.A01.A0W(z10);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1810dm
    public final void AGQ(String str) {
        this.A01.A0D.A0F().A3a(str);
        if (this.A01.A0A.A2H() && this.A01.A00 < this.A01.A0A.A23()) {
            this.A01.A0D.A0F().AC2();
            this.A01.A0X(false, this.A00);
        } else {
            this.A01.A0I.A4j(this.A01.A0J.A81());
            this.A01.A0M(3);
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1810dm
    public final void AKc() {
        this.A01.setUnskippableSecondsComplete(false);
        this.A01.A0H.setProgressImmediate(0.0f);
        this.A01.A0H.setToolbarActionMode(2);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1810dm
    public final void AKd(float f) {
        this.A01.A0H.setProgress(100.0f * f);
    }
}

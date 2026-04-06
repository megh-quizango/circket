package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public class H0 implements XN {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractRunnableC1477Wc A01;
    public final /* synthetic */ AbstractC1077Gj A02;
    public final /* synthetic */ DZ A03;

    public H0(AbstractC1077Gj abstractC1077Gj, int i10, DZ dz, AbstractRunnableC1477Wc abstractRunnableC1477Wc) {
        this.A02 = abstractC1077Gj;
        this.A00 = i10;
        this.A03 = dz;
        this.A01 = abstractRunnableC1477Wc;
    }

    @Override // com.instagram.common.viewpoint.core.XN
    public final void ADS() throws Throwable {
        this.A01.run();
    }

    @Override // com.instagram.common.viewpoint.core.XN
    public final void AFV(float f) {
        this.A02.A09.setProgress(100.0f * (1.0f - (f / this.A00)));
        if (this.A03 != null) {
            DZ dz = this.A03;
            float percentage = this.A00;
            dz.A07((int) ((percentage - f) * 1000.0f));
        }
    }
}

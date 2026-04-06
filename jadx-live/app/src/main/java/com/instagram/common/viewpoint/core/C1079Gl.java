package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1079Gl implements InterfaceC1524Ya {
    public final /* synthetic */ AbstractC1077Gj A00;

    public C1079Gl(AbstractC1077Gj abstractC1077Gj) {
        this.A00 = abstractC1077Gj;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1524Ya
    public final void ACl(AbstractC1525Yb abstractC1525Yb) {
        if (abstractC1525Yb.getToolbarActionMode() == 8) {
            this.A00.A0g();
            return;
        }
        this.A00.A07.A04(VH.A07, null);
        if (this.A00.A0l()) {
            return;
        }
        this.A00.A05.A0F().AB0();
        this.A00.A0A.A4j(this.A00.A0B.A7w());
    }
}

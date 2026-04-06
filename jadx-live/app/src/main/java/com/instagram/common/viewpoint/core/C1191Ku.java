package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ku, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1191Ku implements YI {
    public final /* synthetic */ C1665bR A00;

    public C1191Ku(C1665bR c1665bR) {
        this.A00 = c1665bR;
    }

    @Override // com.instagram.common.viewpoint.core.YI
    public final void AFx() {
        if (!this.A00.A09) {
            return;
        }
        this.A00.A08.performClick();
    }

    @Override // com.instagram.common.viewpoint.core.YI
    public final void AG8() {
        this.A00.A04();
    }
}

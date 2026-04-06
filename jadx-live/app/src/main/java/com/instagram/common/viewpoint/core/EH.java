package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public class EH extends AbstractC1277Od {
    public final /* synthetic */ EF A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EH(EF ef, double d, double d10, double d11, boolean z10) {
        super(d, d10, d11, z10);
        this.A00 = ef;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1277Od
    public final void A00(boolean z10, boolean z11, C1279Of c1279Of) {
        if ((!C1440Up.A0z(this.A00.A0D) || !this.A00.A09) && z11) {
            this.A00.A09 = true;
            this.A00.A0R(this.A00.A0J, this.A00.A0J(EnumC1868ek.A03));
        }
    }
}

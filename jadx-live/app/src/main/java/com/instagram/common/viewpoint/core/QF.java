package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public class QF implements InterfaceC1515Xr {
    public final C1514Xq A00;
    public final InterfaceC1515Xr A01;

    public QF(InterfaceC1515Xr interfaceC1515Xr, int i10, int i11) {
        this.A01 = interfaceC1515Xr;
        this.A00 = new C1514Xq(i10, i11);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1515Xr
    public final void AH8(String str) {
        this.A00.A04(str);
        if (this.A00.A02() != null && AbstractC1517Xt.A08(this.A00)) {
            this.A01.AH8(this.A00.A02());
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1515Xr
    public final void flush() {
        this.A00.A03();
        while (this.A00.A02() != null) {
            if (AbstractC1517Xt.A08(this.A00)) {
                this.A01.AH8(this.A00.A02());
            }
            this.A00.A03();
        }
    }
}

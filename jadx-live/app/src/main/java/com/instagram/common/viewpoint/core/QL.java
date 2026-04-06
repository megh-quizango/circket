package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public class QL implements InterfaceC1515Xr {
    public int A00;
    public final InterfaceC1515Xr A01;
    public final InterfaceC1515Xr A02;

    public QL(InterfaceC1515Xr interfaceC1515Xr, int i10, InterfaceC1515Xr interfaceC1515Xr2) {
        this.A01 = interfaceC1515Xr;
        this.A00 = i10;
        this.A02 = interfaceC1515Xr2;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1515Xr
    public final void AH8(String str) {
        if (this.A00 > 0) {
            this.A01.AH8(str);
            this.A01.flush();
            this.A00--;
            return;
        }
        this.A02.AH8(str);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1515Xr
    public final void flush() {
        this.A02.flush();
    }
}

package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public class QI implements InterfaceC1515Xr {
    public int A00;
    public final InterfaceC1515Xr A01;

    public QI(InterfaceC1515Xr interfaceC1515Xr, int i10) {
        this.A01 = interfaceC1515Xr;
        this.A00 = i10;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1515Xr
    public final void AH8(String str) {
        if (this.A00 > 0) {
            this.A01.AH8(str);
            this.A00--;
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1515Xr
    public final void flush() {
        this.A01.flush();
    }
}

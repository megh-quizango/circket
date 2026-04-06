package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public class A4 implements InterfaceC07613l {
    public final C09179y A00;
    public final C2428oJ A01;
    public final InterfaceC07603k[] A02;

    public A4(InterfaceC07603k... interfaceC07603kArr) {
        this(interfaceC07603kArr, new C09179y(), new C2428oJ());
    }

    public A4(InterfaceC07603k[] interfaceC07603kArr, C09179y c09179y, C2428oJ c2428oJ) {
        this.A02 = new InterfaceC07603k[interfaceC07603kArr.length + 2];
        System.arraycopy(interfaceC07603kArr, 0, this.A02, 0, interfaceC07603kArr.length);
        this.A00 = c09179y;
        this.A01 = c2428oJ;
        this.A02[interfaceC07603kArr.length] = c09179y;
        this.A02[interfaceC07603kArr.length + 1] = c2428oJ;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC07613l
    public final C2529px A4F(C2529px c2529px) {
        this.A01.A02(c2529px.A01);
        this.A01.A01(c2529px.A00);
        return c2529px;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC07613l
    public final boolean A4G(boolean z10) {
        this.A00.A0D(z10);
        return z10;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC07613l
    public final InterfaceC07603k[] A6z() {
        return this.A02;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC07613l
    public final long A8U(long j10) {
        return this.A01.A00(j10);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC07613l
    public final long A98() {
        return this.A00.A0C();
    }
}

package com.instagram.common.viewpoint.core;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public abstract class AbstractC2435oQ implements InterfaceC07603k {
    public boolean A04;
    public ByteBuffer A02 = InterfaceC07603k.A00;
    public ByteBuffer A03 = InterfaceC07603k.A00;
    public C07583i A00 = C07583i.A05;
    public C07583i A01 = C07583i.A05;
    public C07583i A05 = C07583i.A05;
    public C07583i A06 = C07583i.A05;

    public abstract C07583i A09(C07583i c07583i) throws C07593j;

    public final ByteBuffer A00(int i10) {
        if (this.A02.capacity() < i10) {
            this.A02 = ByteBuffer.allocateDirect(i10).order(ByteOrder.nativeOrder());
        } else {
            this.A02.clear();
        }
        this.A03 = this.A02;
        return this.A02;
    }

    public final boolean A01() {
        return this.A03.hasRemaining();
    }

    public void A0A() {
    }

    public void A0B() {
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC07603k
    public final C07583i A57(C07583i c07583i) throws C07593j {
        this.A00 = c07583i;
        this.A01 = A09(c07583i);
        return AAL() ? this.A01 : C07583i.A05;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC07603k
    public ByteBuffer A8d() {
        ByteBuffer byteBuffer = this.A03;
        ByteBuffer outputBuffer = InterfaceC07603k.A00;
        this.A03 = outputBuffer;
        return byteBuffer;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC07603k
    public boolean AAL() {
        return this.A01 != C07583i.A05;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC07603k
    public boolean AAP() {
        return this.A04 && this.A03 == InterfaceC07603k.A00;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC07603k
    public final void AHG() {
        this.A04 = true;
        A0B();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC07603k
    public final void flush() {
        this.A03 = InterfaceC07603k.A00;
        this.A04 = false;
        this.A05 = this.A00;
        this.A06 = this.A01;
        A0A();
    }
}

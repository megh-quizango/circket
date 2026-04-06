package com.instagram.common.viewpoint.core;

import java.nio.ByteBuffer;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public final class A7 extends AbstractC2435oQ {
    public int[] A00;
    public int[] A01;

    @Override // com.instagram.common.viewpoint.core.AbstractC2435oQ
    public final C07583i A09(C07583i c07583i) throws C07593j {
        int[] iArr = this.A01;
        if (iArr == null) {
            return C07583i.A05;
        }
        if (c07583i.A02 == 2) {
            int i10 = c07583i.A01 != iArr.length ? 1 : 0;
            int i11 = 0;
            while (i11 < iArr.length) {
                int i12 = iArr[i11];
                if (i12 < c07583i.A01) {
                    i10 |= i12 != i11 ? 1 : 0;
                    i11++;
                } else {
                    throw new C07593j(c07583i);
                }
            }
            if (i10 != 0) {
                return new C07583i(c07583i.A03, iArr.length, 2);
            }
            return C07583i.A05;
        }
        throw new C07593j(c07583i);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2435oQ
    public final void A0A() {
        this.A00 = this.A01;
    }

    public final void A0C(int[] iArr) {
        this.A01 = iArr;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC07603k
    public final void AHH(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) AbstractC07743y.A01(this.A00);
        int iPosition = byteBuffer.position();
        int outputSize = byteBuffer.limit();
        int position = outputSize - iPosition;
        ByteBuffer byteBufferA00 = A00(this.A06.A00 * (position / this.A05.A00));
        while (iPosition < outputSize) {
            for (int i10 : iArr) {
                byteBufferA00.putShort(byteBuffer.getShort((i10 * 2) + iPosition));
            }
            iPosition += this.A05.A00;
        }
        byteBuffer.position(outputSize);
        byteBufferA00.flip();
    }
}

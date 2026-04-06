package com.instagram.common.viewpoint.core;

import android.net.Uri;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public final class AH implements InterfaceC2486pF {
    public static byte[] A03;
    public final int A00;
    public final AbstractC07553d A01;
    public final InterfaceC2486pF A02;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 41);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{1, 3, 0, -12, -10, -10, -11, -32, 3, -27, -7, 3, 0, 8};
    }

    public AH(InterfaceC2486pF interfaceC2486pF, AbstractC07553d abstractC07553d, int i10) {
        this.A02 = (InterfaceC2486pF) AbstractC07743y.A01(interfaceC2486pF);
        AbstractC07743y.A01(abstractC07553d);
        this.A01 = null;
        this.A00 = i10;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2486pF
    public final void A43(InterfaceC08215t interfaceC08215t) {
        AbstractC07743y.A01(interfaceC08215t);
        this.A02.A43(interfaceC08215t);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2486pF
    public final Map<String, List<String>> A8t() {
        return this.A02.A8t();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2486pF
    public final Uri A9P() {
        return this.A02.A9P();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2486pF
    public final long AGi(C08105i c08105i) throws IOException {
        throw new NullPointerException(A00(0, 14, 104));
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2486pF
    public final void close() throws IOException {
        this.A02.close();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC07302c
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        throw new NullPointerException(A00(0, 14, 104));
    }
}

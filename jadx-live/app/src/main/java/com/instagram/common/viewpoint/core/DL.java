package com.instagram.common.viewpoint.core;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public final class DL {
    public static String[] A07 = {"1TUPUvqjuckMieKxy618dXqeho2I2nXO", "1tw", "Rv8BHxt03y9lIrpcW4kHhbfWsqmFKBVK", "r8Px", "D2vXeeTjlCXB4Odv", "hN", "uuD40", "TpLNmCJV5wG1YwTXf3toM93vl9iWeWk7"};
    public long A00;
    public C2392ni A01;
    public C2392ni A02;
    public C2392ni A03;
    public final int A04;
    public final C07974v A05 = new C07974v(32);
    public final F0 A06;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 23 out of bounds for length 19
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:645)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C2392ni A04(C2392ni c2392ni, C2471p0 c2471p0, DN dn, C07974v c07974v) {
        int iA0M;
        long j10 = dn.A01;
        c07974v.A0d(1);
        C2392ni c2392niA03 = A03(c2392ni, j10, c07974v.A0l(), 1);
        long j11 = j10 + 1;
        byte b = c07974v.A0l()[0];
        boolean z10 = (b & 128) != 0;
        int i10 = b & 127;
        C08275z c08275z = c2471p0.A05;
        if (c08275z.A04 == null) {
            c08275z.A04 = new byte[16];
        } else {
            Arrays.fill(c08275z.A04, (byte) 0);
        }
        C2392ni c2392niA032 = A03(c2392niA03, j11, c08275z.A04, i10);
        long j12 = j11 + ((long) i10);
        if (z10) {
            c07974v.A0d(2);
            c2392niA032 = A03(c2392niA032, j12, c07974v.A0l(), 2);
            j12 += 2;
            iA0M = c07974v.A0M();
        } else {
            iA0M = 1;
            if (A07[7].charAt(5) == 'i') {
                throw new RuntimeException();
            }
            A07[7] = "Hpyz1f8ALnZx1iP9R6alck8MxH3P54oK";
        }
        int[] iArr = c08275z.A06;
        if (iArr == null || iArr.length < iA0M) {
            iArr = new int[iA0M];
        }
        int[] iArr2 = c08275z.A07;
        if (iArr2 == null || iArr2.length < iA0M) {
            iArr2 = new int[iA0M];
        }
        if (z10) {
            int i11 = iA0M * 6;
            c07974v.A0d(i11);
            c2392niA032 = A03(c2392niA032, j12, c07974v.A0l(), i11);
            j12 += (long) i11;
            c07974v.A0f(0);
            for (int i12 = 0; i12 < iA0M; i12++) {
                iArr[i12] = c07974v.A0M();
                iArr2[i12] = c07974v.A0L();
            }
        } else {
            iArr[0] = 0;
            iArr2[0] = dn.A00 - ((int) (j12 - dn.A01));
        }
        C1095Hb c1095Hb = (C1095Hb) C5C.A0f(dn.A02);
        c08275z.A02(iA0M, iArr, iArr2, c1095Hb.A03, c08275z.A04, c1095Hb.A01, c1095Hb.A02, c1095Hb.A00);
        int i13 = (int) (j12 - dn.A01);
        dn.A01 += (long) i13;
        if (A07[0].charAt(1) == 'T') {
            A07[0] = "nTpP9ibfF3cbwjVbkTA4UIhNPpZui5fl";
            dn.A00 -= i13;
            return c2392niA032;
        }
        String[] strArr = A07;
        strArr[3] = "b8i1";
        strArr[6] = "bRWrT";
        dn.A00 -= i13;
        return c2392niA032;
    }

    public DL(F0 f02) {
        this.A06 = f02;
        this.A04 = f02.A8I();
        this.A01 = new C2392ni(0L, this.A04);
        this.A02 = this.A01;
        this.A03 = this.A01;
    }

    private int A00(int i10) {
        if (this.A03.A03 == null) {
            this.A03.A03(this.A06.A49(), new C2392ni(this.A03.A00, this.A04));
        }
        return Math.min(i10, (int) (this.A03.A00 - this.A00));
    }

    public static C2392ni A01(C2392ni c2392ni, long j10) {
        while (j10 >= c2392ni.A00) {
            c2392ni = c2392ni.A02;
        }
        return c2392ni;
    }

    public static C2392ni A02(C2392ni c2392ni, long j10, ByteBuffer byteBuffer, int i10) {
        C2392ni c2392niA01 = A01(c2392ni, j10);
        while (i10 > 0) {
            int remaining = (int) (c2392niA01.A00 - j10);
            int iMin = Math.min(i10, remaining);
            byte[] bArr = c2392niA01.A03.A01;
            int remaining2 = c2392niA01.A00(j10);
            byteBuffer.put(bArr, remaining2, iMin);
            i10 -= iMin;
            j10 += (long) iMin;
            if (j10 == c2392niA01.A00) {
                c2392niA01 = c2392niA01.A02;
            }
        }
        return c2392niA01;
    }

    public static C2392ni A03(C2392ni c2392ni, long j10, byte[] bArr, int i10) {
        C2392ni c2392niA01 = A01(c2392ni, j10);
        int i11 = i10;
        while (i11 > 0) {
            int iMin = Math.min(i11, (int) (c2392niA01.A00 - j10));
            byte[] bArr2 = c2392niA01.A03.A01;
            int toCopy = c2392niA01.A00(j10);
            int remaining = i10 - i11;
            System.arraycopy(bArr2, toCopy, bArr, remaining, iMin);
            i11 -= iMin;
            j10 += (long) iMin;
            if (j10 == c2392niA01.A00) {
                c2392niA01 = c2392niA01.A02;
            }
        }
        return c2392niA01;
    }

    public static C2392ni A05(C2392ni c2392ni, C2471p0 c2471p0, DN dn, C07974v c07974v) {
        if (c2471p0.A0E()) {
            c2392ni = A04(c2392ni, c2471p0, dn, c07974v);
        }
        if (c2471p0.A03()) {
            c07974v.A0d(4);
            C2392ni c2392niA03 = A03(c2392ni, dn.A01, c07974v.A0l(), 4);
            int iA0L = c07974v.A0L();
            dn.A01 += 4;
            dn.A00 -= 4;
            c2471p0.A0C(iA0L);
            C2392ni c2392niA02 = A02(c2392niA03, dn.A01, c2471p0.A02, iA0L);
            dn.A01 += (long) iA0L;
            dn.A00 -= iA0L;
            c2471p0.A0D(dn.A00);
            return A02(c2392niA02, dn.A01, c2471p0.A03, dn.A00);
        }
        c2471p0.A0C(dn.A00);
        return A02(c2392ni, dn.A01, c2471p0.A02, dn.A00);
    }

    private void A06(int i10) {
        this.A00 += (long) i10;
        if (this.A00 == this.A03.A00) {
            this.A03 = this.A03.A02;
        }
    }

    private void A07(C2392ni c2392ni) {
        if (c2392ni.A03 == null) {
            return;
        }
        this.A06.AHe(c2392ni);
        c2392ni.A01();
    }

    public final int A08(InterfaceC07302c interfaceC07302c, int i10, boolean z10) throws IOException {
        int i11 = interfaceC07302c.read(this.A03.A03.A01, this.A03.A00(this.A00), A00(i10));
        if (i11 == -1) {
            if (z10) {
                return -1;
            }
            throw new EOFException();
        }
        A06(i11);
        return i11;
    }

    public final long A09() {
        return this.A00;
    }

    public final void A0A() {
        A07(this.A01);
        this.A01.A02(0L, this.A04);
        this.A02 = this.A01;
        this.A03 = this.A01;
        this.A00 = 0L;
        this.A06.AKT();
    }

    public final void A0B() {
        this.A02 = this.A01;
    }

    public final void A0C(long j10) {
        if (j10 == -1) {
            return;
        }
        while (j10 >= this.A01.A00) {
            this.A06.AHd(this.A01.A03);
            this.A01 = this.A01.A01();
        }
        long j11 = this.A02.A01;
        long j12 = this.A01.A01;
        String[] strArr = A07;
        if (strArr[3].length() == strArr[6].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A07;
        strArr2[3] = "kTcq";
        strArr2[6] = "Dj6YZ";
        if (j11 < j12) {
            this.A02 = this.A01;
        }
    }

    public final void A0D(C07974v c07974v, int i10) {
        while (i10 > 0) {
            int iA00 = A00(i10);
            byte[] bArr = this.A03.A03.A01;
            int bytesAppended = this.A03.A00(this.A00);
            c07974v.A0k(bArr, bytesAppended, iA00);
            i10 -= iA00;
            A06(iA00);
        }
    }

    public final void A0E(C2471p0 c2471p0, DN dn) {
        A05(this.A02, c2471p0, dn, this.A05);
    }

    public final void A0F(C2471p0 c2471p0, DN dn) {
        this.A02 = A05(this.A02, c2471p0, dn, this.A05);
    }
}

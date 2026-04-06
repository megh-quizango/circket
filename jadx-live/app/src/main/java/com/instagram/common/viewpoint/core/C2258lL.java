package com.instagram.common.viewpoint.core;

import androidx.media3.common.C;
import java.util.Arrays;
import java.util.Collections;
import okio.Utf8;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C2258lL implements InterfaceC1192Kv {
    public static byte[] A0B;
    public static String[] A0C = {"Sri33Nkjg2q1UfSTa8c1c4poMbcRpRLi", "09hX7cFAjusi8bmxYUkedKuhTIWBBFyj", "9Nq5ciBjH0E2wAdqO8kDicSSF4ASqfED", "QsWxT4gaPPGppGCvyiz5txfiFuAY8zGx", "IfMd", "WTVPPiGNk6qIrjWgxgkH9oFnGfUzUO7U", "kZSjpU6etDs1IBDvrqsQrqQjBcHBIo8z", "H6v3RmW3GvMpIK1G5kWvIHPLiCmsEM1C"};
    public static final float[] A0D;
    public long A00;
    public long A01;
    public InterfaceC1097Hd A02;
    public C1196Kz A03;
    public String A04;
    public boolean A05;
    public final C07974v A06;
    public final C1195Ky A07;
    public final L4 A08;
    public final LJ A09;
    public final boolean[] A0A;

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 69);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0B = new byte[]{66, 56, 60, 57, 88, 111, 107, 110, 111, 120, 18, 53, 45, 58, 55, 50, Utf8.REPLACEMENT_BYTE, 123, 58, 40, 43, 62, 56, 47, 123, 41, 58, 47, 50, 52, 125, 90, 66, 85, 88, 93, 80, 20, 66, 91, 68, 107, 93, 90, 87, 70, 81, 89, 81, 90, 64, 107, 64, 93, 89, 81, 107, 70, 81, 71, 91, 88, 65, 64, 93, 91, 90, 77, 118, 112, 121, 118, 124, 116, 125, 124, 56, 110, 113, 124, 125, 119, 56, 119, 122, 114, 125, 123, 108, 56, 116, 121, 97, 125, 106, 56, 107, 112, 121, 104, 125, 45, 50, Utf8.REPLACEMENT_BYTE, 62, 52, 116, 54, 43, 111, 45, 118, 62, 40};
    }

    static {
        A02();
        A0D = new float[]{1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    }

    public C2258lL() {
        this(null);
    }

    public C2258lL(LJ lj) {
        this.A09 = lj;
        this.A0A = new boolean[4];
        this.A07 = new C1195Ky(128);
        this.A00 = C.TIME_UNSET;
        if (lj != null) {
            this.A08 = new L4(178, 128);
            this.A06 = new C07974v();
        } else {
            this.A08 = null;
            this.A06 = null;
        }
    }

    public static C2550qI A00(C1195Ky c1195Ky, int i10, String str) {
        float f;
        byte[] bArrCopyOf = Arrays.copyOf(c1195Ky.A02, c1195Ky.A00);
        C07964u c07964u = new C07964u(bArrCopyOf);
        c07964u.A0A(i10);
        c07964u.A0A(4);
        c07964u.A07();
        c07964u.A09(8);
        if (c07964u.A0H()) {
            c07964u.A09(4);
            c07964u.A09(3);
        }
        int iA04 = c07964u.A04(4);
        String strA01 = A01(10, 20, 30);
        String strA012 = A01(0, 10, 79);
        if (iA04 == 15) {
            int iA042 = c07964u.A04(8);
            String[] strArr = A0C;
            if (strArr[1].charAt(10) != strArr[6].charAt(10)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[1] = "pNVnHJusVCsmPjFYzkWaaBxpUvIALZFH";
            strArr2[6] = "5W5bueKBkmsFSlOt61KpehVGJe26nslO";
            int iA043 = c07964u.A04(8);
            if (iA043 == 0) {
                AbstractC07824g.A07(strA012, strA01);
                f = 1.0f;
            } else {
                f = iA042 / iA043;
            }
        } else if (iA04 < A0D.length) {
            f = A0D[iA04];
        } else {
            AbstractC07824g.A07(strA012, strA01);
            f = 1.0f;
        }
        if (c07964u.A0H()) {
            c07964u.A09(2);
            c07964u.A09(1);
            boolean zA0H = c07964u.A0H();
            if (A0C[2].charAt(24) != 'F') {
                throw new RuntimeException();
            }
            String[] strArr3 = A0C;
            strArr3[1] = "a7iwuG0S7TsvBO2g0yc87XIFTOWCV0GN";
            strArr3[6] = "G4F0gcHQBssTN40k2zdU8kwKQEhYA5ZF";
            if (zA0H) {
                c07964u.A09(15);
                c07964u.A07();
                c07964u.A09(15);
                c07964u.A07();
                c07964u.A09(15);
                c07964u.A07();
                c07964u.A09(3);
                c07964u.A09(11);
                c07964u.A07();
                c07964u.A09(15);
                c07964u.A07();
            }
        }
        if (c07964u.A04(2) != 0) {
            AbstractC07824g.A07(strA012, A01(67, 34, 93));
        }
        c07964u.A07();
        int iA044 = c07964u.A04(16);
        c07964u.A07();
        if (c07964u.A0H()) {
            if (iA044 == 0) {
                AbstractC07824g.A07(strA012, A01(30, 37, 113));
            } else {
                int i11 = 0;
                for (int i12 = iA044 - 1; i12 > 0; i12 >>= 1) {
                    i11++;
                }
                c07964u.A09(i11);
            }
        }
        c07964u.A07();
        int videoObjectLayerWidth = c07964u.A04(13);
        c07964u.A07();
        int iA045 = c07964u.A04(13);
        c07964u.A07();
        c07964u.A07();
        return new C07412p().A0y(str).A11(A01(101, 13, 30)).A0r(videoObjectLayerWidth).A0f(iA045).A0Y(f).A12(Collections.singletonList(bArrCopyOf)).A14();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012e A[SYNTHETIC] */
    @Override // com.instagram.common.viewpoint.core.InterfaceC1192Kv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A5A(com.instagram.common.viewpoint.core.C07974v r13) {
        /*
            Method dump skipped, instruction units count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.instagram.common.viewpoint.core.C2258lL.A5A(com.facebook.ads.redexgen.X.4v):void");
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1192Kv
    public final void A5c(HA ha2, LG lg) {
        lg.A05();
        this.A04 = lg.A04();
        this.A02 = ha2.AKS(lg.A03(), 2);
        this.A03 = new C1196Kz(this.A02);
        if (this.A09 != null) {
            this.A09.A03(ha2, lg);
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1192Kv
    public final void AGp() {
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1192Kv
    public final void AGq(long j10, int i10) {
        if (j10 != C.TIME_UNSET) {
            this.A00 = j10;
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1192Kv
    public final void AJ5() {
        HS.A0H(this.A0A);
        this.A07.A02();
        if (this.A03 != null) {
            this.A03.A00();
        }
        if (this.A08 != null) {
            this.A08.A00();
        }
        if (A0C[4].length() != 4) {
            throw new RuntimeException();
        }
        A0C[2] = "KHBnxT5PT6gCJIZCrRbgphkbFp7MF5Ts";
        this.A01 = 0L;
        this.A00 = C.TIME_UNSET;
    }
}

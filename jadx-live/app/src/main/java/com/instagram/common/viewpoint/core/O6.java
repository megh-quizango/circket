package com.instagram.common.viewpoint.core;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Iterator;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public abstract class O6 {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 102);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{10, 76, 80, 73, 72, 121, 126, 100, 117, 98, 99, 100, 121, 100, 121, 113, 124, 101, 114, 96, 118, 101, 115, 114, 115, 72, 97, 126, 115, 114, 120};
    }

    /* JADX WARN: Incorrect condition in loop: B:11:0x00da */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void A02(com.instagram.common.viewpoint.core.C1990gi r11, com.instagram.common.viewpoint.core.C1396Sx r12, com.instagram.common.viewpoint.core.C08657l r13) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.instagram.common.viewpoint.core.O6.A02(com.facebook.ads.redexgen.X.gi, com.facebook.ads.redexgen.X.Sx, com.facebook.ads.redexgen.X.7l):void");
    }

    public static void A03(C1990gi c1990gi, C1396Sx c1396Sx, C08657l c08657l) {
        int i10 = 0;
        for (NR nr : c08657l.A2G()) {
            C1394Sv c1394Sv = new C1394Sv(nr.A0H().A08(), O1.A00(nr.A0H()), O1.A01(nr.A0H()), c08657l.A1D(), A00(5, 12, 118));
            if (i10 == 0) {
                c1396Sx.A0c(c1394Sv);
            } else {
                c1396Sx.A0d(c1394Sv);
            }
            O0.A00(c08657l, c1396Sx, A00(17, 14, 113));
            Iterator<String> it = nr.A0K().A02().iterator();
            while (it.hasNext()) {
                c1396Sx.A0d(new C1394Sv(it.next(), -1, -1, c08657l.A1D(), A00(5, 12, 118)));
            }
            if (!TextUtils.isEmpty(nr.A0H().A09())) {
                new C1392St(nr.A0H().A09(), c08657l.A1D(), A00(5, 12, 118), nr.A0H().A06()).A04 = false;
            }
            i10++;
        }
    }
}

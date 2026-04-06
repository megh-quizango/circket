package com.instagram.common.viewpoint.core;

import com.facebook.ads.AdError;
import java.util.Arrays;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public abstract class O5 {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 115);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{11, 77, 81, 72, 73, 93, 90, 64, 81, 70, 71, 64, 93, 64, 93, 85, 88};
    }

    public static void A02(C1990gi c1990gi, AbstractC2155jd abstractC2155jd, boolean z10, O3 o32) {
        if (!C1440Up.A2E(c1990gi)) {
            C1396Sx c1396Sx = new C1396Sx(c1990gi);
            C1262No c1262NoA07 = abstractC2155jd.A29().A0H().A07();
            c1396Sx.A0e(new VI(abstractC2155jd.A2E(), c1990gi.A0A()));
            if (c1262NoA07 == null) {
                o32.AFF(AdError.CACHE_ERROR);
                return;
            }
            if (c1262NoA07.A0Y()) {
                o32.AFG();
                return;
            }
            C1392St c1392St = new C1392St(c1262NoA07.A0L(), abstractC2155jd.A1D(), abstractC2155jd.A10());
            c1392St.A04 = true;
            c1392St.A03 = A00(0, 5, 86);
            switch (O2.A00[c1262NoA07.A0G().ordinal()]) {
                case 1:
                case 2:
                    c1396Sx.A0Y(c1392St);
                    break;
            }
            c1396Sx.A0c(new C1394Sv(abstractC2155jd.A2C().A01(), -1, -1, abstractC2155jd.A1D(), abstractC2155jd.A10()));
            c1396Sx.A0c(new C1394Sv(c1262NoA07.A0K(), -1, -1, abstractC2155jd.A1D(), abstractC2155jd.A10()));
            O0.A00(abstractC2155jd, c1396Sx, A00(5, 12, 71));
            c1396Sx.A0X(new C2133jA(c1990gi, o32, c1396Sx, c1262NoA07, z10), new C1389Sq(abstractC2155jd.A1D(), abstractC2155jd.A10()));
            return;
        }
        o32.AFG();
    }
}

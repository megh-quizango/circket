package com.instagram.common.viewpoint.core;

import android.content.ActivityNotFoundException;
import android.net.Uri;
import android.util.Log;
import java.util.Arrays;
import java.util.Map;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C1669bV {
    public static long A0F;
    public static byte[] A0G;
    public static String[] A0H = {"R0SbMgWAoC497HVFrz", "HjDMjTQFKfQjEPdjddKMHVEmssyIO6xJ", "qLmiUd82g2mhrwqPXxjSPUm4NIZHyVr2", "b8w5", "5ahVLoWejnV8u5u0zxB2Y4aA1Z0H734m", "82nB4Ww4zktBcOGVc7", "fE0nEfPNcAkneFTlCeTsSM9yzZ1yQJUc", "9xmO"};
    public InterfaceC1240Mr A00;
    public AbstractC1242Mt A01;
    public AbstractC2155jd A02;
    public XS A03;
    public InterfaceC1505Xh A04;
    public InterfaceC1668bU A05;
    public boolean A06;
    public final C1254Ng A07;
    public final C1990gi A08;
    public final VA A09;
    public final Y2 A0A;
    public final InterfaceC1531Yh A0B;
    public final C1935fp A0C;
    public final String A0D;
    public final boolean A0E;

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0G, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 19);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        byte[] bArr = {119, -120, 117, 118, -87, -88, -88, -93, -94, 119, -96, -99, -105, -97, -128, -99, -89, -88, -103, -94, -103, -90, 115, -96, -96, -99, -96, 78, -109, -90, -109, -111, -93, -94, -105, -100, -107, 78, -113, -111, -94, -105, -99, -100, -100, -55, -55, -58, -55, 119, -50, -65, -64, -61, -68, 119, -58, -57, -68, -59, -64, -59, -66, 119, -55, -46, -49, -55, -47, -59, -39, -43, -37, -40, -55, -53};
        String[] strArr = A0H;
        if (strArr[4].charAt(11) == strArr[6].charAt(11)) {
            throw new RuntimeException();
        }
        A0H[5] = "";
        A0G = bArr;
    }

    static {
        A03();
        A0F = 0L;
    }

    public C1669bV(C1990gi c1990gi, String str, C1935fp c1935fp, Y2 y22, VA va2, C1254Ng c1254Ng) {
        this(c1990gi, str, c1935fp, y22, va2, c1254Ng, new C1189Ks());
    }

    public C1669bV(C1990gi c1990gi, String str, C1935fp c1935fp, Y2 y22, VA va2, C1254Ng c1254Ng, InterfaceC1531Yh interfaceC1531Yh) {
        this.A0E = true;
        this.A08 = c1990gi;
        this.A0D = str;
        this.A0C = c1935fp;
        this.A0A = y22;
        this.A09 = va2;
        this.A07 = c1254Ng;
        this.A0B = interfaceC1531Yh;
    }

    public C1669bV(C1990gi c1990gi, String str, C1935fp c1935fp, Y2 y22, VA va2, C1254Ng c1254Ng, InterfaceC1531Yh interfaceC1531Yh, InterfaceC1505Xh interfaceC1505Xh) {
        this.A0E = true;
        this.A08 = c1990gi;
        this.A0D = str;
        this.A0C = c1935fp;
        this.A0A = y22;
        this.A09 = va2;
        this.A07 = c1254Ng;
        this.A0B = interfaceC1531Yh;
        this.A04 = interfaceC1505Xh;
    }

    private EnumC1239Mq A00(String str, String str2, Map<String, String> map) {
        String strA01 = A01(0, 22, 33);
        EnumC1239Mq actionOutcome = EnumC1239Mq.A09;
        try {
            YB.A0c(map, this.A02);
            Uri uriA00 = XB.A00(str2);
            if (this.A01 == null) {
                this.A01 = C1243Mu.A01(this.A08, this.A09, str, uriA00, new C1647b9(map).A03(this.A0C).A02(this.A0A).A05(), true, this.A06, this.A07);
                A02();
            }
            if (this.A01 instanceof AnonymousClass87) {
                ((AnonymousClass87) this.A01).A0N(this.A03);
            }
            if (this.A01 != null) {
                actionOutcome = this.A01.A0G(map.get(A01(64, 12, 83)));
                if (this.A06 && (this.A01 instanceof AnonymousClass85)) {
                    actionOutcome = EnumC1239Mq.A08;
                }
            }
            if (!(((this.A01 instanceof AnonymousClass84) || (this.A01 instanceof AnonymousClass87)) && YB.A0i(this.A08, actionOutcome, map)) && actionOutcome != EnumC1239Mq.A06) {
                if (this.A05 != null) {
                    this.A05.ADY();
                }
                this.A0B.A4j(this.A0D);
            }
        } catch (ActivityNotFoundException e) {
            Log.e(strA01, A01(44, 20, 68) + str2, e);
        } catch (Exception e10) {
            Log.e(strA01, A01(22, 22, 27), e10);
        }
        return actionOutcome;
    }

    private void A02() {
        if (this.A01 != null && this.A01.A0E() == null && this.A00 != null) {
            this.A01.A0F(this.A00);
        }
    }

    public static boolean A04(C1990gi c1990gi) {
        boolean zA2w = C1440Up.A2w(c1990gi);
        int iA07 = C1440Up.A07(c1990gi);
        long jCurrentTimeMillis = System.currentTimeMillis() - A0F;
        if (zA2w && A0F > 0 && jCurrentTimeMillis < iA07) {
            return true;
        }
        A0F = System.currentTimeMillis();
        return false;
    }

    public final EnumC1239Mq A05(String str, String str2, Map<String, String> extraData) {
        EnumC1239Mq enumC1239MqA00 = EnumC1239Mq.A09;
        new VI(str, this.A09).A04(VH.A0J, extraData);
        if (this.A0A.A09(this.A08)) {
            this.A09.AB6(str, extraData);
        } else {
            enumC1239MqA00 = A00(str, str2, extraData);
            if (this.A02 != null && this.A02.A29().A0L() != null && this.A04 != null) {
                XI.A07(this.A08.A02(), this.A02.A29().A0L(), this.A04);
            }
        }
        return enumC1239MqA00;
    }

    public final InterfaceC1240Mr A06() {
        if (this.A01 != null) {
            InterfaceC1240Mr interfaceC1240MrA0E = this.A01.A0E();
            String[] strArr = A0H;
            if (strArr[4].charAt(11) == strArr[6].charAt(11)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0H;
            strArr2[4] = "m9EeWSKmUQIcAT4bR8TqW1uNxXCrncrR";
            strArr2[6] = "ZpUrOoewPl5vbi76KZuNJwABiWDkIMaY";
            return interfaceC1240MrA0E;
        }
        return null;
    }

    public final void A07(InterfaceC1240Mr interfaceC1240Mr) {
        this.A00 = interfaceC1240Mr;
        A02();
    }

    public final void A08(AbstractC2155jd abstractC2155jd) {
        this.A02 = abstractC2155jd;
    }

    public final void A09(XS xs) {
        this.A03 = xs;
    }

    public final void A0A(InterfaceC1505Xh interfaceC1505Xh) {
        this.A04 = interfaceC1505Xh;
    }

    public final void A0B(InterfaceC1668bU interfaceC1668bU) {
        this.A05 = interfaceC1668bU;
    }

    public final void A0C(boolean z10) {
        this.A06 = z10;
    }
}

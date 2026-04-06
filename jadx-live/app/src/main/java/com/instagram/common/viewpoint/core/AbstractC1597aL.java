package com.instagram.common.viewpoint.core;

import android.text.TextUtils;
import java.util.Locale;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public abstract class AbstractC1597aL {
    public static String[] A00 = {"JDSePW2HSG4YeS6gtlV", "82T2GFaLeV3aTbLMJos0KxEKOb8V", "eQCDfbwHDs1I63LCwtRfVvk7aOq68Yi1", "mKAtiPzaErPw2g5AsekgNJUywNJKgzbn", "W6CrCk7jl5WmpSSnHELA9a4ylCy3ZwGN", "yC8I8b2mmbmFe3RpkHIpYdmwx30s8PcH", "t7vLS6XVWI7z", "7V80TKFhnzYK6cwmq9Eavbn4uXT7"};

    public static EnumC1601aP A00(AbstractC2155jd abstractC2155jd) {
        if (abstractC2155jd.A2U()) {
            EnumC1601aP enumC1601aP = EnumC1601aP.A02;
            if (A00[3].charAt(31) != 'n') {
                throw new RuntimeException();
            }
            A00[0] = "myUXVCGo2IYKrTscb4wiG";
            return enumC1601aP;
        }
        return EnumC1601aP.A03;
    }

    public static void A01(C1990gi c1990gi, EnumC1598aM enumC1598aM) {
        c1990gi.A0F().AAz(enumC1598aM.name().toLowerCase(Locale.US));
    }

    public static void A02(C1990gi c1990gi, EnumC1598aM enumC1598aM) {
        c1990gi.A0F().AB9(enumC1598aM.name().toLowerCase(Locale.US));
    }

    public static void A03(C1990gi c1990gi, EnumC1598aM enumC1598aM) {
        c1990gi.A0F().AC7(enumC1598aM.name().toLowerCase(Locale.US));
    }

    public static void A04(C1990gi c1990gi, EnumC1598aM enumC1598aM) {
        A01(c1990gi, enumC1598aM);
    }

    public static void A05(C1990gi c1990gi, EnumC1598aM enumC1598aM) {
        A02(c1990gi, enumC1598aM);
    }

    public static void A06(C1990gi c1990gi, EnumC1598aM enumC1598aM) {
        A03(c1990gi, enumC1598aM);
    }

    public static void A07(VI vi, C1990gi c1990gi, InterfaceC1531Yh interfaceC1531Yh, AbstractC2155jd abstractC2155jd, EnumC1598aM enumC1598aM) {
        if (vi != null) {
            vi.A04(VH.A0A, null);
        }
        if (abstractC2155jd.A2Q()) {
            c1990gi.A0F().AB8(enumC1598aM.name().toLowerCase(Locale.US));
        }
        if (abstractC2155jd.A2U()) {
            c1990gi.A0F().AAy(enumC1598aM.name().toLowerCase(Locale.US));
        }
        C1280Og c1280OgA00 = AbstractC1281Oh.A00(c1990gi.A02());
        C1986ge c1986geA02 = c1990gi.A02();
        if (A00[6].length() != 12) {
            throw new RuntimeException();
        }
        A00[0] = "Fh7";
        if (c1280OgA00.A0O(c1986geA02, true)) {
            if (interfaceC1531Yh != null) {
                interfaceC1531Yh.AAo(abstractC2155jd.A2E(), abstractC2155jd.A2C());
            }
        } else {
            if (TextUtils.isEmpty(abstractC2155jd.A2C().A00())) {
                return;
            }
            X6.A0O(new X6(), c1990gi, XB.A00(abstractC2155jd.A2C().A00()), abstractC2155jd.A2E());
        }
    }
}

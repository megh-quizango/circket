package com.instagram.common.viewpoint.core;

import android.os.Bundle;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.q7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C2539q7 implements AnonymousClass24 {
    public final C2544qC A00;

    @Deprecated
    public final AW A01;
    public final C2542qA A02;
    public final AnonymousClass32 A03;

    @Deprecated
    public final C2541q9 A04;
    public final C2534q2 A05;
    public final String A06;
    public static String[] A07 = {"wAM8vtdO0lmHfSdh0aX8JSKdnwpCp9D2", "", "J6SB4ddL0FfEeVIHYuGnUGetWM2QRdUO", "0HTq7SjPEUFdYYph8tikUta3pLjb69Rn", "wGA6vSFg01QHk42FD2L8p637KRkqAXcn", "9eG6h6QaFREs2gWO0", "Z5vutuZNVsi2rK7c87KXUNl8wBJYnGEL", "V2BGt2aUfGoyLxnwwGFsOMeTNor3H3xe"};
    public static final C2539q7 A09 = new C07462u().A05();
    public static final AnonymousClass23<C2539q7> A08 = new AnonymousClass23() { // from class: com.facebook.ads.redexgen.X.qE
        @Override // com.instagram.common.viewpoint.core.AnonymousClass23
        public final AnonymousClass24 A6f(Bundle bundle) {
            return C2539q7.A00(bundle);
        }
    };

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:645)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C2539q7 A00(Bundle bundle) {
        String str = (String) AbstractC07743y.A01(bundle.getString(A02(0), ""));
        Bundle bundle2 = bundle.getBundle(A02(1));
        C2542qA c2542qA = bundle2 == null ? C2542qA.A07 : (C2542qA) C2542qA.A06.A6f(bundle2);
        Bundle bundle3 = bundle.getBundle(A02(2));
        C2534q2 c2534q2 = bundle3 == null ? C2534q2.A0Z : (C2534q2) C2534q2.A0Y.A6f(bundle3);
        Bundle bundle4 = bundle.getBundle(A02(3));
        return new C2539q7(str, bundle4 == null ? AW.A00 : (AW) C2544qC.A05.A6f(bundle4), null, c2542qA, c2534q2);
    }

    public C2539q7(String str, AW aw, C2541q9 c2541q9, C2542qA c2542qA, C2534q2 c2534q2) {
        this.A06 = str;
        this.A03 = c2541q9;
        this.A04 = c2541q9;
        this.A02 = c2542qA;
        this.A05 = c2534q2;
        this.A00 = aw;
        this.A01 = aw;
    }

    public static String A02(int i10) {
        return Integer.toString(i10, 36);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2539q7)) {
            return false;
        }
        C2539q7 c2539q7 = (C2539q7) obj;
        if (C5C.A1E(this.A06, c2539q7.A06)) {
            C2544qC c2544qC = this.A00;
            C2544qC c2544qC2 = c2539q7.A00;
            String[] strArr = A07;
            if (strArr[7].charAt(22) != strArr[2].charAt(22)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A07;
            strArr2[7] = "WE1TlvFnuMEFfhCqOSZQGPel0cAOxnij";
            strArr2[2] = "QIjSvgjDyRqWUwkha5pDZVewjWBdao8T";
            if (c2544qC.equals(c2544qC2) && C5C.A1E(this.A03, c2539q7.A03) && C5C.A1E(this.A02, c2539q7.A02) && C5C.A1E(this.A05, c2539q7.A05)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int result = this.A06.hashCode();
        int i10 = result * 31;
        int result2 = this.A03 != null ? this.A03.hashCode() : 0;
        int iHashCode = (((i10 + result2) * 31) + this.A02.hashCode()) * 31;
        C2544qC c2544qC = this.A00;
        String[] strArr = A07;
        String str = strArr[4];
        String str2 = strArr[3];
        int iCharAt = str.charAt(31);
        int result3 = str2.charAt(31);
        if (iCharAt != result3) {
            throw new RuntimeException();
        }
        String[] strArr2 = A07;
        strArr2[7] = "oKnJE1KY80M0C2djBAWfSHeSjkObNKTB";
        strArr2[2] = "bdrBBUaZbF1SVnsIGw0ZL6eMFfyDgZAn";
        int result4 = c2544qC.hashCode();
        return ((iHashCode + result4) * 31) + this.A05.hashCode();
    }
}

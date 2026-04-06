package com.instagram.common.viewpoint.core;

import android.os.Handler;
import android.os.Looper;
import java.util.Arrays;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.r5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C2582r5 {
    public static C2582r5 A03;
    public static InterfaceC2605rX A04;
    public static byte[] A05;
    public static String[] A06 = {"5DKKU3xZINN65fryyoBt5QQPLIMTkohn", "LFzimA69beWaSFXyztzupLxdNfHOQ", "XSuolM5aqTyza3oApgyv2R2QmsMDCJc3", "zWK24MgLV", "4", "qJClZMWv8", "0fmkfxUqb1vnRdlz6H0UDHtVT1WIbpOa", "oRXxD"};
    public final ViewpointQeConfig A00;
    public final ViewpointRegistry A01;
    public final C2592rF A02;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            byte b = bArrCopyOfRange[i13];
            if (A06[4].length() == 19) {
                throw new RuntimeException();
            }
            A06[6] = "At1Zr1oMV19x7NxsOWFoG9shzyjt72Ks";
            bArrCopyOfRange[i13] = (byte) ((b - i12) - 7);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A05 = new byte[]{-89, -74, -87, -91, -72, -87};
    }

    static {
        A03();
        A03 = null;
        A04 = null;
    }

    public C2582r5(ViewpointQeConfig viewpointQeConfig, AbstractC2597rL abstractC2597rL, C2592rF c2592rF, ViewpointRegistry viewpointRegistry) {
        this.A00 = viewpointQeConfig;
        this.A01 = viewpointRegistry;
        this.A02 = c2592rF;
        abstractC2597rL.A03(new C0927Aj(c2592rF));
    }

    public static ScanDelayController A00(int i10) {
        if (0 == 0) {
            return null;
        }
        throw new NullPointerException(A02(0, 6, 61));
    }

    public static C2582r5 A01(ViewpointQeConfig viewpointQeConfig, AbstractC2597rL abstractC2597rL, InterfaceC2602rQ interfaceC2602rQ, InterfaceC0928Al interfaceC0928Al, ViewpointAutoOcclusion viewpointAutoOcclusion) {
        C2582r5 c2582r5 = A03;
        if (c2582r5 != null) {
            return c2582r5;
        }
        ViewpointRegistry viewpointRegistry = new ViewpointRegistry(viewpointQeConfig);
        CK ck = CK.A00;
        Handler handler = new Handler(Looper.getMainLooper());
        A00(100);
        return new C2582r5(viewpointQeConfig, abstractC2597rL, new C2592rF(viewpointQeConfig, interfaceC2602rQ, ck, interfaceC0928Al, viewpointRegistry, viewpointAutoOcclusion, handler, null), viewpointRegistry);
    }

    public final void A04(InterfaceC2596rK interfaceC2596rK) {
        this.A02.A0H(interfaceC2596rK);
    }

    public final void A05(InterfaceC2594rI interfaceC2594rI) {
        this.A02.A0I(interfaceC2594rI);
    }

    public final void A06(DspViewableNode dspViewableNode) {
        A07(dspViewableNode, null);
    }

    public final void A07(DspViewableNode dspViewableNode, C2603rU c2603rU) {
        if (this.A00.A00 && c2603rU != null) {
            this.A01.A06(dspViewableNode, c2603rU);
        } else {
            this.A01.A05(dspViewableNode);
        }
    }

    public final void A08(DspViewableNode dspViewableNode, C2603rU c2603rU, C2599rN c2599rN) {
        if (this.A00.A00 && c2603rU != null) {
            this.A01.A07(dspViewableNode, c2603rU, c2599rN);
        } else {
            this.A01.A08(dspViewableNode, c2599rN);
        }
    }

    public final void A09(DspViewableNode dspViewableNode, C2599rN c2599rN) {
        A08(dspViewableNode, null, c2599rN);
    }
}

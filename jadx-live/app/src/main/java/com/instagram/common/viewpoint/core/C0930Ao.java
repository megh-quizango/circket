package com.instagram.common.viewpoint.core;

import android.view.View;
import androidx.media3.common.PlaybackException;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ao, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C0930Ao implements SharedViewpointManager {
    public static boolean A07;
    public static byte[] A08;
    public InterfaceC2606rY A00;
    public InterfaceC2594rI A01;
    public C2582r5 A02;
    public final InterfaceC2595rJ A04;
    public final ViewpointQeConfig A05;
    public final LinkedHashMap<Integer, Runnable> A06 = new LinkedHashMap<>();
    public final InterfaceC2594rI A03 = new C0931Ap(this);

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) + PlaybackException.ERROR_CODE_NOT_AVAILABLE_IN_REGION);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A08 = new byte[]{-28};
    }

    static {
        A04();
        A07 = false;
    }

    public C0930Ao(ViewpointQeConfig viewpointQeConfig, InterfaceC2606rY interfaceC2606rY, InterfaceC2595rJ interfaceC2595rJ) {
        this.A05 = viewpointQeConfig;
        this.A00 = interfaceC2606rY;
        this.A04 = interfaceC2595rJ;
    }

    public static C0930Ao A01() {
        return new C0930Ao(new ViewpointQeConfig(), new C0933Ar(), null);
    }

    private void A05(AbstractC2597rL abstractC2597rL, InterfaceC2602rQ interfaceC2602rQ, InterfaceC0928Al interfaceC0928Al, ViewpointAutoOcclusion viewpointAutoOcclusion) {
        this.A02 = C2582r5.A01(this.A05, abstractC2597rL, interfaceC2602rQ, interfaceC0928Al, viewpointAutoOcclusion);
        if (0 != 0) {
            this.A02.A04(null);
        }
        this.A02.A05(this.A03);
    }

    private void A06(DspViewableNode dspViewableNode, C2603rU c2603rU) {
        C2582r5 c2582r5 = this.A02;
        if (c2582r5 != null && dspViewableNode != null) {
            if (this.A05.A00 && c2603rU != null) {
                c2582r5.A07(dspViewableNode, c2603rU);
            } else {
                c2582r5.A06(dspViewableNode);
            }
        }
    }

    private void A07(DspViewableNode dspViewableNode, C2603rU c2603rU, C2599rN c2599rN) {
        C2582r5 c2582r5 = this.A02;
        if (c2582r5 != null && dspViewableNode != null && c2599rN != null) {
            if (this.A05.A00 && c2603rU != null) {
                c2599rN.A02 = dspViewableNode.hashCode() + A02(0, 1, 27) + c2599rN.A08 + c2603rU;
                c2582r5.A08(dspViewableNode, c2603rU, c2599rN);
            } else {
                c2582r5.A09(dspViewableNode, c2599rN);
            }
        }
    }

    public final void A08(View view) {
        A06(view != null ? ViewpointViewNode.A00(view) : null, null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.rN != com.instagram.common.viewpoint.core.ViewpointData<?, ?> */
    public final void A09(View view, C2599rN<?, ?> c2599rN) {
        A07(view != null ? ViewpointViewNode.A00(view) : null, null, c2599rN);
    }

    public final void A0A(AbstractC2597rL abstractC2597rL, View view) {
        if (abstractC2597rL != null && view != null) {
            A05(abstractC2597rL, new C0932Aq(view, this.A00), new C07221u(null), null);
        }
    }
}

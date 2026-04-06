package com.instagram.common.viewpoint.core;

import android.content.Context;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderImpl;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public final class ZR implements TA {
    public static ZR A07;
    public static byte[] A08;
    public InterfaceC1220Lx A00;
    public T1 A01;
    public T9 A02;
    public TP A03;
    public U7 A04;
    public VM A05;
    public CY A06;

    static {
        A07();
    }

    public static String A06(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 118);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A08 = new byte[]{44, 62, 76, 76, 66, 72, 71, -7, 61, 58, 77, 58, -7, 66, 71, 66, 77, 66, 58, 69, 66, 83, 62, 61, 28, -13, -19, 32, 27, -15, 28, 15, 26, 25, 28, 30, -3, 15, 29, 29, 19, 25, 24, -18, 11, 30, 11, -13, 24, 19, 30, 19, 11, 22, 19, 36, 15, 14};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:645)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final synchronized void A0C(C1986ge c1986ge) {
        if (this.A06 != null) {
            return;
        }
        this.A03 = A01(c1986ge);
        this.A06 = A05(c1986ge, this.A03, A03(c1986ge));
        A09(c1986ge, A00(c1986ge, this.A06));
        A0A(c1986ge, this.A06);
        A0B(c1986ge, this.A06);
        if (this.A06 != null) {
            this.A06.A6d();
        }
    }

    public static SR A00(C1986ge c1986ge, CY cy) {
        if (!C1440Up.A1r(c1986ge) || cy == null) {
            return null;
        }
        return SS.A00().A00(cy);
    }

    public static TP A01(C1986ge c1986ge) {
        return TQ.A00().A00(c1986ge, new C1689bp());
    }

    public static synchronized ZR A02() {
        if (A07 == null) {
            A07 = new ZR();
        }
        return A07;
    }

    public static InterfaceC1941fv A03(C1986ge c1986ge) {
        if (!C1440Up.A1n(c1986ge)) {
            return null;
        }
        return C1959gD.A01(c1986ge);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.instagram.common.viewpoint.core.TA
    /* JADX INFO: renamed from: A04, reason: merged with bridge method [inline-methods] */
    public final synchronized CY A9F() {
        return this.A06;
    }

    public static CY A05(C1986ge c1986ge, TP tp, InterfaceC1941fv interfaceC1941fv) {
        if (!C1440Up.A2m(c1986ge) || interfaceC1941fv == null || ProcessUtils.isRemoteRenderingProcess()) {
            return null;
        }
        return AbstractC1982ga.A00().A00(c1986ge, tp, interfaceC1941fv, WI.A04(c1986ge), new ZW(new WA(c1986ge, A06(0, 0, 9), null, EnumC1465Vq.A08, 0, new C1469Vu(), AbstractC1517Xt.A01(C1440Up.A0N(c1986ge)), null, null, new C2109ij()), c1986ge), C1980gY.A00().A00());
    }

    public static void A08() {
        AbstractC1473Vy.A05(A06(30, 28, 52), A06(0, 24, 99), A06(24, 6, 68));
    }

    public static void A09(C1986ge c1986ge, SR sr) {
        if (!C1440Up.A1r(c1986ge) || sr == null) {
            return;
        }
        SP.A00().A00(sr, c1986ge);
    }

    public static void A0A(C1986ge c1986ge, CY cy) {
        if (!C1440Up.A0m(c1986ge) || cy == null) {
            return;
        }
        new C1385Sm(c1986ge, cy, new C1386Sn(), DynamicLoaderImpl.getBidderTokenProviderApi().A00());
    }

    public static void A0B(C1986ge c1986ge, CY cy) {
        if (cy == null) {
            return;
        }
        AbstractC1444Ut.A00(c1986ge, cy);
    }

    @Override // com.instagram.common.viewpoint.core.TA
    public final VA A6n(C1986ge c1986ge) {
        return WW.A01(c1986ge);
    }

    @Override // com.instagram.common.viewpoint.core.TA
    public final synchronized T9 A74(T8 t82) {
        if (this.A02 == null) {
            this.A02 = new C1556Zg(this);
        }
        return this.A02;
    }

    @Override // com.instagram.common.viewpoint.core.TA
    public final synchronized T1 A7G() {
        if (this.A01 == null) {
            this.A01 = new C1991gj();
        }
        return this.A01;
    }

    @Override // com.instagram.common.viewpoint.core.TA
    public final synchronized TP A7l(T8 t82) {
        if (this.A03 == null) {
            this.A03 = A01(t82.A02());
        }
        return this.A03;
    }

    @Override // com.instagram.common.viewpoint.core.TA
    public final synchronized InterfaceC1401Tc A7n(T8 t82) {
        return new C1884f0(t82);
    }

    @Override // com.instagram.common.viewpoint.core.TA
    public final synchronized TB A7x(final T8 t82) {
        return new AbstractC1688bo(t82) { // from class: com.facebook.ads.redexgen.X.72
            @Override // com.instagram.common.viewpoint.core.TB
            public final boolean A9m() {
                return TextureViewSurfaceTextureListenerC0990Cz.A09();
            }

            @Override // com.instagram.common.viewpoint.core.TB
            public final void ACP() {
                U2.A06(C1363Rp.A09(super.A00));
            }

            @Override // com.instagram.common.viewpoint.core.TB
            public final void ACn() {
                U2.A07(C1363Rp.A09(super.A00));
            }

            @Override // com.instagram.common.viewpoint.core.TB
            public final void ADI(C1986ge c1986ge) {
                OP.A01(c1986ge);
            }
        };
    }

    @Override // com.instagram.common.viewpoint.core.TA
    public final synchronized InterfaceC1220Lx A8C(T8 t82) {
        if (!C1440Up.A13(t82)) {
            return null;
        }
        if (this.A00 == null) {
            this.A00 = AbstractC1221Ly.A00().A00(new C1652bE(t82));
        }
        return this.A00;
    }

    @Override // com.instagram.common.viewpoint.core.TA
    public final synchronized TD A8y(T8 t82) {
        return new C1626ao(t82);
    }

    @Override // com.instagram.common.viewpoint.core.TA
    public final C1986ge A8z(Context context) {
        C1986ge sdkContext = T7.A00();
        if (sdkContext == null) {
            C1986ge sdkContext2 = new C1986ge(context, this);
            T7.A01(sdkContext2);
            return sdkContext2;
        }
        return sdkContext;
    }

    @Override // com.instagram.common.viewpoint.core.TA
    public final synchronized VM A90(C1986ge c1986ge) {
        if (this.A05 == null) {
            this.A05 = new XP(c1986ge);
        }
        return this.A05;
    }

    @Override // com.instagram.common.viewpoint.core.TA
    public final synchronized U7 A96() {
        if (this.A04 == null) {
            this.A04 = new U7();
            A08();
        }
        return this.A04;
    }
}

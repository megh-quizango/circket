package com.instagram.common.viewpoint.core;

import android.net.Uri;
import android.view.Surface;
import java.util.Arrays;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C1917fX {
    public static byte[] A02;
    public final AA A00;
    public final C2358nA A01 = new C2358nA();

    static {
        A02();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 50);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{-64, -54, -66, -64, 1, -1, 19, 17, 3, -64, -66, -40, -66, -64, -74, -64, -76, -74, 6, -7, 2, -8, -7, 6, -7, 6, -35, 2, -8, -7, 12, -74, -76, -50, -76, -74, -54, 37, -9, -6, 9, 16, -73, 2, -6, 8, 8, -10, -4, -6, -73, -75, -49, -75, -73, -75, 92, -82, -77, -86, -97, 92, 90, 116, 90, 92};
    }

    public C1917fX(C1990gi c1990gi) {
        InterfaceC1029Em trackSelectionFactory = new C2375nR(this.A01);
        C09079h c09079h = new C09079h(trackSelectionFactory);
        AnonymousClass74 loadControl = new C2468ox();
        this.A00 = AbstractC08296b.A00(new C2465ou(c1990gi), c09079h, loadControl, this.A01);
    }

    public static String A01(C2531pz c2531pz) {
        boolean z10 = c2531pz instanceof AD;
        String strA00 = A00(36, 2, 118);
        String strA002 = A00(0, 14, 108);
        if (z10) {
            AD ad = (AD) c2531pz;
            return A00(55, 11, 8) + ad.A03 + A00(14, 22, 98) + ad.A02 + strA002 + ad.getCause() + strA00;
        }
        return A00(41, 14, 99) + c2531pz.getMessage() + strA002 + c2531pz.getCause() + strA00;
    }

    public static boolean A03() {
        return true;
    }

    public final int A04() {
        return this.A00.A0I();
    }

    public final int A05() {
        return this.A00.A00();
    }

    public final long A06() {
        return this.A00.A7e();
    }

    public final long A07() {
        return this.A00.A7s();
    }

    public final C1915fV A08() {
        C2550qI vf = this.A00.A0K();
        if (vf == null) {
            return null;
        }
        return new C1915fV(vf.A0L, vf.A0A);
    }

    public final void A09() {
        this.A00.A0L();
    }

    public final void A0A() {
        this.A00.A02();
    }

    public final void A0B() {
        this.A00.A01();
    }

    public final void A0C(float f) {
        this.A00.A0M(f);
    }

    public final void A0D(long j10) {
        this.A00.A04(j10);
    }

    public final void A0E(Surface surface) {
        this.A00.A0N(surface);
    }

    public final void A0F(C1986ge c1986ge, Uri uri) {
        if (C1440Up.A2z(c1986ge, A03())) {
            C1921fb cacheManager = C1921fb.A06(c1986ge);
            C5Y cachedDataSourceFactory = cacheManager.A0H(c1986ge);
            this.A00.A0Q(new C09129o(cachedDataSourceFactory).A04(uri));
            return;
        }
        InterfaceC0988Cx mediaSource = new C09129o(new C2485pE(c1986ge, C5C.A0j(c1986ge, A00(38, 3, 100)), this.A01)).A04(uri);
        this.A00.A0Q(mediaSource);
    }

    public final void A0G(InterfaceC1914fU interfaceC1914fU) {
        this.A00.A0O(new D6(this, interfaceC1914fU));
    }

    public final void A0H(final InterfaceC1916fW interfaceC1916fW) {
        this.A00.A0P(new InterfaceC2456ol() { // from class: com.facebook.ads.redexgen.X.2s
            @Override // com.instagram.common.viewpoint.core.C5L
            public final void AGa(int i10, int i11, int i12, float f) {
                interfaceC1916fW.AGa(i10, i11, i12, f);
            }
        });
    }

    public final void A0I(boolean z10) {
        this.A00.A0S(z10);
    }

    public final boolean A0J() {
        return this.A00.A0T();
    }

    public final boolean A0K() {
        return this.A00.A0J() != null;
    }
}

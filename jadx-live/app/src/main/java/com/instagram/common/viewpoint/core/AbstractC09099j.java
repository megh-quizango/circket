package com.instagram.common.viewpoint.core;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.Arrays;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9j, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public abstract class AbstractC09099j implements InterfaceC2362nE {
    public int A00;

    @MetaExoPlayerCustomization(type = {"MERGED"}, value = "https://github.com/androidx/media/pull/1742")
    public boolean A01;
    public final int A02;
    public final long[] A03;
    public final C2550qI[] A04;
    public final int A05;
    public final C2513pg A06;
    public final int[] A07;

    /* JADX WARN: Incorrect condition in loop: B:12:0x0044 */
    /* JADX WARN: Incorrect condition in loop: B:7:0x0020 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AbstractC09099j(com.instagram.common.viewpoint.core.C2513pg r5, int[] r6, int r7) {
        /*
            r4 = this;
            r4.<init>()
            int r0 = r6.length
            r3 = 0
            if (r0 <= 0) goto L2f
            r0 = 1
        L8:
            com.instagram.common.viewpoint.core.AbstractC07743y.A08(r0)
            r4.A02 = r7
            java.lang.Object r0 = com.instagram.common.viewpoint.core.AbstractC07743y.A01(r5)
            com.facebook.ads.redexgen.X.pg r0 = (com.instagram.common.viewpoint.core.C2513pg) r0
            r4.A06 = r0
            int r0 = r6.length
            r4.A05 = r0
            int r0 = r4.A05
            com.facebook.ads.redexgen.X.qI[] r0 = new com.instagram.common.viewpoint.core.C2550qI[r0]
            r4.A04 = r0
            r2 = 0
        L1f:
            int r0 = r6.length
            if (r2 >= r0) goto L31
            com.facebook.ads.redexgen.X.qI[] r1 = r4.A04
            r0 = r6[r2]
            com.facebook.ads.redexgen.X.qI r0 = r5.A08(r0)
            r1[r2] = r0
            int r2 = r2 + 1
            goto L1f
        L2f:
            r0 = 0
            goto L8
        L31:
            com.facebook.ads.redexgen.X.qI[] r1 = r4.A04
            com.facebook.ads.redexgen.X.EV r0 = new com.facebook.ads.redexgen.X.EV
            r0.<init>()
            java.util.Arrays.sort(r1, r0)
            int r0 = r4.A05
            int[] r0 = new int[r0]
            r4.A07 = r0
            r2 = 0
        L42:
            int r0 = r4.A05
            if (r2 >= r0) goto L55
            int[] r1 = r4.A07
            com.facebook.ads.redexgen.X.qI[] r0 = r4.A04
            r0 = r0[r2]
            int r0 = r5.A07(r0)
            r1[r2] = r0
            int r2 = r2 + 1
            goto L42
        L55:
            int r0 = r4.A05
            long[] r0 = new long[r0]
            r4.A03 = r0
            r4.A01 = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.instagram.common.viewpoint.core.AbstractC09099j.<init>(com.facebook.ads.redexgen.X.pg, int[], int):void");
    }

    public static /* synthetic */ int A07(C2550qI c2550qI, C2550qI c2550qI2) {
        return c2550qI2.A05 - c2550qI.A05;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2362nE
    public void A5x() {
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2362nE
    public void A6K() {
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1033Eq
    public final C2550qI A8B(int i10) {
        return this.A04[i10];
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1033Eq
    public final int A8H(int i10) {
        return this.A07[i10];
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2362nE
    public final C2550qI A92() {
        return this.A04[A93()];
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1033Eq
    public final C2513pg A9L() {
        return this.A06;
    }

    /* JADX WARN: Incorrect condition in loop: B:4:0x0003 */
    @Override // com.instagram.common.viewpoint.core.InterfaceC1033Eq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int AA6(int r3) {
        /*
            r2 = this;
            r1 = 0
        L1:
            int r0 = r2.A05
            if (r1 >= r0) goto Lf
            int[] r0 = r2.A07
            r0 = r0[r1]
            if (r0 != r3) goto Lc
            return r1
        Lc:
            int r1 = r1 + 1
            goto L1
        Lf:
            r0 = -1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.instagram.common.viewpoint.core.AbstractC09099j.AA6(int):int");
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2362nE
    public void AFJ(float f) {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC09099j abstractC09099j = (AbstractC09099j) obj;
        return this.A06 == abstractC09099j.A06 && Arrays.equals(this.A07, abstractC09099j.A07);
    }

    public final int hashCode() {
        if (this.A00 == 0) {
            this.A00 = (System.identityHashCode(this.A06) * 31) + Arrays.hashCode(this.A07);
        }
        return this.A00;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1033Eq
    public final int length() {
        return this.A07.length;
    }
}

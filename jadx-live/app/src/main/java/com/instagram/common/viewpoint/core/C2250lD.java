package com.instagram.common.viewpoint.core;

import androidx.media3.common.C;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import java.io.IOException;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C2250lD implements H1 {
    public static String[] A02 = {"icMuAGNUwG3qooMsLkIelsXOgqR", "wZwGdqwzUfLFhHeDnVqZXfrekI2t19Nm", "6NjHclQwJEhKen4shQzzT38fKShvFJl3", "cwvHChui6ScrilPVLNLxDwwq1RZibmTM", "KGSyfhH5I6lVnEy0NkdKQy5Ija", "JgLMaajFBM7mBqcCk", "W9ygPHkeZ", ""};
    public final C07974v A00;
    public final AnonymousClass53 A01;

    public C2250lD(AnonymousClass53 anonymousClass53) {
        this.A01 = anonymousClass53;
        this.A00 = new C07974v();
    }

    private C1093Gz A00(C07974v c07974v, long scrValue, long scrTimeUs) {
        int iA09 = -1;
        int iA092 = -1;
        long j10 = C.TIME_UNSET;
        while (c07974v.A07() >= 4) {
            if (C2249lC.A00(c07974v.A0l(), c07974v.A09()) != 442) {
                c07974v.A0g(1);
            } else {
                c07974v.A0g(4);
                long jA06 = L6.A06(c07974v);
                if (jA06 != C.TIME_UNSET) {
                    long jA062 = this.A01.A06(jA06);
                    if (jA062 > scrValue) {
                        if (j10 == C.TIME_UNSET) {
                            return C1093Gz.A04(jA062, scrTimeUs);
                        }
                        return C1093Gz.A03(((long) iA09) + scrTimeUs);
                    }
                    int startOfLastPacketPosition = A02[1].charAt(26);
                    if (startOfLastPacketPosition == 113) {
                        throw new RuntimeException();
                    }
                    String[] strArr = A02;
                    strArr[3] = "JRu5yfiOOmZm3e1j9KGmxzziCqUEhgmX";
                    strArr[2] = "rPvZuTIICj36zhJU166yjphfEhohU7nm";
                    long lastScrTimeUsInRange = SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US + jA062;
                    if (lastScrTimeUsInRange > scrValue) {
                        return C1093Gz.A03(((long) c07974v.A09()) + scrTimeUs);
                    }
                    j10 = jA062;
                    iA09 = c07974v.A09();
                }
                A01(c07974v);
                iA092 = c07974v.A09();
            }
        }
        if (j10 != C.TIME_UNSET) {
            return C1093Gz.A05(j10, ((long) iA092) + scrTimeUs);
        }
        return C1093Gz.A03;
    }

    /* JADX WARN: Incorrect condition in loop: B:22:0x005b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void A01(com.instagram.common.viewpoint.core.C07974v r5) {
        /*
            int r4 = r5.A0A()
            int r1 = r5.A07()
            r0 = 10
            if (r1 >= r0) goto L10
            r5.A0f(r4)
            return
        L10:
            r0 = 9
            r5.A0g(r0)
            int r0 = r5.A0I()
            r1 = r0 & 7
            int r0 = r5.A07()
            if (r0 >= r1) goto L25
            r5.A0f(r4)
            return
        L25:
            r5.A0g(r1)
            int r0 = r5.A07()
            r3 = 4
            if (r0 >= r3) goto L33
            r5.A0f(r4)
            return
        L33:
            byte[] r1 = r5.A0l()
            int r0 = r5.A09()
            int r1 = com.instagram.common.viewpoint.core.C2249lC.A01(r1, r0)
            r0 = 443(0x1bb, float:6.21E-43)
            if (r1 != r0) goto L57
            r5.A0g(r3)
            int r1 = r5.A0M()
            int r0 = r5.A07()
            if (r0 >= r1) goto L54
            r5.A0f(r4)
            return
        L54:
            r5.A0g(r1)
        L57:
            int r0 = r5.A07()
            if (r0 < r3) goto L71
            byte[] r1 = r5.A0l()
            int r0 = r5.A09()
            int r1 = com.instagram.common.viewpoint.core.C2249lC.A01(r1, r0)
            r0 = 442(0x1ba, float:6.2E-43)
            if (r1 == r0) goto L71
            r0 = 441(0x1b9, float:6.18E-43)
            if (r1 != r0) goto L72
        L71:
            return
        L72:
            int r1 = r1 >>> 8
            r0 = 1
            if (r1 == r0) goto L78
            goto L71
        L78:
            r5.A0g(r3)
            int r1 = r5.A07()
            r0 = 2
            if (r1 >= r0) goto L86
            r5.A0f(r4)
            return
        L86:
            int r2 = r5.A0M()
            int r1 = r5.A0A()
            int r0 = r5.A09()
            int r0 = r0 + r2
            int r0 = java.lang.Math.min(r1, r0)
            r5.A0f(r0)
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: com.instagram.common.viewpoint.core.C2250lD.A01(com.facebook.ads.redexgen.X.4v):void");
    }

    @Override // com.instagram.common.viewpoint.core.H1
    public final void AFs() {
        this.A00.A0i(C5C.A07);
    }

    @Override // com.instagram.common.viewpoint.core.H1
    public final C1093Gz AIw(InterfaceC2341ms interfaceC2341ms, long j10) throws IOException {
        long jA8n = interfaceC2341ms.A8n();
        int iMin = (int) Math.min(20000L, interfaceC2341ms.A8O() - jA8n);
        this.A00.A0d(iMin);
        interfaceC2341ms.AGt(this.A00.A0l(), 0, iMin);
        return A00(this.A00, j10, jA8n);
    }
}

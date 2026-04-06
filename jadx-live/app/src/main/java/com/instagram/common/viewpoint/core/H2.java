package com.instagram.common.viewpoint.core;

import java.io.IOException;
import java.util.Arrays;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public abstract class H2 {
    public static byte[] A04;
    public static String[] A05 = {"uP2VmRjmPrkQ", "gRGWgf4lLYF9Rif8PQPDNbGokb9BUMtV", "bSjOyzwe8Lqn79dPeHIi8kfJVgfNJaEZ", "7R1XMZQjg8S2TiXm1wE8kLqT1leJFKD3", "sD", "qKJRf3b", "Q40N8hoONMcQBFaHNU", "iAP6W7CwppN1UlUQVXHbR"};
    public C1090Gw A00;
    public final int A01;
    public final C2348n0 A02;
    public final H1 A03;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 35);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A04 = new byte[]{7, 32, 56, 47, 34, 39, 42, 110, 45, 47, 61, 43};
    }

    static {
        A03();
    }

    public H2(InterfaceC1091Gx interfaceC1091Gx, H1 h1, long j10, long j11, long j12, long j13, long j14, long j15, int i10) {
        this.A03 = h1;
        this.A01 = i10;
        this.A02 = new C2348n0(interfaceC1091Gx, j10, j11, j12, j13, j14, j15);
    }

    private final int A00(InterfaceC2341ms interfaceC2341ms, long j10, HV hv) {
        if (j10 != interfaceC2341ms.A8n()) {
            hv.A00 = j10;
            return 1;
        }
        if (A05[5].length() != 7) {
            throw new RuntimeException();
        }
        A05[4] = "eb0wJDSKJb6zWnRAqReB9UTGfXv";
        return 0;
    }

    private final C1090Gw A01(long j10) {
        return new C1090Gw(j10, this.A02.A05(j10), this.A02.A05, this.A02.A02, this.A02.A04, this.A02.A01, this.A02.A00);
    }

    private final void A04(boolean z10, long j10) {
        this.A00 = null;
        this.A03.AFs();
    }

    private final boolean A05(InterfaceC2341ms interfaceC2341ms, long j10) throws IOException {
        long jA8n = j10 - interfaceC2341ms.A8n();
        if (jA8n >= 0 && jA8n <= 262144) {
            interfaceC2341ms.AK3((int) jA8n);
            return true;
        }
        return false;
    }

    public final int A06(InterfaceC2341ms interfaceC2341ms, HV hv) throws IOException {
        while (true) {
            C1090Gw c1090Gw = (C1090Gw) AbstractC07743y.A02(this.A00);
            long jA01 = c1090Gw.A01();
            long jA00 = c1090Gw.A00();
            long jA02 = c1090Gw.A02();
            if (jA00 - jA01 <= this.A01) {
                A04(false, jA01);
                String[] strArr = A05;
                if (strArr[3].charAt(1) != strArr[1].charAt(1)) {
                    throw new RuntimeException();
                }
                A05[5] = "cjf3Phs";
                return A00(interfaceC2341ms, jA01, hv);
            }
            if (!A05(interfaceC2341ms, jA02)) {
                return A00(interfaceC2341ms, jA02, hv);
            }
            interfaceC2341ms.AIl();
            C1093Gz c1093GzAIw = this.A03.AIw(interfaceC2341ms, c1090Gw.A04());
            switch (c1093GzAIw.A00) {
                case -3:
                    A04(false, jA02);
                    return A00(interfaceC2341ms, jA02, hv);
                case -2:
                    c1090Gw.A0D(c1093GzAIw.A02, c1093GzAIw.A01);
                    break;
                case -1:
                    c1090Gw.A0C(c1093GzAIw.A02, c1093GzAIw.A01);
                    break;
                case 0:
                    A05(interfaceC2341ms, c1093GzAIw.A01);
                    long floorPosition = c1093GzAIw.A01;
                    A04(true, floorPosition);
                    return A00(interfaceC2341ms, c1093GzAIw.A01, hv);
                default:
                    throw new IllegalStateException(A02(0, 12, 109));
            }
        }
    }

    public final C2348n0 A07() {
        return this.A02;
    }

    public final void A08(long j10) {
        if (this.A00 != null && this.A00.A03() == j10) {
            return;
        }
        this.A00 = A01(j10);
    }

    public final boolean A09() {
        return this.A00 != null;
    }
}

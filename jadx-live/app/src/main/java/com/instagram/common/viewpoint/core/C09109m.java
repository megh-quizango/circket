package com.instagram.common.viewpoint.core;

import android.net.Uri;
import androidx.media3.common.C;
import com.facebook.ads.androidx.media3.common.Timeline;
import java.util.Arrays;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9m, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C09109m extends Timeline {
    public static byte[] A0D;
    public static final C2539q7 A0E;
    public static final Object A0F;
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final C2542qA A07;
    public final C2539q7 A08;
    public final Object A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 50);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A0D = new byte[]{-79, -57, -52, -59, -54, -61, -82, -61, -48, -57, -51, -62, -78, -57, -53, -61, -54, -57, -52, -61};
    }

    static {
        A01();
        A0F = new Object();
        A0E = new C07462u().A03(A00(0, 20, 44)).A00(Uri.EMPTY).A05();
    }

    public C09109m(long j10, long j11, long j12, long j13, long j14, long j15, long j16, boolean z10, boolean z11, boolean z12, Object obj, C2539q7 c2539q7, C2542qA c2542qA) {
        this.A02 = j10;
        this.A06 = j11;
        this.A00 = j12;
        this.A01 = j13;
        this.A04 = j14;
        this.A05 = j15;
        this.A03 = j16;
        this.A0B = z10;
        this.A0A = z11;
        this.A0C = z12;
        this.A09 = obj;
        this.A08 = (C2539q7) AbstractC07743y.A01(c2539q7);
        this.A07 = c2542qA;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C09109m(long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, Object obj, C2539q7 c2539q7) {
        C2542qA c2542qA;
        if (z12) {
            c2542qA = c2539q7.A02;
        } else {
            c2542qA = null;
        }
        this(C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET, j10, j11, j12, j13, z10, z11, false, obj, c2539q7, c2542qA);
    }

    public C09109m(long j10, boolean z10, boolean z11, boolean z12, Object obj, C2539q7 c2539q7) {
        this(j10, j10, 0L, 0L, z10, z11, z12, obj, c2539q7);
    }

    @Override // com.facebook.ads.androidx.media3.common.Timeline
    public final int A06() {
        return 1;
    }

    @Override // com.facebook.ads.androidx.media3.common.Timeline
    public final int A07() {
        return 1;
    }

    @Override // com.facebook.ads.androidx.media3.common.Timeline
    public final int A0A(Object obj) {
        return A0F.equals(obj) ? 0 : -1;
    }

    @Override // com.facebook.ads.androidx.media3.common.Timeline
    public final C2517pl A0I(int i10, C2517pl c2517pl, boolean z10) {
        AbstractC07743y.A00(i10, 0, 1);
        return c2517pl.A0F(null, z10 ? A0F : null, 0, this.A01, -this.A05);
    }

    @Override // com.facebook.ads.androidx.media3.common.Timeline
    public final C2515pj A0L(int i10, C2515pj c2515pj, long j10) {
        AbstractC07743y.A00(i10, 0, 1);
        long j11 = this.A03;
        if (this.A0A && !this.A0C && j10 != 0) {
            if (this.A04 == C.TIME_UNSET) {
                j11 = C.TIME_UNSET;
            } else {
                j11 += j10;
                if (j11 > this.A04) {
                    j11 = C.TIME_UNSET;
                }
            }
        }
        return c2515pj.A07(C2515pj.A0K, this.A08, this.A09, this.A02, this.A06, C.TIME_UNSET, this.A0B, this.A0A, null, j11, this.A04, 0, 0, this.A05);
    }

    @Override // com.facebook.ads.androidx.media3.common.Timeline
    public final Object A0M(int i10) {
        AbstractC07743y.A00(i10, 0, 1);
        return A0F;
    }
}

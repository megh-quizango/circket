package va;

import d9.m0;
import d9.n0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends g {
    public final boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l writer, boolean z10) {
        super(writer);
        kotlin.jvm.internal.s.g(writer, "writer");
        this.c = z10;
    }

    @Override // va.g
    public final void d(byte b) {
        if (this.c) {
            d9.z zVar = d9.a0.k;
            j(String.valueOf(b & 255));
        } else {
            d9.z zVar2 = d9.a0.k;
            h(String.valueOf(b & 255));
        }
    }

    @Override // va.g
    public final void f(int i10) {
        if (this.c) {
            d9.d0 d0Var = d9.e0.k;
            j(Long.toString(((long) i10) & 4294967295L, 10));
        } else {
            d9.d0 d0Var2 = d9.e0.k;
            h(Long.toString(((long) i10) & 4294967295L, 10));
        }
    }

    @Override // va.g
    public final void g(long j10) {
        int i10 = 63;
        String str = "0";
        if (this.c) {
            d9.h0 h0Var = d9.i0.k;
            if (j10 != 0) {
                if (j10 > 0) {
                    str = Long.toString(j10, 10);
                } else {
                    char[] cArr = new char[64];
                    long j11 = (j10 >>> 1) / ((long) 5);
                    long j12 = 10;
                    cArr[63] = Character.forDigit((int) (j10 - (j11 * j12)), 10);
                    while (j11 > 0) {
                        i10--;
                        cArr[i10] = Character.forDigit((int) (j11 % j12), 10);
                        j11 /= j12;
                    }
                    str = new String(cArr, i10, 64 - i10);
                }
            }
            j(str);
            return;
        }
        d9.h0 h0Var2 = d9.i0.k;
        if (j10 != 0) {
            if (j10 > 0) {
                str = Long.toString(j10, 10);
            } else {
                char[] cArr2 = new char[64];
                long j13 = (j10 >>> 1) / ((long) 5);
                long j14 = 10;
                cArr2[63] = Character.forDigit((int) (j10 - (j13 * j14)), 10);
                while (j13 > 0) {
                    i10--;
                    cArr2[i10] = Character.forDigit((int) (j13 % j14), 10);
                    j13 /= j14;
                }
                str = new String(cArr2, i10, 64 - i10);
            }
        }
        h(str);
    }

    @Override // va.g
    public final void i(short s10) {
        if (this.c) {
            m0 m0Var = n0.k;
            j(String.valueOf(s10 & 65535));
        } else {
            m0 m0Var2 = n0.k;
            h(String.valueOf(s10 & 65535));
        }
    }
}

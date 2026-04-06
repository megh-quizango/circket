package p3;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Object[] f2841a;
    public transient int[] b;
    public transient int c;
    public transient int[] d;
    public transient long[] e;
    public transient float f;
    public transient int g;

    public final void a(int i10) {
        if (i10 > this.e.length) {
            f(i10);
        }
        if (i10 >= this.g) {
            g(Math.max(2, Integer.highestOneBit(i10 - 1) << 1));
        }
    }

    public final int b(Object obj) {
        int iC = c(obj);
        if (iC == -1) {
            return 0;
        }
        return this.b[iC];
    }

    public final int c(Object obj) {
        int iR = v.r(obj);
        int i10 = this.d[(r1.length - 1) & iR];
        while (i10 != -1) {
            long j10 = this.e[i10];
            if (((int) (j10 >>> 32)) == iR && ea.f0.t(obj, this.f2841a[i10])) {
                return i10;
            }
            i10 = (int) j10;
        }
        return -1;
    }

    public final void d(int i10) {
        com.bumptech.glide.d.n(i10 >= 0, "Initial capacity must be non-negative");
        int iMax = Math.max(i10, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax > ((int) (((double) 1.0f) * ((double) iHighestOneBit))) && (iHighestOneBit = iHighestOneBit << 1) <= 0) {
            iHighestOneBit = 1073741824;
        }
        int[] iArr = new int[iHighestOneBit];
        Arrays.fill(iArr, -1);
        this.d = iArr;
        this.f = 1.0f;
        this.f2841a = new Object[i10];
        this.b = new int[i10];
        long[] jArr = new long[i10];
        Arrays.fill(jArr, -1L);
        this.e = jArr;
        this.g = Math.max(1, (int) (iHighestOneBit * 1.0f));
    }

    public final void e(Object obj, int i10) {
        long j10;
        if (i10 <= 0) {
            throw new IllegalArgumentException(a5.a.h(i10, "count must be positive but was: "));
        }
        long[] jArr = this.e;
        Object[] objArr = this.f2841a;
        int[] iArr = this.b;
        int iR = v.r(obj);
        int[] iArr2 = this.d;
        int length = (iArr2.length - 1) & iR;
        int i11 = this.c;
        int i12 = iArr2[length];
        if (i12 == -1) {
            iArr2[length] = i11;
            j10 = 4294967295L;
        } else {
            while (true) {
                long j11 = jArr[i12];
                j10 = 4294967295L;
                if (((int) (j11 >>> 32)) == iR && ea.f0.t(obj, objArr[i12])) {
                    int i13 = iArr[i12];
                    iArr[i12] = i10;
                    return;
                } else {
                    int i14 = (int) j11;
                    if (i14 == -1) {
                        jArr[i12] = ((-4294967296L) & j11) | (((long) i11) & 4294967295L);
                        break;
                    }
                    i12 = i14;
                }
            }
        }
        if (i11 == Integer.MAX_VALUE) {
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        int i15 = i11 + 1;
        int length2 = this.e.length;
        if (i15 > length2) {
            int iMax = Math.max(1, length2 >>> 1) + length2;
            int i16 = iMax >= 0 ? iMax : Integer.MAX_VALUE;
            if (i16 != length2) {
                f(i16);
            }
        }
        this.e[i11] = (((long) iR) << 32) | j10;
        this.f2841a[i11] = obj;
        this.b[i11] = i10;
        this.c = i15;
        if (i11 >= this.g) {
            g(this.d.length * 2);
        }
    }

    public final void f(int i10) {
        this.f2841a = Arrays.copyOf(this.f2841a, i10);
        this.b = Arrays.copyOf(this.b, i10);
        long[] jArr = this.e;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i10);
        if (i10 > length) {
            Arrays.fill(jArrCopyOf, length, i10, -1L);
        }
        this.e = jArrCopyOf;
    }

    public final void g(int i10) {
        if (this.d.length >= 1073741824) {
            this.g = Integer.MAX_VALUE;
            return;
        }
        int i11 = ((int) (i10 * this.f)) + 1;
        int[] iArr = new int[i10];
        Arrays.fill(iArr, -1);
        long[] jArr = this.e;
        int i12 = i10 - 1;
        for (int i13 = 0; i13 < this.c; i13++) {
            int i14 = (int) (jArr[i13] >>> 32);
            int i15 = i14 & i12;
            int i16 = iArr[i15];
            iArr[i15] = i13;
            jArr[i13] = (((long) i14) << 32) | (((long) i16) & 4294967295L);
        }
        this.g = i11;
        this.d = iArr;
    }
}

package q3;

import ea.f0;
import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2926a;
    public final char[] b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final byte[] g;
    public final boolean[] h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2927i;

    public a(String str, char[] cArr, byte[] bArr, boolean z10) {
        str.getClass();
        this.f2926a = str;
        cArr.getClass();
        this.b = cArr;
        try {
            int length = cArr.length;
            RoundingMode roundingMode = RoundingMode.UNNECESSARY;
            int iH = pa.e.H(length);
            this.d = iH;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iH);
            int i10 = 1 << (3 - iNumberOfTrailingZeros);
            this.e = i10;
            this.f = iH >> iNumberOfTrailingZeros;
            this.c = cArr.length - 1;
            this.g = bArr;
            boolean[] zArr = new boolean[i10];
            for (int i11 = 0; i11 < this.f; i11++) {
                int i12 = this.d;
                RoundingMode roundingMode2 = RoundingMode.CEILING;
                zArr[pa.e.u(i11 * 8, i12)] = true;
            }
            this.h = zArr;
            this.f2927i = z10;
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e);
        }
    }

    public final int a(char c) throws d {
        if (c > 127) {
            throw new d("Unrecognized character: 0x" + Integer.toHexString(c));
        }
        byte b = this.g[c];
        if (b != -1) {
            return b;
        }
        if (c <= ' ' || c == 127) {
            throw new d("Unrecognized character: 0x" + Integer.toHexString(c));
        }
        throw new d("Unrecognized character: " + c);
    }

    public final a b() {
        if (this.f2927i) {
            return this;
        }
        byte[] bArr = this.g;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        int i10 = 65;
        while (true) {
            if (i10 > 90) {
                return new a(androidx.compose.foundation.b.w(new StringBuilder(), this.f2926a, ".ignoreCase()"), this.b, bArrCopyOf, true);
            }
            int i11 = i10 | 32;
            byte b = bArr[i10];
            byte b5 = bArr[i11];
            if (b == -1) {
                bArrCopyOf[i10] = b5;
            } else {
                boolean z10 = b5 == -1;
                char c = (char) i10;
                char c10 = (char) i11;
                if (!z10) {
                    throw new IllegalStateException(f0.K("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c), Character.valueOf(c10)));
                }
                bArrCopyOf[i11] = b;
            }
            i10++;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f2927i == aVar.f2927i && Arrays.equals(this.b, aVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (this.f2927i ? 1231 : 1237);
    }

    public final String toString() {
        return this.f2926a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i10 = 0; i10 < cArr.length; i10++) {
            char c = cArr[i10];
            if (c < 128) {
                if (bArr[c] == -1) {
                    bArr[c] = (byte) i10;
                } else {
                    throw new IllegalArgumentException(f0.K("Duplicate character: %s", Character.valueOf(c)));
                }
            } else {
                throw new IllegalArgumentException(f0.K("Non-ASCII character: %s", Character.valueOf(c)));
            }
        }
        this(str, cArr, bArr, false);
    }
}

package y9;

import kotlin.jvm.internal.s;
import y9.d;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class h extends g {
    public static double a(double d, double d10, double d11) {
        if (d10 <= d11) {
            return d < d10 ? d10 : d > d11 ? d11 : d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d11 + " is less than minimum " + d10 + '.');
    }

    public static float b(float f, float f8, float f10) {
        if (f8 <= f10) {
            return f < f8 ? f8 : f > f10 ? f10 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f10 + " is less than minimum " + f8 + '.');
    }

    public static int c(int i10, int i11, int i12) {
        if (i11 <= i12) {
            return i10 < i11 ? i11 : i10 > i12 ? i12 : i10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i12 + " is less than minimum " + i11 + '.');
    }

    public static long d(long j10, long j11, long j12) {
        if (j11 <= j12) {
            return j10 < j11 ? j11 : j10 > j12 ? j12 : j10;
        }
        StringBuilder sbX = androidx.compose.foundation.b.x(j12, "Cannot coerce value to an empty range: maximum ", " is less than minimum ");
        sbX.append(j11);
        sbX.append('.');
        throw new IllegalArgumentException(sbX.toString());
    }

    public static Comparable e(Comparable comparable, b range) {
        s.g(range, "range");
        a aVar = (a) range;
        float f = aVar.k;
        float f8 = aVar.f4029j;
        if (!aVar.a()) {
            return (!aVar.b(comparable, Float.valueOf(f8)) || aVar.b(Float.valueOf(f8), comparable)) ? (!aVar.b(Float.valueOf(f), comparable) || aVar.b(comparable, Float.valueOf(f))) ? comparable : Float.valueOf(f) : Float.valueOf(f8);
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    public static d f(f fVar) {
        d.a aVar = d.m;
        int i10 = fVar.k;
        int i11 = fVar.f4030j;
        int i12 = -fVar.l;
        aVar.getClass();
        return new d(i10, i11, i12);
    }

    public static d g(f fVar, int i10) {
        s.g(fVar, "<this>");
        boolean z10 = i10 > 0;
        Integer numValueOf = Integer.valueOf(i10);
        if (!z10) {
            throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
        }
        d.a aVar = d.m;
        int i11 = fVar.f4030j;
        int i12 = fVar.k;
        if (fVar.l <= 0) {
            i10 = -i10;
        }
        aVar.getClass();
        return new d(i11, i12, i10);
    }

    public static f h(int i10, int i11) {
        if (i11 > Integer.MIN_VALUE) {
            return new f(i10, i11 - 1);
        }
        f.n.getClass();
        return f.o;
    }
}

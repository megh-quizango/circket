package androidx.compose.ui.util;

import u9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class MathHelpersKt {
    public static final float fastCbrt(float f) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((((long) Float.floatToRawIntBits(f)) & 8589934591L) / ((long) 3))) + 709952852);
        float f8 = fIntBitsToFloat - ((fIntBitsToFloat - (f / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f8 - ((f8 - (f / (f8 * f8))) * 0.33333334f);
    }

    public static final double fastCoerceAtLeast(double d, double d10) {
        return d < d10 ? d10 : d;
    }

    public static final double fastCoerceAtMost(double d, double d10) {
        return d > d10 ? d10 : d;
    }

    public static final double fastCoerceIn(double d, double d10, double d11) {
        if (d < d10) {
            d = d10;
        }
        return d > d11 ? d11 : d;
    }

    public static final boolean fastIsFinite(float f) {
        return (Float.floatToRawIntBits(f) & Integer.MAX_VALUE) < 2139095040;
    }

    public static final float fastMaxOf(float f, float f8, float f10, float f11) {
        return Math.max(f, Math.max(f8, Math.max(f10, f11)));
    }

    public static final float fastMinOf(float f, float f8, float f10, float f11) {
        return Math.min(f, Math.min(f8, Math.min(f10, f11)));
    }

    public static final float lerp(float f, float f8, float f10) {
        return (f10 * f8) + ((1 - f10) * f);
    }

    public static final float normalizedAngleCos(float f) {
        float fFloor = (f + 0.25f) - ((float) Math.floor(0.5f + r3));
        float fAbs = Math.abs(fFloor) * 2.0f;
        float f8 = 1.0f - fAbs;
        return ((fFloor * 8.0f) * f8) / (1.25f - (fAbs * f8));
    }

    public static final float normalizedAngleSin(float f) {
        float fFloor = f - ((float) Math.floor(0.5f + f));
        float fAbs = Math.abs(fFloor) * 2.0f;
        float f8 = 1.0f - fAbs;
        return ((fFloor * 8.0f) * f8) / (1.25f - (fAbs * f8));
    }

    public static final float fastCoerceAtLeast(float f, float f8) {
        return f < f8 ? f8 : f;
    }

    public static final float fastCoerceAtMost(float f, float f8) {
        return f > f8 ? f8 : f;
    }

    public static final float fastCoerceIn(float f, float f8, float f10) {
        if (f < f8) {
            f = f8;
        }
        return f > f10 ? f10 : f;
    }

    public static final boolean fastIsFinite(double d) {
        return (Double.doubleToRawLongBits(d) & Long.MAX_VALUE) < 9218868437227405312L;
    }

    public static final long lerp(long j10, long j11, float f) {
        return c.c((j11 - j10) * ((double) f)) + j10;
    }

    public static final int fastCoerceAtLeast(int i10, int i11) {
        return i10 < i11 ? i11 : i10;
    }

    public static final int fastCoerceAtMost(int i10, int i11) {
        return i10 > i11 ? i11 : i10;
    }

    public static final int fastCoerceIn(int i10, int i11, int i12) {
        if (i10 < i11) {
            i10 = i11;
        }
        return i10 > i12 ? i12 : i10;
    }

    public static final int lerp(int i10, int i11, float f) {
        return i10 + ((int) Math.round(((double) (i11 - i10)) * ((double) f)));
    }

    public static final long fastCoerceAtLeast(long j10, long j11) {
        return j10 < j11 ? j11 : j10;
    }

    public static final long fastCoerceAtMost(long j10, long j11) {
        return j10 > j11 ? j11 : j10;
    }

    public static final long fastCoerceIn(long j10, long j11, long j12) {
        if (j10 < j11) {
            j10 = j11;
        }
        return j10 > j12 ? j12 : j10;
    }
}

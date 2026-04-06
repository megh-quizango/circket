package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class Utils {
    public static final float AngleEpsilon = 1.0E-6f;
    public static final boolean DEBUG = false;
    public static final float DistanceEpsilon = 1.0E-4f;
    private static final long Zero = FloatFloatPair.m4constructorimpl(0.0f, 0.0f);
    private static final float FloatPi = 3.1415927f;
    private static final float TwoPi = 6.2831855f;

    public static final float angle(float f, float f8) {
        float fAtan2 = (float) Math.atan2(f8, f);
        float f10 = TwoPi;
        return (fAtan2 + f10) % f10;
    }

    public static final void debugLog(String tag, s9.a messageFactory) {
        s.g(tag, "tag");
        s.g(messageFactory, "messageFactory");
    }

    public static final long directionVector(float f, float f8) {
        float fDistance = distance(f, f8);
        if (fDistance > 0.0f) {
            return FloatFloatPair.m4constructorimpl(f / fDistance, f8 / fDistance);
        }
        throw new IllegalArgumentException("Required distance greater than zero");
    }

    public static final float distance(float f, float f8) {
        return (float) Math.sqrt((f8 * f8) + (f * f));
    }

    public static final float distanceSquared(float f, float f8) {
        return (f8 * f8) + (f * f);
    }

    public static final float findMinimum(float f, float f8, float f10, FindMinimumFunction f11) {
        s.g(f11, "f");
        while (f8 - f > f10) {
            float f12 = 2;
            float f13 = 3;
            float f14 = ((f12 * f) + f8) / f13;
            float f15 = ((f12 * f8) + f) / f13;
            if (f11.invoke(f14) < f11.invoke(f15)) {
                f8 = f15;
            } else {
                f = f14;
            }
        }
        return (f + f8) / 2;
    }

    public static /* synthetic */ float findMinimum$default(float f, float f8, float f10, FindMinimumFunction findMinimumFunction, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            f10 = 0.001f;
        }
        return findMinimum(f, f8, f10, findMinimumFunction);
    }

    public static final float getFloatPi() {
        return FloatPi;
    }

    public static final float getTwoPi() {
        return TwoPi;
    }

    public static final long getZero() {
        return Zero;
    }

    public static final float interpolate(float f, float f8, float f10) {
        return (f10 * f8) + ((1 - f10) * f);
    }

    public static final float positiveModulo(float f, float f8) {
        return ((f % f8) + f8) % f8;
    }

    /* JADX INFO: renamed from: radialToCartesian-L6JJ3z0, reason: not valid java name */
    public static final long m7155radialToCartesianL6JJ3z0(float f, float f8, long j10) {
        return PointKt.m7140plusybeJwSQ(PointKt.m7142timesso9K2fw(directionVector(f8), f), j10);
    }

    /* JADX INFO: renamed from: radialToCartesian-L6JJ3z0$default, reason: not valid java name */
    public static /* synthetic */ long m7156radialToCartesianL6JJ3z0$default(float f, float f8, long j10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j10 = Zero;
        }
        return m7155radialToCartesianL6JJ3z0(f, f8, j10);
    }

    /* JADX INFO: renamed from: rotate90-DnnuFBc, reason: not valid java name */
    public static final long m7157rotate90DnnuFBc(long j10) {
        return FloatFloatPair.m4constructorimpl(-PointKt.m7137getYDnnuFBc(j10), PointKt.m7136getXDnnuFBc(j10));
    }

    public static final float square(float f) {
        return f * f;
    }

    public static final long directionVector(float f) {
        double d = f;
        return FloatFloatPair.m4constructorimpl((float) Math.cos(d), (float) Math.sin(d));
    }
}

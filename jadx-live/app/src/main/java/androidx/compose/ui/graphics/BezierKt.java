package androidx.compose.ui.graphics;

import androidx.annotation.RestrictTo;
import androidx.collection.FloatFloatPair;
import androidx.compose.ui.graphics.PathSegment;
import androidx.compose.ui.util.MathHelpersKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import d9.o;
import e9.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BezierKt {
    private static final double Epsilon = 1.0E-7d;
    private static final float FloatEpsilon = 1.05E-6f;
    private static final double Tau = 6.283185307179586d;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PathSegment.Type.values().length];
            try {
                iArr[PathSegment.Type.Move.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PathSegment.Type.Line.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PathSegment.Type.Quadratic.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PathSegment.Type.Cubic.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PathSegment.Type.Conic.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PathSegment.Type.Close.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PathSegment.Type.Done.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final float clampValidRootInUnitRange(float f) {
        float f8 = f >= 0.0f ? f : 0.0f;
        if (f8 > 1.0f) {
            f8 = 1.0f;
        }
        if (Math.abs(f8 - f) > FloatEpsilon) {
            return Float.NaN;
        }
        return f8;
    }

    public static final boolean closeTo(double d, double d10) {
        return Math.abs(d - d10) < Epsilon;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final long computeCubicVerticalBounds(float f, float f8, float f10, float f11, float[] fArr, int i10) {
        float f12 = (f8 - f) * 3.0f;
        float f13 = (f10 - f8) * 3.0f;
        float f14 = (f11 - f10) * 3.0f;
        int iFindQuadraticRoots = findQuadraticRoots(f12, f13, f14, fArr, i10);
        float f15 = (f13 - f12) * 2.0f;
        int iWriteValidRootInUnitRange = writeValidRootInUnitRange((-f15) / (((f14 - f13) * 2.0f) - f15), fArr, i10 + iFindQuadraticRoots) + iFindQuadraticRoots;
        float fMin = Math.min(f, f11);
        float fMax = Math.max(f, f11);
        for (int i11 = 0; i11 < iWriteValidRootInUnitRange; i11++) {
            float fEvaluateCubic = evaluateCubic(f, f8, f10, f11, fArr[i11]);
            fMin = Math.min(fMin, fEvaluateCubic);
            fMax = Math.max(fMax, fEvaluateCubic);
        }
        return FloatFloatPair.m4constructorimpl(fMin, fMax);
    }

    public static /* synthetic */ long computeCubicVerticalBounds$default(float f, float f8, float f10, float f11, float[] fArr, int i10, int i11, Object obj) {
        if ((i11 & 32) != 0) {
            i10 = 0;
        }
        return computeCubicVerticalBounds(f, f8, f10, f11, fArr, i10);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final long computeHorizontalBounds(PathSegment pathSegment, float[] fArr, int i10) {
        int iFindDerivativeRoots = findDerivativeRoots(pathSegment, true, fArr, i10);
        float fMin = Math.min(pathSegment.getPoints()[0], getEndX(pathSegment));
        float fMax = Math.max(pathSegment.getPoints()[0], getEndX(pathSegment));
        for (int i11 = 0; i11 < iFindDerivativeRoots; i11++) {
            float fEvaluateX = evaluateX(pathSegment, fArr[i11]);
            fMin = Math.min(fMin, fEvaluateX);
            fMax = Math.max(fMax, fEvaluateX);
        }
        return FloatFloatPair.m4constructorimpl(fMin, fMax);
    }

    public static /* synthetic */ long computeHorizontalBounds$default(PathSegment pathSegment, float[] fArr, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return computeHorizontalBounds(pathSegment, fArr, i10);
    }

    public static final long computeVerticalBounds(PathSegment pathSegment, float[] fArr, int i10) {
        int iFindDerivativeRoots = findDerivativeRoots(pathSegment, false, fArr, i10);
        float fMin = Math.min(pathSegment.getPoints()[1], getEndY(pathSegment));
        float fMax = Math.max(pathSegment.getPoints()[1], getEndY(pathSegment));
        for (int i11 = 0; i11 < iFindDerivativeRoots; i11++) {
            float fEvaluateY = evaluateY(pathSegment, fArr[i11]);
            fMin = Math.min(fMin, fEvaluateY);
            fMax = Math.max(fMax, fEvaluateY);
        }
        return FloatFloatPair.m4constructorimpl(fMin, fMax);
    }

    public static /* synthetic */ long computeVerticalBounds$default(PathSegment pathSegment, float[] fArr, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return computeVerticalBounds(pathSegment, fArr, i10);
    }

    public static final float cubicArea(float f, float f8, float f10, float f11, float f12, float f13, float f14, float f15) {
        return ((((((f / 3.0f) + f12) * f15) + (a5.a.a(f, f12, f11, ((f10 + f12) * (f15 - f8)) - ((f11 + f13) * (f14 - f))) - ((f8 - f13) * f10))) - (((f8 / 3.0f) + f13) * f14)) * 3.0f) / 20.0f;
    }

    private static final int cubicToMonotonicCubics(float[] fArr, float[] fArr2, float[] fArr3) {
        int iFindCubicExtremaY = findCubicExtremaY(fArr, fArr3);
        int i10 = 0;
        if (iFindCubicExtremaY == 0) {
            if (fArr2.length < 8) {
                return 0;
            }
            t.i(fArr, 0, fArr2, 0, 8);
            return iFindCubicExtremaY;
        }
        int i11 = 0;
        float f = 0.0f;
        while (i10 < iFindCubicExtremaY) {
            float f8 = (fArr3[i10] - f) / (1.0f - f);
            if (f8 < 0.0f) {
                f8 = 0.0f;
            }
            f = f8 > 1.0f ? 1.0f : f8;
            splitCubicAt(fArr, i11, fArr2, i11, f);
            i11 += 6;
            i10++;
            fArr = fArr2;
        }
        return iFindCubicExtremaY;
    }

    public static final int cubicWinding(float[] fArr, float f, float f8, float[] fArr2, float[] fArr3) {
        int iCubicToMonotonicCubics = cubicToMonotonicCubics(fArr, fArr2, fArr3);
        int iMonotonicCubicWinding = 0;
        if (iCubicToMonotonicCubics >= 0) {
            int i10 = 0;
            while (true) {
                iMonotonicCubicWinding += monotonicCubicWinding(fArr2, i10 * 6, f, f8);
                if (i10 == iCubicToMonotonicCubics) {
                    break;
                }
                i10++;
            }
        }
        return iMonotonicCubicWinding;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final float evaluateCubic(float f, float f8, float f10) {
        return ((((((f - f8) + 0.33333334f) * f10) + (f8 - (2.0f * f))) * f10) + f) * 3.0f * f10;
    }

    private static final float evaluateLine(float f, float f8, float f10) {
        return a5.a.a(f8, f, f10, f);
    }

    private static final float evaluateQuadratic(float f, float f8, float f10, float f11) {
        return (((((f10 - (f8 * 2.0f)) + f) * f11) + ((f8 - f) * 2.0f)) * f11) + f;
    }

    private static final float evaluateX(PathSegment pathSegment, float f) {
        float[] points = pathSegment.getPoints();
        int i10 = WhenMappings.$EnumSwitchMapping$0[pathSegment.getType().ordinal()];
        if (i10 == 1) {
            return points[0];
        }
        if (i10 == 2) {
            return evaluateLine(points[0], points[2], f);
        }
        if (i10 == 3) {
            return evaluateQuadratic(points[0], points[2], points[4], f);
        }
        if (i10 != 4) {
            return Float.NaN;
        }
        return evaluateCubic(points[0], points[2], points[4], points[6], f);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final float evaluateY(PathSegment pathSegment, float f) {
        float[] points = pathSegment.getPoints();
        int i10 = WhenMappings.$EnumSwitchMapping$0[pathSegment.getType().ordinal()];
        if (i10 == 1) {
            return points[1];
        }
        if (i10 == 2) {
            return evaluateLine(points[1], points[3], f);
        }
        if (i10 == 3) {
            return evaluateQuadratic(points[1], points[3], points[5], f);
        }
        if (i10 != 4) {
            return Float.NaN;
        }
        return evaluateCubic(points[1], points[3], points[5], points[7], f);
    }

    private static final int findCubicExtremaY(float[] fArr, float[] fArr2) {
        float f = fArr[1];
        float f8 = fArr[3];
        float f10 = fArr[5];
        return findQuadraticRoots(a5.a.a(f8, f10, 3.0f, fArr[7] - f), (((f - f8) - f8) - f10) * 2.0f, f8 - f, fArr2, 0);
    }

    private static final int findDerivativeRoots(PathSegment pathSegment, boolean z10, float[] fArr, int i10) {
        int i11 = !z10 ? 1 : 0;
        float[] points = pathSegment.getPoints();
        int i12 = WhenMappings.$EnumSwitchMapping$0[pathSegment.getType().ordinal()];
        if (i12 == 3) {
            float f = 2;
            float f8 = points[i11 + 2];
            float f10 = (f8 - points[i11]) * f;
            return writeValidRootInUnitRange((-f10) / (((points[i11 + 4] - f8) * f) - f10), fArr, i10);
        }
        if (i12 != 4) {
            return 0;
        }
        float f11 = points[i11 + 2];
        float f12 = (f11 - points[i11]) * 3.0f;
        float f13 = points[i11 + 4];
        float f14 = (f13 - f11) * 3.0f;
        float f15 = (points[i11 + 6] - f13) * 3.0f;
        int iFindQuadraticRoots = findQuadraticRoots(f12, f14, f15, fArr, i10);
        float f16 = (f14 - f12) * 2.0f;
        return writeValidRootInUnitRange((-f16) / (((f15 - f14) * 2.0f) - f16), fArr, i10 + iFindQuadraticRoots) + iFindQuadraticRoots;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final float findFirstCubicRoot(float f, float f8, float f10, float f11) {
        float f12;
        float f13;
        double d = f;
        double d10 = ((d - (((double) f8) * 2.0d)) + ((double) f10)) * 3.0d;
        double d11 = ((double) (f8 - f)) * 3.0d;
        double d12 = (((double) (f8 - f10)) * 3.0d) + ((double) (-f)) + ((double) f11);
        if (Math.abs(d12 - FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) < Epsilon) {
            if (Math.abs(d10 - FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) < Epsilon) {
                if (Math.abs(d11 - FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) < Epsilon) {
                    return Float.NaN;
                }
                float f14 = (float) ((-d) / d11);
                f12 = f14 >= 0.0f ? f14 : 0.0f;
                f13 = f12 <= 1.0f ? f12 : 1.0f;
                if (Math.abs(f13 - f14) > FloatEpsilon) {
                    return Float.NaN;
                }
                return f13;
            }
            double dSqrt = Math.sqrt((d11 * d11) - ((4.0d * d10) * d));
            double d13 = d10 * 2.0d;
            float f15 = (float) ((dSqrt - d11) / d13);
            float f16 = f15 < 0.0f ? 0.0f : f15;
            if (f16 > 1.0f) {
                f16 = 1.0f;
            }
            if (Math.abs(f16 - f15) > FloatEpsilon) {
                f16 = Float.NaN;
            }
            if (!Float.isNaN(f16)) {
                return f16;
            }
            float f17 = (float) (((-d11) - dSqrt) / d13);
            f12 = f17 >= 0.0f ? f17 : 0.0f;
            f13 = f12 <= 1.0f ? f12 : 1.0f;
            if (Math.abs(f13 - f17) > FloatEpsilon) {
                return Float.NaN;
            }
            return f13;
        }
        double d14 = d10 / d12;
        double d15 = d11 / d12;
        double d16 = d / d12;
        double d17 = ((d15 * 3.0d) - (d14 * d14)) / 9.0d;
        double d18 = ((d16 * 27.0d) + ((((2.0d * d14) * d14) * d14) - ((9.0d * d14) * d15))) / 54.0d;
        double d19 = d17 * d17 * d17;
        double d20 = (d18 * d18) + d19;
        double d21 = d14 / 3.0d;
        if (d20 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            if (d20 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                double dSqrt2 = Math.sqrt(d20);
                float fFastCbrt = (float) (((double) (MathHelpersKt.fastCbrt((float) ((-d18) + dSqrt2)) - MathHelpersKt.fastCbrt((float) (d18 + dSqrt2)))) - d21);
                f12 = fFastCbrt >= 0.0f ? fFastCbrt : 0.0f;
                f13 = f12 <= 1.0f ? f12 : 1.0f;
                if (Math.abs(f13 - fFastCbrt) > FloatEpsilon) {
                    return Float.NaN;
                }
                return f13;
            }
            float f18 = -MathHelpersKt.fastCbrt((float) d18);
            float f19 = (float) d21;
            float f20 = (2.0f * f18) - f19;
            float f21 = f20 < 0.0f ? 0.0f : f20;
            if (f21 > 1.0f) {
                f21 = 1.0f;
            }
            if (Math.abs(f21 - f20) > FloatEpsilon) {
                f21 = Float.NaN;
            }
            if (!Float.isNaN(f21)) {
                return f21;
            }
            float f22 = (-f18) - f19;
            f12 = f22 >= 0.0f ? f22 : 0.0f;
            f13 = f12 <= 1.0f ? f12 : 1.0f;
            if (Math.abs(f13 - f22) > FloatEpsilon) {
                return Float.NaN;
            }
            return f13;
        }
        double dSqrt3 = Math.sqrt(-d19);
        double d22 = (-d18) / dSqrt3;
        if (d22 < -1.0d) {
            d22 = -1.0d;
        }
        if (d22 > 1.0d) {
            d22 = 1.0d;
        }
        double dAcos = Math.acos(d22);
        double dFastCbrt = MathHelpersKt.fastCbrt((float) dSqrt3) * 2.0f;
        float fCos = (float) ((Math.cos(dAcos / 3.0d) * dFastCbrt) - d21);
        float f23 = fCos < 0.0f ? 0.0f : fCos;
        if (f23 > 1.0f) {
            f23 = 1.0f;
        }
        if (Math.abs(f23 - fCos) > FloatEpsilon) {
            f23 = Float.NaN;
        }
        if (!Float.isNaN(f23)) {
            return f23;
        }
        float fCos2 = (float) ((Math.cos((Tau + dAcos) / 3.0d) * dFastCbrt) - d21);
        float f24 = fCos2 < 0.0f ? 0.0f : fCos2;
        if (f24 > 1.0f) {
            f24 = 1.0f;
        }
        if (Math.abs(f24 - fCos2) > FloatEpsilon) {
            f24 = Float.NaN;
        }
        if (!Float.isNaN(f24)) {
            return f24;
        }
        float fCos3 = (float) ((Math.cos((dAcos + 12.566370614359172d) / 3.0d) * dFastCbrt) - d21);
        f12 = fCos3 >= 0.0f ? fCos3 : 0.0f;
        f13 = f12 <= 1.0f ? f12 : 1.0f;
        if (Math.abs(f13 - fCos3) > FloatEpsilon) {
            return Float.NaN;
        }
        return f13;
    }

    private static final float findFirstLineRoot(float f, float f8) {
        float f10 = (-f) / (f8 - f);
        float f11 = f10 >= 0.0f ? f10 : 0.0f;
        if (f11 > 1.0f) {
            f11 = 1.0f;
        }
        if (Math.abs(f11 - f10) > FloatEpsilon) {
            return Float.NaN;
        }
        return f11;
    }

    private static final float findFirstQuadraticRoot(float f, float f8, float f10) {
        float f11;
        float f12;
        double d = f;
        double d10 = f8;
        double d11 = f10;
        double d12 = d10 * 2.0d;
        double d13 = (d - d12) + d11;
        if (d13 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            if (d10 == d11) {
                return Float.NaN;
            }
            float f13 = (float) ((d12 - d11) / (d12 - (d11 * 2.0d)));
            f11 = f13 >= 0.0f ? f13 : 0.0f;
            f12 = f11 <= 1.0f ? f11 : 1.0f;
            if (Math.abs(f12 - f13) > FloatEpsilon) {
                return Float.NaN;
            }
            return f12;
        }
        double d14 = -Math.sqrt((d10 * d10) - (d11 * d));
        double d15 = (-d) + d10;
        float f14 = (float) ((-(d14 + d15)) / d13);
        float f15 = f14 < 0.0f ? 0.0f : f14;
        if (f15 > 1.0f) {
            f15 = 1.0f;
        }
        if (Math.abs(f15 - f14) > FloatEpsilon) {
            f15 = Float.NaN;
        }
        if (!Float.isNaN(f15)) {
            return f15;
        }
        float f16 = (float) ((d14 - d15) / d13);
        f11 = f16 >= 0.0f ? f16 : 0.0f;
        f12 = f11 <= 1.0f ? f11 : 1.0f;
        if (Math.abs(f12 - f16) > FloatEpsilon) {
            return Float.NaN;
        }
        return f12;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final float findFirstRoot(PathSegment pathSegment, float f) {
        float[] points = pathSegment.getPoints();
        switch (WhenMappings.$EnumSwitchMapping$0[pathSegment.getType().ordinal()]) {
            case 1:
                return Float.NaN;
            case 2:
                float f8 = points[0] - f;
                float f10 = (-f8) / ((points[2] - f) - f8);
                float f11 = f10 >= 0.0f ? f10 : 0.0f;
                if (f11 > 1.0f) {
                    f11 = 1.0f;
                }
                if (Math.abs(f11 - f10) > FloatEpsilon) {
                    return Float.NaN;
                }
                return f11;
            case 3:
                return findFirstQuadraticRoot(points[0] - f, points[2] - f, points[4] - f);
            case 4:
                return findFirstCubicRoot(points[0] - f, points[2] - f, points[4] - f, points[6] - f);
            case 5:
            case 6:
            case 7:
                return Float.NaN;
            default:
                throw new o();
        }
    }

    private static final int findLineRoot(float f, float f8, float[] fArr, int i10) {
        return writeValidRootInUnitRange((-f) / (f8 - f), fArr, i10);
    }

    public static /* synthetic */ int findLineRoot$default(float f, float f8, float[] fArr, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            i10 = 0;
        }
        return writeValidRootInUnitRange((-f) / (f8 - f), fArr, i10);
    }

    private static final int findQuadraticRoots(float f, float f8, float f10, float[] fArr, int i10) {
        double d = f;
        double d10 = f8;
        double d11 = f10;
        double d12 = d10 * 2.0d;
        double d13 = (d - d12) + d11;
        if (d13 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            if (d10 == d11) {
                return 0;
            }
            return writeValidRootInUnitRange((float) ((d12 - d11) / (d12 - (d11 * 2.0d))), fArr, i10);
        }
        double d14 = -Math.sqrt((d10 * d10) - (d11 * d));
        double d15 = (-d) + d10;
        int iWriteValidRootInUnitRange = writeValidRootInUnitRange((float) ((-(d14 + d15)) / d13), fArr, i10);
        int iWriteValidRootInUnitRange2 = iWriteValidRootInUnitRange + writeValidRootInUnitRange((float) ((d14 - d15) / d13), fArr, i10 + iWriteValidRootInUnitRange);
        if (iWriteValidRootInUnitRange2 <= 1) {
            return iWriteValidRootInUnitRange2;
        }
        float f11 = fArr[i10];
        int i11 = i10 + 1;
        float f12 = fArr[i11];
        if (f11 <= f12) {
            return f11 == f12 ? iWriteValidRootInUnitRange2 - 1 : iWriteValidRootInUnitRange2;
        }
        fArr[i10] = f12;
        fArr[i11] = f11;
        return iWriteValidRootInUnitRange2;
    }

    public static /* synthetic */ int findQuadraticRoots$default(float f, float f8, float f10, float[] fArr, int i10, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            i10 = 0;
        }
        return findQuadraticRoots(f, f8, f10, fArr, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final float getEndX(androidx.compose.ui.graphics.PathSegment r3) {
        /*
            float[] r0 = r3.getPoints()
            androidx.compose.ui.graphics.PathSegment$Type r3 = r3.getType()
            int[] r1 = androidx.compose.ui.graphics.BezierKt.WhenMappings.$EnumSwitchMapping$0
            int r3 = r3.ordinal()
            r3 = r1[r3]
            r1 = 2
            if (r3 == r1) goto L21
            r1 = 3
            r2 = 4
            if (r3 == r1) goto L1e
            if (r3 == r2) goto L20
            r1 = 5
            if (r3 == r1) goto L1e
            r1 = 0
            goto L21
        L1e:
            r1 = r2
            goto L21
        L20:
            r1 = 6
        L21:
            r3 = r0[r1]
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.BezierKt.getEndX(androidx.compose.ui.graphics.PathSegment):float");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final float getEndY(androidx.compose.ui.graphics.PathSegment r3) {
        /*
            float[] r0 = r3.getPoints()
            androidx.compose.ui.graphics.PathSegment$Type r3 = r3.getType()
            int[] r1 = androidx.compose.ui.graphics.BezierKt.WhenMappings.$EnumSwitchMapping$0
            int r3 = r3.ordinal()
            r3 = r1[r3]
            r1 = 2
            r2 = 3
            if (r3 == r1) goto L21
            r1 = 5
            if (r3 == r2) goto L1e
            r2 = 4
            if (r3 == r2) goto L20
            if (r3 == r1) goto L1e
            r2 = 0
            goto L21
        L1e:
            r2 = r1
            goto L21
        L20:
            r2 = 7
        L21:
            r3 = r0[r2]
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.BezierKt.getEndY(androidx.compose.ui.graphics.PathSegment):float");
    }

    private static final float getStartX(PathSegment pathSegment) {
        return pathSegment.getPoints()[0];
    }

    private static final float getStartY(PathSegment pathSegment) {
        return pathSegment.getPoints()[1];
    }

    private static final boolean isQuadraticMonotonic(float f, float f8, float f10) {
        return !(Math.signum(f8 - f10) + Math.signum(f - f8) == 0.0f);
    }

    public static final int lineWinding(float[] fArr, float f, float f8) {
        int i10;
        float f10;
        if (fArr.length < 4) {
            return 0;
        }
        float f11 = fArr[0];
        float f12 = fArr[1];
        float f13 = fArr[2];
        float f14 = fArr[3];
        float f15 = f14 - f12;
        if (f12 > f14) {
            i10 = -1;
            f10 = f12;
        } else {
            i10 = 1;
            f10 = f14;
            f14 = f12;
        }
        if (f8 < f14 || f8 >= f10) {
            return 0;
        }
        float f16 = ((f8 - f12) * (f13 - f11)) - ((f - f11) * f15);
        if (f16 == 0.0f || ((int) Math.signum(f16)) == i10) {
            return 0;
        }
        return i10;
    }

    private static final int monotonicCubicWinding(float[] fArr, int i10, float f, float f8) {
        int i11;
        int i12 = i10 + 1;
        float f10 = fArr[i12];
        int i13 = i10 + 7;
        float f11 = fArr[i13];
        if (f10 > f11) {
            i11 = -1;
            f11 = f10;
            f10 = f11;
        } else {
            i11 = 1;
        }
        if (f8 >= f10 && f8 < f11) {
            float f12 = fArr[i10];
            float f13 = fArr[i10 + 2];
            float f14 = fArr[i10 + 4];
            float f15 = fArr[i10 + 6];
            if (f < Math.min(f12, Math.min(f13, Math.min(f14, f15)))) {
                return 0;
            }
            if (f <= Math.max(f12, Math.max(f13, Math.max(f14, f15)))) {
                float f16 = fArr[i12];
                float f17 = fArr[i10 + 3];
                float f18 = fArr[i10 + 5];
                float f19 = fArr[i13];
                float fFindFirstCubicRoot = findFirstCubicRoot(f16 - f8, f17 - f8, f18 - f8, f19 - f8);
                if (Float.isNaN(fFindFirstCubicRoot)) {
                    return 0;
                }
                float fEvaluateCubic = evaluateCubic(f12, f13, f14, f15, fFindFirstCubicRoot);
                if ((Math.abs(fEvaluateCubic - f) >= FloatEpsilon || (f == f15 && f8 == f19)) && fEvaluateCubic < f) {
                }
            }
            return i11;
        }
        return 0;
    }

    private static final int monotonicQuadraticWinding(float[] fArr, int i10, float f, float f8, float[] fArr2) {
        int i11;
        float f10;
        float f11;
        float f12 = fArr[i10 + 1];
        float f13 = fArr[i10 + 5];
        if (f12 > f13) {
            i11 = -1;
            f11 = f12;
            f10 = f13;
        } else {
            i11 = 1;
            f10 = f12;
            f11 = f13;
        }
        if (f8 >= f10 && f8 < f11) {
            float f14 = fArr[i10 + 3];
            float fEvaluateQuadratic = findQuadraticRoots$default((f12 - (f14 * 2.0f)) + f13, (f14 - f12) * 2.0f, f12 - f8, fArr2, 0, 16, null) == 0 ? fArr[(1 - i11) * 2] : evaluateQuadratic(fArr[0], fArr[2], fArr[4], fArr2[0]);
            if ((Math.abs(fEvaluateQuadratic - f) >= FloatEpsilon || (f == fArr[4] && f8 == f13)) && fEvaluateQuadratic < f) {
                return i11;
            }
        }
        return 0;
    }

    private static final int quadraticToMonotonicQuadratics(float[] fArr, float[] fArr2) {
        if (fArr.length < 6 || fArr2.length < 6) {
            return 0;
        }
        float f = fArr[1];
        float f8 = fArr[3];
        float f10 = fArr[5];
        if (!isQuadraticMonotonic(f, f8, f10)) {
            float f11 = f - f8;
            float fUnitDivide = unitDivide(f11, (f11 - f8) + f10);
            if (!Float.isNaN(fUnitDivide)) {
                splitQuadraticAt(fArr, fArr2, fUnitDivide);
                return 1;
            }
            if (Math.abs(f11) >= Math.abs(f8 - f10)) {
                f = f10;
            }
            f8 = f;
        }
        t.i(fArr, 0, fArr2, 0, 6);
        fArr2[3] = f8;
        return 0;
    }

    public static final int quadraticWinding(float[] fArr, float f, float f8, float[] fArr2, float[] fArr3) {
        if (isQuadraticMonotonic(fArr[1], fArr[3], fArr[5])) {
            return monotonicQuadraticWinding(fArr, 0, f, f8, fArr3);
        }
        int iQuadraticToMonotonicQuadratics = quadraticToMonotonicQuadratics(fArr, fArr2);
        int iMonotonicQuadraticWinding = monotonicQuadraticWinding(fArr2, 0, f, f8, fArr3);
        return iQuadraticToMonotonicQuadratics > 0 ? iMonotonicQuadraticWinding + monotonicQuadraticWinding(fArr2, 4, f, f8, fArr3) : iMonotonicQuadraticWinding;
    }

    private static final void splitCubicAt(float[] fArr, int i10, float[] fArr2, int i11, float f) {
        if (fArr.length >= i10 + 8 && fArr2.length >= i11 + 14) {
            if (f >= 1.0f) {
                t.i(fArr, i11, fArr2, i10, 8);
                float f8 = fArr[i10 + 6];
                float f10 = fArr[i10 + 7];
                fArr2[i11 + 8] = f8;
                fArr2[i11 + 9] = f10;
                fArr2[i11 + 10] = f8;
                fArr2[i11 + 11] = f10;
                fArr2[i11 + 12] = f8;
                fArr2[i11 + 13] = f10;
                return;
            }
            float f11 = fArr[i10];
            float f12 = fArr[i10 + 1];
            fArr2[i11] = f11;
            fArr2[i11 + 1] = f12;
            float f13 = fArr[i10 + 2];
            float f14 = fArr[i10 + 3];
            float fLerp = MathHelpersKt.lerp(f11, f13, f);
            float fLerp2 = MathHelpersKt.lerp(f12, f14, f);
            fArr2[i11 + 2] = fLerp;
            fArr2[i11 + 3] = fLerp2;
            float f15 = fArr[i10 + 4];
            float f16 = fArr[i10 + 5];
            float fLerp3 = MathHelpersKt.lerp(f13, f15, f);
            float fLerp4 = MathHelpersKt.lerp(f14, f16, f);
            float fLerp5 = MathHelpersKt.lerp(fLerp, fLerp3, f);
            float fLerp6 = MathHelpersKt.lerp(fLerp2, fLerp4, f);
            fArr2[i11 + 4] = fLerp5;
            fArr2[i11 + 5] = fLerp6;
            float f17 = fArr[i10 + 6];
            float f18 = fArr[i10 + 7];
            float fLerp7 = MathHelpersKt.lerp(f15, f17, f);
            float fLerp8 = MathHelpersKt.lerp(f16, f18, f);
            float fLerp9 = MathHelpersKt.lerp(fLerp3, fLerp7, f);
            float fLerp10 = MathHelpersKt.lerp(fLerp4, fLerp8, f);
            float fLerp11 = MathHelpersKt.lerp(fLerp5, fLerp9, f);
            float fLerp12 = MathHelpersKt.lerp(fLerp6, fLerp10, f);
            fArr2[i11 + 6] = fLerp11;
            fArr2[i11 + 7] = fLerp12;
            fArr2[i11 + 8] = fLerp9;
            fArr2[i11 + 9] = fLerp10;
            fArr2[i11 + 10] = fLerp7;
            fArr2[i11 + 11] = fLerp8;
            fArr2[i11 + 12] = f17;
            fArr2[i11 + 13] = f18;
        }
    }

    private static final void splitQuadraticAt(float[] fArr, float[] fArr2, float f) {
        if (fArr.length >= 6 && fArr2.length >= 10) {
            float f8 = fArr[0];
            float f10 = fArr[1];
            float f11 = fArr[2];
            float f12 = fArr[3];
            float f13 = fArr[4];
            float f14 = fArr[5];
            float fLerp = MathHelpersKt.lerp(f8, f11, f);
            float fLerp2 = MathHelpersKt.lerp(f10, f12, f);
            fArr2[0] = f8;
            fArr2[1] = f10;
            fArr2[2] = fLerp;
            fArr2[3] = fLerp2;
            float fLerp3 = MathHelpersKt.lerp(f11, f13, f);
            float fLerp4 = MathHelpersKt.lerp(f12, f14, f);
            float fLerp5 = MathHelpersKt.lerp(fLerp, fLerp3, f);
            float fLerp6 = MathHelpersKt.lerp(fLerp2, fLerp4, f);
            fArr2[4] = fLerp5;
            fArr2[5] = fLerp6;
            fArr2[6] = fLerp3;
            fArr2[7] = fLerp4;
            fArr2[8] = f13;
            fArr2[9] = f14;
        }
    }

    private static final float unitDivide(float f, float f8) {
        if (f < 0.0f) {
            f = -f;
            f8 = -f8;
        }
        if (f8 == 0.0f || f == 0.0f || f >= f8) {
            return Float.NaN;
        }
        float f10 = f / f8;
        if (f10 == 0.0f) {
            return Float.NaN;
        }
        return f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int writeValidRootInUnitRange(float f, float[] fArr, int i10) {
        float f8 = f >= 0.0f ? f : 0.0f;
        if (f8 > 1.0f) {
            f8 = 1.0f;
        }
        if (Math.abs(f8 - f) > FloatEpsilon) {
            f8 = Float.NaN;
        }
        fArr[i10] = f8;
        return !Float.isNaN(f8) ? 1 : 0;
    }

    public static final boolean closeTo(float f, float f8) {
        return Math.abs(f - f8) < FloatEpsilon;
    }

    private static final float evaluateCubic(float f, float f8, float f10, float f11, float f12) {
        float f13 = (((f8 - f10) * 3.0f) + f11) - f;
        return (((((f13 * f12) + (((f10 - (2.0f * f8)) + f) * 3.0f)) * f12) + ((f8 - f) * 3.0f)) * f12) + f;
    }
}

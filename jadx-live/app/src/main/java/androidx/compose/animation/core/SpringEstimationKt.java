package androidx.compose.animation.core;

import androidx.annotation.RestrictTo;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SpringEstimationKt {
    private static final long MAX_LONG_MILLIS = 9223372036854L;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final long estimateAnimationDurationMillis(float f, float f8, float f10, float f11, float f12) {
        return f8 == 0.0f ? MAX_LONG_MILLIS : estimateAnimationDurationMillis(f, f8, f10, f11, f12);
    }

    private static final double estimateCriticallyDamped(ComplexDouble complexDouble, double d, double d10, double d11) {
        double d12 = d11;
        double real = complexDouble.getReal();
        double d13 = real * d;
        double d14 = d10 - d13;
        double dLog = Math.log(Math.abs(d12 / d)) / real;
        double dLog2 = Math.log(Math.abs(d12 / d14));
        double dLog3 = dLog2;
        for (int i10 = 0; i10 < 6; i10++) {
            dLog3 = dLog2 - Math.log(Math.abs(dLog3 / real));
        }
        double d15 = dLog3 / real;
        if (!((Double.isInfinite(dLog) || Double.isNaN(dLog)) ? false : true)) {
            dLog = d15;
        } else if ((Double.isInfinite(d15) || Double.isNaN(d15)) ? false : true) {
            dLog = Math.max(dLog, d15);
        }
        double d16 = (-(d13 + d14)) / (real * d14);
        double d17 = real * d16;
        double dExp = (Math.exp(d17) * d14 * d16) + (Math.exp(d17) * d);
        if (Double.isNaN(d16) || d16 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            d12 = -d12;
        } else if (d16 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || (-dExp) >= d12) {
            dLog = (-(2.0d / real)) - (d / d14);
        } else {
            if (d14 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                dLog = 0.0d;
            }
            d12 = -d12;
        }
        double dAbs = Double.MAX_VALUE;
        int i11 = 0;
        while (dAbs > 0.001d && i11 < 100) {
            i11++;
            double d18 = real * dLog;
            double dExp2 = dLog - (((Math.exp(d18) * ((d14 * dLog) + d)) + d12) / (Math.exp(d18) * (((((double) 1) + d18) * d14) + d13)));
            dAbs = Math.abs(dLog - dExp2);
            dLog = dExp2;
        }
        return dLog;
    }

    private static final long estimateDurationInternal(ComplexDouble complexDouble, ComplexDouble complexDouble2, double d, double d10, double d11, double d12) {
        if (d11 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d10 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return 0L;
        }
        if (d11 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            d10 = -d10;
        }
        double d13 = d10;
        double dAbs = Math.abs(d11);
        return (long) ((d > 1.0d ? estimateOverDamped(complexDouble, complexDouble2, dAbs, d13, d12) : d < 1.0d ? estimateUnderDamped(complexDouble, dAbs, d13, d12) : estimateCriticallyDamped(complexDouble, dAbs, d13, d12)) * 1000.0d);
    }

    private static final double estimateOverDamped(ComplexDouble complexDouble, ComplexDouble complexDouble2, double d, double d10, double d11) {
        double d12 = d11;
        double real = complexDouble.getReal();
        double real2 = complexDouble2.getReal();
        double d13 = real - real2;
        double d14 = ((real * d) - d10) / d13;
        double d15 = d - d14;
        double dLog = Math.log(Math.abs(d12 / d15)) / real;
        double dLog2 = Math.log(Math.abs(d12 / d14)) / real2;
        if ((Double.isInfinite(dLog) || Double.isNaN(dLog)) ? false : true) {
            if ((Double.isInfinite(dLog2) || Double.isNaN(dLog2)) ? false : true) {
                dLog = Math.max(dLog, dLog2);
            }
            dLog2 = dLog;
        }
        double d16 = d15 * real;
        double dLog3 = Math.log(d16 / ((-d14) * real2)) / (real2 - real);
        if (Double.isNaN(dLog3) || dLog3 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            d12 = -d12;
        } else if (dLog3 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || (-estimateOverDamped$xInflection(d15, real, dLog3, d14, real2)) >= d12) {
            dLog2 = Math.log((-((d14 * real2) * real2)) / (d16 * real)) / d13;
        } else {
            if (d14 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d15 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                dLog2 = 0.0d;
            }
            d12 = -d12;
        }
        double d17 = d14 * real2;
        if (Math.abs((Math.exp(real2 * dLog2) * d17) + (Math.exp(real * dLog2) * d16)) < 1.0E-4d) {
            return dLog2;
        }
        double d18 = Double.MAX_VALUE;
        double d19 = d12;
        int i10 = 0;
        while (d18 > 0.001d && i10 < 100) {
            i10++;
            double d20 = real * dLog2;
            double d21 = real2 * dLog2;
            double dExp = dLog2 - ((((Math.exp(d21) * d14) + (Math.exp(d20) * d15)) + d19) / ((Math.exp(d21) * d17) + (Math.exp(d20) * d16)));
            double dAbs = Math.abs(dLog2 - dExp);
            dLog2 = dExp;
            d18 = dAbs;
        }
        return dLog2;
    }

    private static final double estimateOverDamped$xInflection(double d, double d10, double d11, double d12, double d13) {
        return (Math.exp(d13 * d11) * d12) + (Math.exp(d10 * d11) * d);
    }

    private static final double estimateUnderDamped(ComplexDouble complexDouble, double d, double d10, double d11) {
        double real = complexDouble.getReal();
        double imaginary = (d10 - (real * d)) / complexDouble.getImaginary();
        return Math.log(d11 / Math.sqrt((imaginary * imaginary) + (d * d))) / real;
    }

    private static final boolean isNotFinite(double d) {
        return !((Double.isInfinite(d) || Double.isNaN(d)) ? false : true);
    }

    private static final double iterateNewtonsMethod(double d, c cVar, c cVar2) {
        return d - (((Number) cVar.invoke(Double.valueOf(d))).doubleValue() / ((Number) cVar2.invoke(Double.valueOf(d))).doubleValue());
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final long estimateAnimationDurationMillis(double d, double d10, double d11, double d12, double d13) {
        double dSqrt = Math.sqrt(d) * 2.0d * d10;
        double d14 = (dSqrt * dSqrt) - (d * 4.0d);
        double d15 = -dSqrt;
        ComplexDouble complexDoubleComplexSqrt = ComplexDoubleKt.complexSqrt(d14);
        complexDoubleComplexSqrt._real += d15;
        complexDoubleComplexSqrt._real *= 0.5d;
        complexDoubleComplexSqrt._imaginary *= 0.5d;
        ComplexDouble complexDoubleComplexSqrt2 = ComplexDoubleKt.complexSqrt(d14);
        double d16 = -1;
        complexDoubleComplexSqrt2._real *= d16;
        complexDoubleComplexSqrt2._imaginary *= d16;
        complexDoubleComplexSqrt2._real += d15;
        complexDoubleComplexSqrt2._real *= 0.5d;
        complexDoubleComplexSqrt2._imaginary *= 0.5d;
        return estimateDurationInternal(complexDoubleComplexSqrt, complexDoubleComplexSqrt2, d10, d11, d12, d13);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final long estimateAnimationDurationMillis(double d, double d10, double d11, double d12, double d13, double d14) {
        double dSqrt = d10 / (Math.sqrt(d * d11) * 2.0d);
        double d15 = (d10 * d10) - ((4.0d * d11) * d);
        double d16 = 1.0d / (2.0d * d11);
        double d17 = -d10;
        ComplexDouble complexDoubleComplexSqrt = ComplexDoubleKt.complexSqrt(d15);
        complexDoubleComplexSqrt._real += d17;
        complexDoubleComplexSqrt._real *= d16;
        complexDoubleComplexSqrt._imaginary *= d16;
        ComplexDouble complexDoubleComplexSqrt2 = ComplexDoubleKt.complexSqrt(d15);
        double d18 = -1;
        complexDoubleComplexSqrt2._real *= d18;
        complexDoubleComplexSqrt2._imaginary *= d18;
        complexDoubleComplexSqrt2._real += d17;
        complexDoubleComplexSqrt2._real *= d16;
        complexDoubleComplexSqrt2._imaginary *= d16;
        return estimateDurationInternal(complexDoubleComplexSqrt, complexDoubleComplexSqrt2, dSqrt, d12, d13, d14);
    }
}

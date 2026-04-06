package androidx.compose.animation.core;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import d9.q;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ComplexDoubleKt {
    public static final q complexQuadraticFormula(double d, double d10, double d11) {
        double d12 = (d10 * d10) - ((4.0d * d) * d11);
        double d13 = 1.0d / (d * 2.0d);
        double d14 = -d10;
        ComplexDouble complexDoubleComplexSqrt = complexSqrt(d12);
        complexDoubleComplexSqrt._real += d14;
        complexDoubleComplexSqrt._real *= d13;
        complexDoubleComplexSqrt._imaginary *= d13;
        ComplexDouble complexDoubleComplexSqrt2 = complexSqrt(d12);
        double d15 = -1;
        complexDoubleComplexSqrt2._real *= d15;
        complexDoubleComplexSqrt2._imaginary *= d15;
        complexDoubleComplexSqrt2._real += d14;
        complexDoubleComplexSqrt2._real *= d13;
        complexDoubleComplexSqrt2._imaginary *= d13;
        return new q(complexDoubleComplexSqrt, complexDoubleComplexSqrt2);
    }

    public static final ComplexDouble complexSqrt(double d) {
        return d < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? new ComplexDouble(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, Math.sqrt(Math.abs(d))) : new ComplexDouble(Math.sqrt(d), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
    }

    public static final ComplexDouble minus(double d, ComplexDouble complexDouble) {
        double d10 = -1;
        complexDouble._real *= d10;
        complexDouble._imaginary *= d10;
        complexDouble._real += d;
        return complexDouble;
    }

    public static final ComplexDouble plus(double d, ComplexDouble complexDouble) {
        complexDouble._real += d;
        return complexDouble;
    }

    public static final ComplexDouble times(double d, ComplexDouble complexDouble) {
        complexDouble._real *= d;
        complexDouble._imaginary *= d;
        return complexDouble;
    }
}

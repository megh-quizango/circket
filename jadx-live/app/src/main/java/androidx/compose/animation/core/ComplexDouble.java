package androidx.compose.animation.core;

import androidx.compose.runtime.internal.StabilityInferred;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class ComplexDouble {
    public static final int $stable = 8;
    private double _imaginary;
    private double _real;

    public ComplexDouble(double d, double d10) {
        this._real = d;
        this._imaginary = d10;
    }

    private final double component1() {
        return this._real;
    }

    private final double component2() {
        return this._imaginary;
    }

    public static /* synthetic */ ComplexDouble copy$default(ComplexDouble complexDouble, double d, double d10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d = complexDouble._real;
        }
        if ((i10 & 2) != 0) {
            d10 = complexDouble._imaginary;
        }
        return complexDouble.copy(d, d10);
    }

    public final ComplexDouble copy(double d, double d10) {
        return new ComplexDouble(d, d10);
    }

    public final ComplexDouble div(double d) {
        this._real /= d;
        this._imaginary /= d;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComplexDouble)) {
            return false;
        }
        ComplexDouble complexDouble = (ComplexDouble) obj;
        return Double.compare(this._real, complexDouble._real) == 0 && Double.compare(this._imaginary, complexDouble._imaginary) == 0;
    }

    public final double getImaginary() {
        return this._imaginary;
    }

    public final double getReal() {
        return this._real;
    }

    public int hashCode() {
        return Double.hashCode(this._imaginary) + (Double.hashCode(this._real) * 31);
    }

    public final ComplexDouble minus(double d) {
        this._real += -d;
        return this;
    }

    public final ComplexDouble plus(double d) {
        this._real += d;
        return this;
    }

    public final ComplexDouble times(double d) {
        this._real *= d;
        this._imaginary *= d;
        return this;
    }

    public String toString() {
        return "ComplexDouble(_real=" + this._real + ", _imaginary=" + this._imaginary + ')';
    }

    public final ComplexDouble unaryMinus() {
        double d = -1;
        this._real *= d;
        this._imaginary *= d;
        return this;
    }

    public final ComplexDouble minus(ComplexDouble complexDouble) {
        double d = -1;
        complexDouble._real *= d;
        complexDouble._imaginary *= d;
        this._real = complexDouble.getReal() + this._real;
        this._imaginary = complexDouble.getImaginary() + this._imaginary;
        return this;
    }

    public final ComplexDouble plus(ComplexDouble complexDouble) {
        this._real = complexDouble.getReal() + this._real;
        this._imaginary = complexDouble.getImaginary() + this._imaginary;
        return this;
    }

    public final ComplexDouble times(ComplexDouble complexDouble) {
        this._real = (complexDouble.getReal() * getReal()) - (complexDouble.getImaginary() * getImaginary());
        this._imaginary = (getImaginary() * complexDouble.getReal()) + (complexDouble.getImaginary() * getReal());
        return this;
    }
}

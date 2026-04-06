package androidx.compose.animation.core;

import androidx.compose.runtime.internal.StabilityInferred;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
@ExperimentalAnimationSpecApi
public final class MonoSpline {
    public static final int $stable = 8;
    private final boolean isExtrapolate = true;
    private final float[] slopeTemp;
    private final float[][] tangents;
    private final float[] timePoints;
    private final float[][] values;

    public MonoSpline(float[] fArr, float[][] fArr2, float f) {
        int i10;
        int length = fArr.length;
        int i11 = 0;
        int length2 = fArr2[0].length;
        this.slopeTemp = new float[length2];
        int i12 = length - 1;
        float[][] fArrMakeFloatArray = makeFloatArray(i12, length2);
        float[][] fArrMakeFloatArray2 = makeFloatArray(length, length2);
        for (int i13 = 0; i13 < length2; i13++) {
            int i14 = 0;
            while (i14 < i12) {
                int i15 = i14 + 1;
                float f8 = fArr[i15] - fArr[i14];
                float[] fArr3 = fArrMakeFloatArray[i14];
                float f10 = (fArr2[i15][i13] - fArr2[i14][i13]) / f8;
                fArr3[i13] = f10;
                if (i14 == 0) {
                    fArrMakeFloatArray2[i14][i13] = f10;
                } else {
                    fArrMakeFloatArray2[i14][i13] = (fArrMakeFloatArray[i14 - 1][i13] + f10) * 0.5f;
                }
                i14 = i15;
            }
            fArrMakeFloatArray2[i12][i13] = fArrMakeFloatArray[length - 2][i13];
        }
        if (!Float.isNaN(f)) {
            for (int i16 = 0; i16 < length2; i16++) {
                float[] fArr4 = fArrMakeFloatArray[length - 2];
                float f11 = (1 - f) * fArr4[i16];
                float[] fArr5 = fArrMakeFloatArray[0];
                float f12 = (fArr5[i16] * f) + f11;
                fArr5[i16] = f12;
                fArr4[i16] = f12;
                fArrMakeFloatArray2[i12][i16] = f12;
                fArrMakeFloatArray2[0][i16] = f12;
            }
        }
        int i17 = 0;
        while (i17 < i12) {
            int i18 = i11;
            while (i18 < length2) {
                float f13 = fArrMakeFloatArray[i17][i18];
                if (f13 == 0.0f) {
                    fArrMakeFloatArray2[i17][i18] = 0.0f;
                    fArrMakeFloatArray2[i17 + 1][i18] = 0.0f;
                    i10 = length2;
                } else {
                    float f14 = fArrMakeFloatArray2[i17][i18] / f13;
                    int i19 = i17 + 1;
                    float f15 = fArrMakeFloatArray2[i19][i18] / f13;
                    i10 = length2;
                    float fHypot = (float) Math.hypot(f14, f15);
                    if (fHypot > 9.0d) {
                        float f16 = 3.0f / fHypot;
                        float[] fArr6 = fArrMakeFloatArray2[i17];
                        float[] fArr7 = fArrMakeFloatArray[i17];
                        fArr6[i18] = f14 * f16 * fArr7[i18];
                        fArrMakeFloatArray2[i19][i18] = f16 * f15 * fArr7[i18];
                    }
                }
                i18++;
                length2 = i10;
            }
            i17++;
            i11 = 0;
        }
        this.timePoints = fArr;
        this.values = fArr2;
        this.tangents = fArrMakeFloatArray2;
    }

    private final float diff(float f, float f8, float f10, float f11, float f12, float f13) {
        float f14 = f8 * f8;
        float f15 = 6;
        float f16 = f15 * f8;
        float f17 = (((f15 * f14) * f10) + ((f11 * f16) + (((-6) * f14) * f11))) - (f16 * f10);
        float f18 = 3 * f;
        return (f * f12) + (((((f18 * f12) * f14) + (((f18 * f13) * f14) + f17)) - (((2 * f) * f13) * f8)) - (((4 * f) * f12) * f8));
    }

    public static /* synthetic */ void getPos$default(MonoSpline monoSpline, float f, AnimationVector animationVector, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        monoSpline.getPos(f, animationVector, i10);
    }

    public static /* synthetic */ void getSlope$default(MonoSpline monoSpline, float f, AnimationVector animationVector, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        monoSpline.getSlope(f, animationVector, i10);
    }

    private final float interpolate(float f, float f8, float f10, float f11, float f12, float f13) {
        float f14 = f8 * f8;
        float f15 = f14 * f8;
        float f16 = 3 * f14;
        float f17 = 2;
        float f18 = f13 * f;
        float f19 = (f18 * f15) + ((((f17 * f15) * f10) + ((f11 * f16) + (((-2) * f15) * f11))) - (f16 * f10)) + f10;
        float f20 = f * f12;
        return (f20 * f8) + ((((f15 * f20) + f19) - (f18 * f14)) - (((f17 * f) * f12) * f14));
    }

    private final float[][] makeFloatArray(int i10, int i11) {
        float[][] fArr = new float[i10][];
        for (int i12 = 0; i12 < i10; i12++) {
            fArr[i12] = new float[i11];
        }
        return fArr;
    }

    public final float getPos(float f, int i10) {
        float[] fArr = this.timePoints;
        int length = fArr.length;
        int i11 = 0;
        if (this.isExtrapolate) {
            float f8 = fArr[0];
            if (f <= f8) {
                return ((f - f8) * getSlope(f8, i10)) + this.values[0][i10];
            }
            int i12 = length - 1;
            float f10 = fArr[i12];
            if (f >= f10) {
                return ((f - f10) * getSlope(f10, i10)) + this.values[i12][i10];
            }
        } else {
            if (f <= fArr[0]) {
                return this.values[0][i10];
            }
            int i13 = length - 1;
            if (f >= fArr[i13]) {
                return this.values[i13][i10];
            }
        }
        int i14 = length - 1;
        while (i11 < i14) {
            float[] fArr2 = this.timePoints;
            float f11 = fArr2[i11];
            if (f == f11) {
                return this.values[i11][i10];
            }
            int i15 = i11 + 1;
            float f12 = fArr2[i15];
            if (f < f12) {
                float f13 = f12 - f11;
                float f14 = (f - f11) / f13;
                float[][] fArr3 = this.values;
                float f15 = fArr3[i11][i10];
                float f16 = fArr3[i15][i10];
                float[][] fArr4 = this.tangents;
                return interpolate(f13, f14, f15, f16, fArr4[i11][i10], fArr4[i15][i10]);
            }
            i11 = i15;
        }
        return 0.0f;
    }

    public final void getSlope(float f, float[] fArr) {
        float f8;
        float[] fArr2 = this.timePoints;
        int length = fArr2.length;
        int length2 = this.values[0].length;
        float f10 = fArr2[0];
        if (f <= f10) {
            f8 = f10;
        } else {
            f8 = fArr2[length - 1];
            if (f < f8) {
                f8 = f;
            }
        }
        int i10 = length - 1;
        int i11 = 0;
        while (i11 < i10) {
            float[] fArr3 = this.timePoints;
            int i12 = i11 + 1;
            float f11 = fArr3[i12];
            if (f8 <= f11) {
                float f12 = fArr3[i11];
                float f13 = f11 - f12;
                float f14 = (f8 - f12) / f13;
                int i13 = 0;
                while (i13 < length2) {
                    float[][] fArr4 = this.values;
                    float f15 = fArr4[i11][i13];
                    float f16 = fArr4[i12][i13];
                    float[][] fArr5 = this.tangents;
                    float f17 = fArr5[i11][i13];
                    float f18 = fArr5[i12][i13];
                    float f19 = f13;
                    fArr[i13] = diff(f19, f14, f15, f16, f17, f18) / f19;
                    i13++;
                    f13 = f19;
                }
                return;
            }
            i11 = i12;
        }
    }

    public final void getSlope(float f, AnimationVector animationVector, int i10) {
        float[] fArr = this.timePoints;
        int length = fArr.length;
        int length2 = this.values[0].length;
        if (f <= fArr[0]) {
            for (int i11 = 0; i11 < length2; i11++) {
                animationVector.set$animation_core_release(i11, this.tangents[0][i11]);
            }
            return;
        }
        int i12 = length - 1;
        if (f >= fArr[i12]) {
            for (int i13 = 0; i13 < length2; i13++) {
                animationVector.set$animation_core_release(i13, this.tangents[i12][i13]);
            }
            return;
        }
        int i14 = i10;
        while (i14 < i12) {
            float[] fArr2 = this.timePoints;
            int i15 = i14 + 1;
            float f8 = fArr2[i15];
            if (f <= f8) {
                float f10 = fArr2[i14];
                float f11 = f8 - f10;
                float f12 = (f - f10) / f11;
                int i16 = 0;
                while (i16 < length2) {
                    float[][] fArr3 = this.values;
                    float f13 = fArr3[i14][i16];
                    float f14 = fArr3[i15][i16];
                    float[][] fArr4 = this.tangents;
                    float f15 = f11;
                    animationVector.set$animation_core_release(i16, diff(f15, f12, f13, f14, fArr4[i14][i16], fArr4[i15][i16]) / f15);
                    i16++;
                    f11 = f15;
                }
                return;
            }
            i14 = i15;
        }
    }

    public final void getPos(float f, AnimationVector animationVector, int i10) {
        float[] fArr = this.timePoints;
        int length = fArr.length;
        int i11 = 0;
        int length2 = this.values[0].length;
        if (this.isExtrapolate) {
            float f8 = fArr[0];
            if (f <= f8) {
                getSlope(f8, this.slopeTemp);
                for (int i12 = 0; i12 < length2; i12++) {
                    animationVector.set$animation_core_release(i12, ((f - this.timePoints[0]) * this.slopeTemp[i12]) + this.values[0][i12]);
                }
                return;
            }
            int i13 = length - 1;
            float f10 = fArr[i13];
            if (f >= f10) {
                getSlope(f10, this.slopeTemp);
                while (i11 < length2) {
                    animationVector.set$animation_core_release(i11, ((f - this.timePoints[i13]) * this.slopeTemp[i11]) + this.values[i13][i11]);
                    i11++;
                }
                return;
            }
        } else {
            if (f <= fArr[0]) {
                for (int i14 = 0; i14 < length2; i14++) {
                    animationVector.set$animation_core_release(i14, this.values[0][i14]);
                }
                return;
            }
            int i15 = length - 1;
            if (f >= fArr[i15]) {
                while (i11 < length2) {
                    animationVector.set$animation_core_release(i11, this.values[i15][i11]);
                    i11++;
                }
                return;
            }
        }
        int i16 = length - 1;
        int i17 = i10;
        while (i17 < i16) {
            if (f == this.timePoints[i17]) {
                for (int i18 = 0; i18 < length2; i18++) {
                    animationVector.set$animation_core_release(i18, this.values[i17][i18]);
                }
            }
            float[] fArr2 = this.timePoints;
            int i19 = i17 + 1;
            float f11 = fArr2[i19];
            if (f < f11) {
                float f12 = fArr2[i17];
                float f13 = f11 - f12;
                float f14 = (f - f12) / f13;
                int i20 = 0;
                while (i20 < length2) {
                    float[][] fArr3 = this.values;
                    float f15 = fArr3[i17][i20];
                    float f16 = fArr3[i19][i20];
                    float[][] fArr4 = this.tangents;
                    float f17 = f13;
                    animationVector.set$animation_core_release(i20, interpolate(f17, f14, f15, f16, fArr4[i17][i20], fArr4[i19][i20]));
                    i20++;
                    f13 = f17;
                }
                return;
            }
            i17 = i19;
        }
    }

    private final float getSlope(float f, int i10) {
        float[] fArr = this.timePoints;
        int length = fArr.length;
        int i11 = 0;
        float f8 = fArr[0];
        if (f < f8) {
            f = f8;
        } else {
            float f10 = fArr[length - 1];
            if (f >= f10) {
                f = f10;
            }
        }
        int i12 = length - 1;
        while (i11 < i12) {
            float[] fArr2 = this.timePoints;
            int i13 = i11 + 1;
            float f11 = fArr2[i13];
            if (f <= f11) {
                float f12 = fArr2[i11];
                float f13 = f11 - f12;
                float f14 = (f - f12) / f13;
                float[][] fArr3 = this.values;
                float f15 = fArr3[i11][i10];
                float f16 = fArr3[i13][i10];
                float[][] fArr4 = this.tangents;
                return diff(f13, f14, f15, f16, fArr4[i11][i10], fArr4[i13][i10]) / f13;
            }
            i11 = i13;
        }
        return 0.0f;
    }
}

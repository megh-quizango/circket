package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.util.MathHelpersKt;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class Oklab extends ColorSpace {
    public static final Companion Companion = new Companion(null);
    private static final float[] InverseM1;
    private static final float[] InverseM2;
    private static final float[] M1;
    private static final float[] M2;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        private Companion() {
        }
    }

    static {
        float[] transform$ui_graphics_release = Adaptation.Companion.getBradford().getTransform$ui_graphics_release();
        Illuminant illuminant = Illuminant.INSTANCE;
        float[] fArrMul3x3 = ColorSpaceKt.mul3x3(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, ColorSpaceKt.chromaticAdaptation(transform$ui_graphics_release, illuminant.getD50().toXyz$ui_graphics_release(), illuminant.getD65().toXyz$ui_graphics_release()));
        M1 = fArrMul3x3;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        M2 = fArr;
        InverseM1 = ColorSpaceKt.inverse3x3(fArrMul3x3);
        InverseM2 = ColorSpaceKt.inverse3x3(fArr);
    }

    public Oklab(String str, int i10) {
        super(str, ColorModel.Companion.m4562getLabxdoWZVw(), i10, null);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public float[] fromXyz(float[] fArr) {
        ColorSpaceKt.mul3x3Float3(M1, fArr);
        fArr[0] = MathHelpersKt.fastCbrt(fArr[0]);
        fArr[1] = MathHelpersKt.fastCbrt(fArr[1]);
        fArr[2] = MathHelpersKt.fastCbrt(fArr[2]);
        ColorSpaceKt.mul3x3Float3(M2, fArr);
        return fArr;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public float getMaxValue(int i10) {
        return i10 == 0 ? 1.0f : 0.5f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public float getMinValue(int i10) {
        return i10 == 0 ? 0.0f : -0.5f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public boolean isWideGamut() {
        return true;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public long toXy$ui_graphics_release(float f, float f8, float f10) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (f8 < -0.5f) {
            f8 = -0.5f;
        }
        if (f8 > 0.5f) {
            f8 = 0.5f;
        }
        if (f10 < -0.5f) {
            f10 = -0.5f;
        }
        float f11 = f10 <= 0.5f ? f10 : 0.5f;
        float[] fArr = InverseM2;
        float f12 = (fArr[6] * f11) + (fArr[3] * f8) + (fArr[0] * f);
        float f13 = (fArr[7] * f11) + (fArr[4] * f8) + (fArr[1] * f);
        float f14 = (fArr[8] * f11) + (fArr[5] * f8) + (fArr[2] * f);
        float f15 = f12 * f12 * f12;
        float f16 = f13 * f13 * f13;
        float f17 = f14 * f14 * f14;
        float[] fArr2 = InverseM1;
        return (((long) Float.floatToRawIntBits((fArr2[7] * f17) + (fArr2[4] * f16) + (fArr2[1] * f15))) & 4294967295L) | (((long) Float.floatToRawIntBits((fArr2[6] * f17) + ((fArr2[3] * f16) + (fArr2[0] * f15)))) << 32);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public float[] toXyz(float[] fArr) {
        float f = fArr[0];
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        fArr[0] = f;
        float f8 = fArr[1];
        if (f8 < -0.5f) {
            f8 = -0.5f;
        }
        if (f8 > 0.5f) {
            f8 = 0.5f;
        }
        fArr[1] = f8;
        float f10 = fArr[2];
        float f11 = f10 >= -0.5f ? f10 : -0.5f;
        fArr[2] = f11 <= 0.5f ? f11 : 0.5f;
        ColorSpaceKt.mul3x3Float3(InverseM2, fArr);
        float f12 = fArr[0];
        fArr[0] = f12 * f12 * f12;
        float f13 = fArr[1];
        fArr[1] = f13 * f13 * f13;
        float f14 = fArr[2];
        fArr[2] = f14 * f14 * f14;
        ColorSpaceKt.mul3x3Float3(InverseM1, fArr);
        return fArr;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public float toZ$ui_graphics_release(float f, float f8, float f10) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (f8 < -0.5f) {
            f8 = -0.5f;
        }
        if (f8 > 0.5f) {
            f8 = 0.5f;
        }
        if (f10 < -0.5f) {
            f10 = -0.5f;
        }
        float f11 = f10 <= 0.5f ? f10 : 0.5f;
        float[] fArr = InverseM2;
        float f12 = (fArr[6] * f11) + (fArr[3] * f8) + (fArr[0] * f);
        float f13 = (fArr[7] * f11) + (fArr[4] * f8) + (fArr[1] * f);
        float f14 = (fArr[8] * f11) + (fArr[5] * f8) + (fArr[2] * f);
        float f15 = f12 * f12 * f12;
        float f16 = f13 * f13 * f13;
        float f17 = f14 * f14 * f14;
        float[] fArr2 = InverseM1;
        return (fArr2[8] * f17) + (fArr2[5] * f16) + (fArr2[2] * f15);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: xyzaToColor-JlNiLsg$ui_graphics_release */
    public long mo4566xyzaToColorJlNiLsg$ui_graphics_release(float f, float f8, float f10, float f11, ColorSpace colorSpace) {
        float[] fArr = M1;
        float f12 = (fArr[6] * f10) + (fArr[3] * f8) + (fArr[0] * f);
        float f13 = (fArr[7] * f10) + (fArr[4] * f8) + (fArr[1] * f);
        float f14 = (fArr[8] * f10) + (fArr[5] * f8) + (fArr[2] * f);
        float fFastCbrt = MathHelpersKt.fastCbrt(f12);
        float fFastCbrt2 = MathHelpersKt.fastCbrt(f13);
        float fFastCbrt3 = MathHelpersKt.fastCbrt(f14);
        float[] fArr2 = M2;
        return ColorKt.Color((fArr2[6] * fFastCbrt3) + (fArr2[3] * fFastCbrt2) + (fArr2[0] * fFastCbrt), (fArr2[7] * fFastCbrt3) + (fArr2[4] * fFastCbrt2) + (fArr2[1] * fFastCbrt), (fArr2[8] * fFastCbrt3) + (fArr2[5] * fFastCbrt2) + (fArr2[2] * fFastCbrt), f11, colorSpace);
    }
}

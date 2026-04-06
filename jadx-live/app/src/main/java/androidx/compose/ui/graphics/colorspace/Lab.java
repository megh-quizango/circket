package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.ColorKt;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class Lab extends ColorSpace {
    private static final float A = 0.008856452f;
    private static final float B = 7.787037f;
    private static final float C = 0.13793103f;
    public static final Companion Companion = new Companion(null);
    private static final float D = 0.20689656f;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        private Companion() {
        }
    }

    public Lab(String str, int i10) {
        super(str, ColorModel.Companion.m4562getLabxdoWZVw(), i10, null);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public float[] fromXyz(float[] fArr) {
        float f = fArr[0];
        Illuminant illuminant = Illuminant.INSTANCE;
        float f8 = f / illuminant.getD50Xyz$ui_graphics_release()[0];
        float f10 = fArr[1] / illuminant.getD50Xyz$ui_graphics_release()[1];
        float f11 = fArr[2] / illuminant.getD50Xyz$ui_graphics_release()[2];
        float fCbrt = f8 > A ? (float) Math.cbrt(f8) : (f8 * B) + C;
        float fCbrt2 = f10 > A ? (float) Math.cbrt(f10) : (f10 * B) + C;
        float fCbrt3 = f11 > A ? (float) Math.cbrt(f11) : (f11 * B) + C;
        float f12 = (116.0f * fCbrt2) - 16.0f;
        float f13 = (fCbrt - fCbrt2) * 500.0f;
        float f14 = (fCbrt2 - fCbrt3) * 200.0f;
        if (f12 < 0.0f) {
            f12 = 0.0f;
        }
        if (f12 > 100.0f) {
            f12 = 100.0f;
        }
        fArr[0] = f12;
        if (f13 < -128.0f) {
            f13 = -128.0f;
        }
        if (f13 > 128.0f) {
            f13 = 128.0f;
        }
        fArr[1] = f13;
        if (f14 < -128.0f) {
            f14 = -128.0f;
        }
        fArr[2] = f14 <= 128.0f ? f14 : 128.0f;
        return fArr;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public float getMaxValue(int i10) {
        return i10 == 0 ? 100.0f : 128.0f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public float getMinValue(int i10) {
        return i10 == 0 ? 0.0f : -128.0f;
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
        if (f > 100.0f) {
            f = 100.0f;
        }
        if (f8 < -128.0f) {
            f8 = -128.0f;
        }
        if (f8 > 128.0f) {
            f8 = 128.0f;
        }
        float f11 = (f + 16.0f) / 116.0f;
        float f12 = (f8 * 0.002f) + f11;
        float f13 = f12 > D ? f12 * f12 * f12 : (f12 - C) * 0.12841855f;
        float f14 = f11 > D ? f11 * f11 * f11 : (f11 - C) * 0.12841855f;
        Illuminant illuminant = Illuminant.INSTANCE;
        return (((long) Float.floatToRawIntBits(f14 * illuminant.getD50Xyz$ui_graphics_release()[1])) & 4294967295L) | (((long) Float.floatToRawIntBits(f13 * illuminant.getD50Xyz$ui_graphics_release()[0])) << 32);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public float[] toXyz(float[] fArr) {
        float f = fArr[0];
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 100.0f) {
            f = 100.0f;
        }
        fArr[0] = f;
        float f8 = fArr[1];
        if (f8 < -128.0f) {
            f8 = -128.0f;
        }
        if (f8 > 128.0f) {
            f8 = 128.0f;
        }
        fArr[1] = f8;
        float f10 = fArr[2];
        float f11 = f10 >= -128.0f ? f10 : -128.0f;
        float f12 = f11 <= 128.0f ? f11 : 128.0f;
        fArr[2] = f12;
        float f13 = (f + 16.0f) / 116.0f;
        float f14 = (f8 * 0.002f) + f13;
        float f15 = f13 - (f12 * 0.005f);
        float f16 = f14 > D ? f14 * f14 * f14 : (f14 - C) * 0.12841855f;
        float f17 = f13 > D ? f13 * f13 * f13 : (f13 - C) * 0.12841855f;
        float f18 = f15 > D ? f15 * f15 * f15 : (f15 - C) * 0.12841855f;
        Illuminant illuminant = Illuminant.INSTANCE;
        fArr[0] = f16 * illuminant.getD50Xyz$ui_graphics_release()[0];
        fArr[1] = f17 * illuminant.getD50Xyz$ui_graphics_release()[1];
        fArr[2] = f18 * illuminant.getD50Xyz$ui_graphics_release()[2];
        return fArr;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public float toZ$ui_graphics_release(float f, float f8, float f10) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 100.0f) {
            f = 100.0f;
        }
        if (f10 < -128.0f) {
            f10 = -128.0f;
        }
        if (f10 > 128.0f) {
            f10 = 128.0f;
        }
        float f11 = ((f + 16.0f) / 116.0f) - (f10 * 0.005f);
        return (f11 > D ? f11 * f11 * f11 : 0.12841855f * (f11 - C)) * Illuminant.INSTANCE.getD50Xyz$ui_graphics_release()[2];
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: xyzaToColor-JlNiLsg$ui_graphics_release */
    public long mo4566xyzaToColorJlNiLsg$ui_graphics_release(float f, float f8, float f10, float f11, ColorSpace colorSpace) {
        Illuminant illuminant = Illuminant.INSTANCE;
        float f12 = f / illuminant.getD50Xyz$ui_graphics_release()[0];
        float f13 = f8 / illuminant.getD50Xyz$ui_graphics_release()[1];
        float f14 = f10 / illuminant.getD50Xyz$ui_graphics_release()[2];
        float fCbrt = f12 > A ? (float) Math.cbrt(f12) : (f12 * B) + C;
        float fCbrt2 = f13 > A ? (float) Math.cbrt(f13) : (f13 * B) + C;
        float f15 = (116.0f * fCbrt2) - 16.0f;
        float f16 = (fCbrt - fCbrt2) * 500.0f;
        float fCbrt3 = (fCbrt2 - (f14 > A ? (float) Math.cbrt(f14) : (f14 * B) + C)) * 200.0f;
        if (f15 < 0.0f) {
            f15 = 0.0f;
        }
        if (f15 > 100.0f) {
            f15 = 100.0f;
        }
        if (f16 < -128.0f) {
            f16 = -128.0f;
        }
        if (f16 > 128.0f) {
            f16 = 128.0f;
        }
        if (fCbrt3 < -128.0f) {
            fCbrt3 = -128.0f;
        }
        return ColorKt.Color(f15, f16, fCbrt3 <= 128.0f ? fCbrt3 : 128.0f, f11, colorSpace);
    }
}

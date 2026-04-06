package androidx.compose.ui.graphics;

import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Size;
import androidx.collection.ScatterMapKt;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.graphics.colorspace.ColorModel;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.colorspace.DoubleFunction;
import androidx.compose.ui.graphics.colorspace.Rgb;
import androidx.compose.ui.util.MathHelpersKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import d9.h0;
import d9.i0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ColorKt {
    public static final long UnspecifiedColor = 16;

    /* JADX WARN: Removed duplicated region for block: B:110:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0125  */
    @androidx.compose.runtime.Stable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long Color(float r21, float r22, float r23, float r24, androidx.compose.ui.graphics.colorspace.ColorSpace r25) {
        /*
            Method dump skipped, instruction units count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.ColorKt.Color(float, float, float, float, androidx.compose.ui.graphics.colorspace.ColorSpace):long");
    }

    public static /* synthetic */ long Color$default(float f, float f8, float f10, float f11, ColorSpace colorSpace, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            f11 = 1.0f;
        }
        if ((i10 & 16) != 0) {
            colorSpace = ColorSpaces.INSTANCE.getSrgb();
        }
        return Color(f, f8, f10, f11, colorSpace);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ea  */
    @androidx.compose.runtime.Stable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long UncheckedColor(float r17, float r18, float r19, float r20, androidx.compose.ui.graphics.colorspace.ColorSpace r21) {
        /*
            Method dump skipped, instruction units count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.ColorKt.UncheckedColor(float, float, float, float, androidx.compose.ui.graphics.colorspace.ColorSpace):long");
    }

    public static /* synthetic */ long UncheckedColor$default(float f, float f8, float f10, float f11, ColorSpace colorSpace, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            f11 = 1.0f;
        }
        if ((i10 & 16) != 0) {
            colorSpace = ColorSpaces.INSTANCE.getSrgb();
        }
        return UncheckedColor(f, f8, f10, f11, colorSpace);
    }

    private static final float compositeComponent(float f, float f8, float f10, float f11, float f12) {
        if (f12 == 0.0f) {
            return 0.0f;
        }
        return (((1.0f - f10) * (f8 * f11)) + (f * f10)) / f12;
    }

    @Stable
    /* JADX INFO: renamed from: compositeOver--OWjLjI, reason: not valid java name */
    public static final long m4177compositeOverOWjLjI(long j10, long j11) {
        float f;
        float f8;
        long jM4129convertvNxB06k = Color.m4129convertvNxB06k(j10, Color.m4136getColorSpaceimpl(j11));
        float fM4134getAlphaimpl = Color.m4134getAlphaimpl(j11);
        float fM4134getAlphaimpl2 = Color.m4134getAlphaimpl(jM4129convertvNxB06k);
        float f10 = 1.0f - fM4134getAlphaimpl2;
        float f11 = (fM4134getAlphaimpl * f10) + fM4134getAlphaimpl2;
        float fM4138getRedimpl = Color.m4138getRedimpl(jM4129convertvNxB06k);
        float fM4138getRedimpl2 = Color.m4138getRedimpl(j11);
        float f12 = 0.0f;
        if (f11 == 0.0f) {
            f = 0.0f;
        } else {
            f = (((fM4138getRedimpl2 * fM4134getAlphaimpl) * f10) + (fM4138getRedimpl * fM4134getAlphaimpl2)) / f11;
        }
        float fM4137getGreenimpl = Color.m4137getGreenimpl(jM4129convertvNxB06k);
        float fM4137getGreenimpl2 = Color.m4137getGreenimpl(j11);
        if (f11 == 0.0f) {
            f8 = 0.0f;
        } else {
            f8 = (((fM4137getGreenimpl2 * fM4134getAlphaimpl) * f10) + (fM4137getGreenimpl * fM4134getAlphaimpl2)) / f11;
        }
        float fM4135getBlueimpl = Color.m4135getBlueimpl(jM4129convertvNxB06k);
        float fM4135getBlueimpl2 = Color.m4135getBlueimpl(j11);
        if (f11 != 0.0f) {
            f12 = (((fM4135getBlueimpl2 * fM4134getAlphaimpl) * f10) + (fM4135getBlueimpl * fM4134getAlphaimpl2)) / f11;
        }
        return UncheckedColor(f, f8, f12, f11, Color.m4136getColorSpaceimpl(j11));
    }

    @Size(4)
    /* JADX INFO: renamed from: getComponents-8_81llA, reason: not valid java name */
    private static final float[] m4178getComponents8_81llA(long j10) {
        return new float[]{Color.m4138getRedimpl(j10), Color.m4137getGreenimpl(j10), Color.m4135getBlueimpl(j10), Color.m4134getAlphaimpl(j10)};
    }

    public static /* synthetic */ void getUnspecifiedColor$annotations() {
    }

    /* JADX INFO: renamed from: isSpecified-8_81llA, reason: not valid java name */
    public static final boolean m4179isSpecified8_81llA(long j10) {
        return j10 != 16;
    }

    @Stable
    /* JADX INFO: renamed from: isSpecified-8_81llA$annotations, reason: not valid java name */
    public static /* synthetic */ void m4180isSpecified8_81llA$annotations(long j10) {
    }

    /* JADX INFO: renamed from: isUnspecified-8_81llA, reason: not valid java name */
    public static final boolean m4181isUnspecified8_81llA(long j10) {
        return j10 == 16;
    }

    @Stable
    /* JADX INFO: renamed from: isUnspecified-8_81llA$annotations, reason: not valid java name */
    public static /* synthetic */ void m4182isUnspecified8_81llA$annotations(long j10) {
    }

    @Stable
    /* JADX INFO: renamed from: lerp-jxsXWHM, reason: not valid java name */
    public static final long m4183lerpjxsXWHM(long j10, long j11, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f) {
        ColorSpace oklab = ColorSpaces.INSTANCE.getOklab();
        long jM4129convertvNxB06k = Color.m4129convertvNxB06k(j10, oklab);
        long jM4129convertvNxB06k2 = Color.m4129convertvNxB06k(j11, oklab);
        float fM4134getAlphaimpl = Color.m4134getAlphaimpl(jM4129convertvNxB06k);
        float fM4138getRedimpl = Color.m4138getRedimpl(jM4129convertvNxB06k);
        float fM4137getGreenimpl = Color.m4137getGreenimpl(jM4129convertvNxB06k);
        float fM4135getBlueimpl = Color.m4135getBlueimpl(jM4129convertvNxB06k);
        float fM4134getAlphaimpl2 = Color.m4134getAlphaimpl(jM4129convertvNxB06k2);
        float fM4138getRedimpl2 = Color.m4138getRedimpl(jM4129convertvNxB06k2);
        float fM4137getGreenimpl2 = Color.m4137getGreenimpl(jM4129convertvNxB06k2);
        float fM4135getBlueimpl2 = Color.m4135getBlueimpl(jM4129convertvNxB06k2);
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        return Color.m4129convertvNxB06k(UncheckedColor(MathHelpersKt.lerp(fM4138getRedimpl, fM4138getRedimpl2, f), MathHelpersKt.lerp(fM4137getGreenimpl, fM4137getGreenimpl2, f), MathHelpersKt.lerp(fM4135getBlueimpl, fM4135getBlueimpl2, f), MathHelpersKt.lerp(fM4134getAlphaimpl, fM4134getAlphaimpl2, f), oklab), Color.m4136getColorSpaceimpl(j11));
    }

    @Stable
    /* JADX INFO: renamed from: luminance-8_81llA, reason: not valid java name */
    public static final float m4184luminance8_81llA(long j10) {
        ColorSpace colorSpaceM4136getColorSpaceimpl = Color.m4136getColorSpaceimpl(j10);
        if (!ColorModel.m4556equalsimpl0(colorSpaceM4136getColorSpaceimpl.m4565getModelxdoWZVw(), ColorModel.Companion.m4563getRgbxdoWZVw())) {
            InlineClassHelperKt.throwIllegalArgumentException("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) ColorModel.m4559toStringimpl(colorSpaceM4136getColorSpaceimpl.m4565getModelxdoWZVw())));
        }
        DoubleFunction eotfFunc$ui_graphics_release = ((Rgb) colorSpaceM4136getColorSpaceimpl).getEotfFunc$ui_graphics_release();
        double dInvoke = eotfFunc$ui_graphics_release.invoke(Color.m4138getRedimpl(j10));
        float fInvoke = (float) ((eotfFunc$ui_graphics_release.invoke(Color.m4135getBlueimpl(j10)) * 0.0722d) + (eotfFunc$ui_graphics_release.invoke(Color.m4137getGreenimpl(j10)) * 0.7152d) + (dInvoke * 0.2126d));
        if (fInvoke < 0.0f) {
            fInvoke = 0.0f;
        }
        if (fInvoke > 1.0f) {
            return 1.0f;
        }
        return fInvoke;
    }

    /* JADX INFO: renamed from: takeOrElse-DxMtmZc, reason: not valid java name */
    public static final long m4185takeOrElseDxMtmZc(long j10, s9.a aVar) {
        return j10 != 16 ? j10 : ((Color) aVar.invoke()).m4142unboximpl();
    }

    @Stable
    @ColorInt
    /* JADX INFO: renamed from: toArgb-8_81llA, reason: not valid java name */
    public static final int m4186toArgb8_81llA(long j10) {
        long jM4129convertvNxB06k = Color.m4129convertvNxB06k(j10, ColorSpaces.INSTANCE.getSrgb()) >>> 32;
        h0 h0Var = i0.k;
        return (int) jM4129convertvNxB06k;
    }

    public static /* synthetic */ long Color$default(int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            i13 = 255;
        }
        return Color(i10, i11, i12, i13);
    }

    @Stable
    public static final long Color(@ColorInt int i10) {
        long j10 = i10;
        h0 h0Var = i0.k;
        return Color.m4128constructorimpl(j10 << 32);
    }

    @Stable
    public static final long Color(long j10) {
        h0 h0Var = i0.k;
        return Color.m4128constructorimpl(j10 << 32);
    }

    @Stable
    public static final long Color(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG, to = ScatterMapKt.Sentinel) int i10, @IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG, to = ScatterMapKt.Sentinel) int i11, @IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG, to = ScatterMapKt.Sentinel) int i12, @IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG, to = ScatterMapKt.Sentinel) int i13) {
        return Color(((i10 & 255) << 16) | ((i13 & 255) << 24) | ((i11 & 255) << 8) | (i12 & 255));
    }
}

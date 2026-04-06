package androidx.compose.ui.graphics;

import android.graphics.ColorSpace;
import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.colorspace.DoubleFunction;
import androidx.compose.ui.graphics.colorspace.Rgb;
import androidx.compose.ui.graphics.colorspace.TransferParameters;
import androidx.compose.ui.graphics.colorspace.WhitePoint;
import java.util.function.DoubleUnaryOperator;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi(26)
final class ColorSpaceVerificationHelper {
    public static final ColorSpaceVerificationHelper INSTANCE = new ColorSpaceVerificationHelper();

    private ColorSpaceVerificationHelper() {
    }

    @RequiresApi(26)
    public static final ColorSpace androidColorSpace(androidx.compose.ui.graphics.colorspace.ColorSpace colorSpace) {
        ColorSpace colorSpace2;
        ColorSpace colorSpaceObtainAndroidColorSpace;
        ColorSpaces colorSpaces = ColorSpaces.INSTANCE;
        if (s.b(colorSpace, colorSpaces.getSrgb())) {
            colorSpace2 = ColorSpace.get(ColorSpace.Named.SRGB);
        } else if (s.b(colorSpace, colorSpaces.getAces())) {
            colorSpace2 = ColorSpace.get(ColorSpace.Named.ACES);
        } else if (s.b(colorSpace, colorSpaces.getAcescg())) {
            colorSpace2 = ColorSpace.get(ColorSpace.Named.ACESCG);
        } else if (s.b(colorSpace, colorSpaces.getAdobeRgb())) {
            colorSpace2 = ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        } else if (s.b(colorSpace, colorSpaces.getBt2020())) {
            colorSpace2 = ColorSpace.get(ColorSpace.Named.BT2020);
        } else if (s.b(colorSpace, colorSpaces.getBt709())) {
            colorSpace2 = ColorSpace.get(ColorSpace.Named.BT709);
        } else if (s.b(colorSpace, colorSpaces.getCieLab())) {
            colorSpace2 = ColorSpace.get(ColorSpace.Named.CIE_LAB);
        } else if (s.b(colorSpace, colorSpaces.getCieXyz())) {
            colorSpace2 = ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        } else if (s.b(colorSpace, colorSpaces.getDciP3())) {
            colorSpace2 = ColorSpace.get(ColorSpace.Named.DCI_P3);
        } else if (s.b(colorSpace, colorSpaces.getDisplayP3())) {
            colorSpace2 = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        } else if (s.b(colorSpace, colorSpaces.getExtendedSrgb())) {
            colorSpace2 = ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        } else if (s.b(colorSpace, colorSpaces.getLinearExtendedSrgb())) {
            colorSpace2 = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        } else if (s.b(colorSpace, colorSpaces.getLinearSrgb())) {
            colorSpace2 = ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        } else if (s.b(colorSpace, colorSpaces.getNtsc1953())) {
            colorSpace2 = ColorSpace.get(ColorSpace.Named.NTSC_1953);
        } else if (s.b(colorSpace, colorSpaces.getProPhotoRgb())) {
            colorSpace2 = ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        } else if (s.b(colorSpace, colorSpaces.getSmpteC())) {
            colorSpace2 = ColorSpace.get(ColorSpace.Named.SMPTE_C);
        } else {
            if (Build.VERSION.SDK_INT >= 34 && (colorSpaceObtainAndroidColorSpace = ColorSpaceVerificationHelperV34.obtainAndroidColorSpace(colorSpace)) != null) {
                return colorSpaceObtainAndroidColorSpace;
            }
            if (colorSpace instanceof Rgb) {
                Rgb rgb = (Rgb) colorSpace;
                float[] xyz$ui_graphics_release = rgb.getWhitePoint().toXyz$ui_graphics_release();
                TransferParameters transferParameters = rgb.getTransferParameters();
                ColorSpace.Rgb.TransferParameters transferParameters2 = transferParameters != null ? new ColorSpace.Rgb.TransferParameters(transferParameters.getA(), transferParameters.getB(), transferParameters.getC(), transferParameters.getD(), transferParameters.getE(), transferParameters.getF(), transferParameters.getGamma()) : null;
                if (transferParameters2 != null) {
                    return new ColorSpace.Rgb(colorSpace.getName(), rgb.getPrimaries$ui_graphics_release(), xyz$ui_graphics_release, transferParameters2);
                }
                String name = colorSpace.getName();
                float[] primaries$ui_graphics_release = rgb.getPrimaries$ui_graphics_release();
                final s9.c oetf = rgb.getOetf();
                final int i10 = 0;
                DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: androidx.compose.ui.graphics.f
                    @Override // java.util.function.DoubleUnaryOperator
                    public final double applyAsDouble(double d) {
                        switch (i10) {
                            case 0:
                                return ColorSpaceVerificationHelper.androidColorSpace$lambda$0(oetf, d);
                            default:
                                return ColorSpaceVerificationHelper.androidColorSpace$lambda$1(oetf, d);
                        }
                    }
                };
                final s9.c eotf = rgb.getEotf();
                final int i11 = 1;
                return new ColorSpace.Rgb(name, primaries$ui_graphics_release, xyz$ui_graphics_release, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: androidx.compose.ui.graphics.f
                    @Override // java.util.function.DoubleUnaryOperator
                    public final double applyAsDouble(double d) {
                        switch (i11) {
                            case 0:
                                return ColorSpaceVerificationHelper.androidColorSpace$lambda$0(eotf, d);
                            default:
                                return ColorSpaceVerificationHelper.androidColorSpace$lambda$1(eotf, d);
                        }
                    }
                }, rgb.getMinValue(0), rgb.getMaxValue(0));
            }
            colorSpace2 = ColorSpace.get(ColorSpace.Named.SRGB);
        }
        return colorSpace2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double androidColorSpace$lambda$0(s9.c cVar, double d) {
        return ((Number) cVar.invoke(Double.valueOf(d))).doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double androidColorSpace$lambda$1(s9.c cVar, double d) {
        return ((Number) cVar.invoke(Double.valueOf(d))).doubleValue();
    }

    @RequiresApi(26)
    public static final androidx.compose.ui.graphics.colorspace.ColorSpace composeColorSpace(final ColorSpace colorSpace) {
        int id = colorSpace.getId();
        ColorSpace.Named unused = ColorSpace.Named.SRGB;
        if (id == ColorSpace.Named.SRGB.ordinal()) {
            return ColorSpaces.INSTANCE.getSrgb();
        }
        ColorSpace.Named unused2 = ColorSpace.Named.ACES;
        if (id == ColorSpace.Named.ACES.ordinal()) {
            return ColorSpaces.INSTANCE.getAces();
        }
        ColorSpace.Named unused3 = ColorSpace.Named.ACESCG;
        if (id == ColorSpace.Named.ACESCG.ordinal()) {
            return ColorSpaces.INSTANCE.getAcescg();
        }
        ColorSpace.Named unused4 = ColorSpace.Named.ADOBE_RGB;
        if (id == ColorSpace.Named.ADOBE_RGB.ordinal()) {
            return ColorSpaces.INSTANCE.getAdobeRgb();
        }
        ColorSpace.Named unused5 = ColorSpace.Named.BT2020;
        if (id == ColorSpace.Named.BT2020.ordinal()) {
            return ColorSpaces.INSTANCE.getBt2020();
        }
        ColorSpace.Named unused6 = ColorSpace.Named.BT709;
        if (id == ColorSpace.Named.BT709.ordinal()) {
            return ColorSpaces.INSTANCE.getBt709();
        }
        ColorSpace.Named unused7 = ColorSpace.Named.CIE_LAB;
        if (id == ColorSpace.Named.CIE_LAB.ordinal()) {
            return ColorSpaces.INSTANCE.getCieLab();
        }
        ColorSpace.Named unused8 = ColorSpace.Named.CIE_XYZ;
        if (id == ColorSpace.Named.CIE_XYZ.ordinal()) {
            return ColorSpaces.INSTANCE.getCieXyz();
        }
        ColorSpace.Named unused9 = ColorSpace.Named.DCI_P3;
        if (id == ColorSpace.Named.DCI_P3.ordinal()) {
            return ColorSpaces.INSTANCE.getDciP3();
        }
        ColorSpace.Named unused10 = ColorSpace.Named.DISPLAY_P3;
        if (id == ColorSpace.Named.DISPLAY_P3.ordinal()) {
            return ColorSpaces.INSTANCE.getDisplayP3();
        }
        ColorSpace.Named unused11 = ColorSpace.Named.EXTENDED_SRGB;
        if (id == ColorSpace.Named.EXTENDED_SRGB.ordinal()) {
            return ColorSpaces.INSTANCE.getExtendedSrgb();
        }
        ColorSpace.Named unused12 = ColorSpace.Named.LINEAR_EXTENDED_SRGB;
        if (id == ColorSpace.Named.LINEAR_EXTENDED_SRGB.ordinal()) {
            return ColorSpaces.INSTANCE.getLinearExtendedSrgb();
        }
        ColorSpace.Named unused13 = ColorSpace.Named.LINEAR_SRGB;
        if (id == ColorSpace.Named.LINEAR_SRGB.ordinal()) {
            return ColorSpaces.INSTANCE.getLinearSrgb();
        }
        ColorSpace.Named unused14 = ColorSpace.Named.NTSC_1953;
        if (id == ColorSpace.Named.NTSC_1953.ordinal()) {
            return ColorSpaces.INSTANCE.getNtsc1953();
        }
        ColorSpace.Named unused15 = ColorSpace.Named.PRO_PHOTO_RGB;
        if (id == ColorSpace.Named.PRO_PHOTO_RGB.ordinal()) {
            return ColorSpaces.INSTANCE.getProPhotoRgb();
        }
        ColorSpace.Named unused16 = ColorSpace.Named.SMPTE_C;
        if (id == ColorSpace.Named.SMPTE_C.ordinal()) {
            return ColorSpaces.INSTANCE.getSmpteC();
        }
        if (Build.VERSION.SDK_INT >= 34) {
            androidx.compose.ui.graphics.colorspace.ColorSpace colorSpaceObtainComposeColorSpaceFromId = ColorSpaceVerificationHelperV34.obtainComposeColorSpaceFromId(colorSpace.getId());
            if (!s.b(colorSpaceObtainComposeColorSpaceFromId, ColorSpaces.INSTANCE.getUnspecified$ui_graphics_release())) {
                return colorSpaceObtainComposeColorSpaceFromId;
            }
        }
        if (!d.j(colorSpace)) {
            return ColorSpaces.INSTANCE.getSrgb();
        }
        ColorSpace.Rgb.TransferParameters transferParameters = androidx.compose.ui.autofill.b.f(colorSpace).getTransferParameters();
        WhitePoint whitePoint = androidx.compose.ui.autofill.b.f(colorSpace).getWhitePoint().length == 3 ? new WhitePoint(androidx.compose.ui.autofill.b.f(colorSpace).getWhitePoint()[0], androidx.compose.ui.autofill.b.f(colorSpace).getWhitePoint()[1], androidx.compose.ui.autofill.b.f(colorSpace).getWhitePoint()[2]) : new WhitePoint(androidx.compose.ui.autofill.b.f(colorSpace).getWhitePoint()[0], androidx.compose.ui.autofill.b.f(colorSpace).getWhitePoint()[1]);
        TransferParameters transferParameters2 = transferParameters != null ? new TransferParameters(transferParameters.g, transferParameters.a, transferParameters.b, transferParameters.c, transferParameters.d, transferParameters.e, transferParameters.f) : null;
        String name = androidx.compose.ui.autofill.b.f(colorSpace).getName();
        float[] primaries = androidx.compose.ui.autofill.b.f(colorSpace).getPrimaries();
        float[] transform = androidx.compose.ui.autofill.b.f(colorSpace).getTransform();
        final int i10 = 0;
        DoubleFunction doubleFunction = new DoubleFunction() { // from class: androidx.compose.ui.graphics.g
            @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
            public final double invoke(double d) {
                switch (i10) {
                    case 0:
                        return ColorSpaceVerificationHelper.composeColorSpace$lambda$2(colorSpace, d);
                    default:
                        return ColorSpaceVerificationHelper.composeColorSpace$lambda$3(colorSpace, d);
                }
            }
        };
        final int i11 = 1;
        return new Rgb(name, primaries, whitePoint, transform, doubleFunction, new DoubleFunction() { // from class: androidx.compose.ui.graphics.g
            @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
            public final double invoke(double d) {
                switch (i11) {
                    case 0:
                        return ColorSpaceVerificationHelper.composeColorSpace$lambda$2(colorSpace, d);
                    default:
                        return ColorSpaceVerificationHelper.composeColorSpace$lambda$3(colorSpace, d);
                }
            }
        }, androidx.compose.ui.autofill.b.f(colorSpace).getMinValue(0), androidx.compose.ui.autofill.b.f(colorSpace).getMaxValue(0), transferParameters2, androidx.compose.ui.autofill.b.f(colorSpace).getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double composeColorSpace$lambda$2(ColorSpace colorSpace, double d) {
        return androidx.compose.ui.autofill.b.f(colorSpace).getOetf().applyAsDouble(d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double composeColorSpace$lambda$3(ColorSpace colorSpace, double d) {
        return androidx.compose.ui.autofill.b.f(colorSpace).getEotf().applyAsDouble(d);
    }
}

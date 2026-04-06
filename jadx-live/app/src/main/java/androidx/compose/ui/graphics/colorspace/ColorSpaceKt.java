package androidx.compose.ui.graphics.colorspace;

import androidx.collection.MutableIntObjectMap;
import androidx.compose.ui.graphics.colorspace.ColorModel;
import androidx.compose.ui.graphics.colorspace.Connector;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ColorSpaceKt {
    public static final double absRcpResponse(double d, double d10, double d11, double d12, double d13, double d14) {
        return Math.copySign(rcpResponse(d < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? -d : d, d10, d11, d12, d13, d14), d);
    }

    public static final double absResponse(double d, double d10, double d11, double d12, double d13, double d14) {
        return Math.copySign(response(d < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? -d : d, d10, d11, d12, d13, d14), d);
    }

    public static final ColorSpace adapt(ColorSpace colorSpace, WhitePoint whitePoint) {
        return adapt$default(colorSpace, whitePoint, null, 2, null);
    }

    public static /* synthetic */ ColorSpace adapt$default(ColorSpace colorSpace, WhitePoint whitePoint, Adaptation adaptation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            adaptation = Adaptation.Companion.getBradford();
        }
        return adapt(colorSpace, whitePoint, adaptation);
    }

    public static final float[] chromaticAdaptation(float[] fArr, float[] fArr2, float[] fArr3) {
        float[] fArrMul3x3Float3 = mul3x3Float3(fArr, fArr2);
        float[] fArrMul3x3Float32 = mul3x3Float3(fArr, fArr3);
        return mul3x3(inverse3x3(fArr), mul3x3Diag(new float[]{fArrMul3x3Float32[0] / fArrMul3x3Float3[0], fArrMul3x3Float32[1] / fArrMul3x3Float3[1], fArrMul3x3Float32[2] / fArrMul3x3Float3[2]}, fArr));
    }

    public static final boolean compare(TransferParameters transferParameters, TransferParameters transferParameters2) {
        return transferParameters2 != null && Math.abs(transferParameters.getA() - transferParameters2.getA()) < 0.001d && Math.abs(transferParameters.getB() - transferParameters2.getB()) < 0.001d && Math.abs(transferParameters.getC() - transferParameters2.getC()) < 0.001d && Math.abs(transferParameters.getD() - transferParameters2.getD()) < 0.002d && Math.abs(transferParameters.getE() - transferParameters2.getE()) < 0.001d && Math.abs(transferParameters.getF() - transferParameters2.getF()) < 0.001d && Math.abs(transferParameters.getGamma() - transferParameters2.getGamma()) < 0.001d;
    }

    /* JADX INFO: renamed from: connect-YBCOT_4, reason: not valid java name */
    public static final Connector m4567connectYBCOT_4(ColorSpace colorSpace, ColorSpace colorSpace2, int i10) {
        int id$ui_graphics_release = colorSpace.getId$ui_graphics_release();
        int id$ui_graphics_release2 = colorSpace2.getId$ui_graphics_release();
        if ((id$ui_graphics_release | id$ui_graphics_release2) < 0) {
            return m4569createConnectorYBCOT_4(colorSpace, colorSpace2, i10);
        }
        MutableIntObjectMap<Connector> connectors = ConnectorKt.getConnectors();
        int i11 = id$ui_graphics_release | (id$ui_graphics_release2 << 6) | (i10 << 12);
        Connector connectorM4569createConnectorYBCOT_4 = connectors.get(i11);
        if (connectorM4569createConnectorYBCOT_4 == null) {
            connectorM4569createConnectorYBCOT_4 = m4569createConnectorYBCOT_4(colorSpace, colorSpace2, i10);
            connectors.set(i11, connectorM4569createConnectorYBCOT_4);
        }
        return connectorM4569createConnectorYBCOT_4;
    }

    /* JADX INFO: renamed from: connect-YBCOT_4$default, reason: not valid java name */
    public static /* synthetic */ Connector m4568connectYBCOT_4$default(ColorSpace colorSpace, ColorSpace colorSpace2, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            colorSpace2 = ColorSpaces.INSTANCE.getSrgb();
        }
        if ((i11 & 2) != 0) {
            i10 = RenderIntent.Companion.m4584getPerceptualuksYyKA();
        }
        return m4567connectYBCOT_4(colorSpace, colorSpace2, i10);
    }

    /* JADX INFO: renamed from: createConnector-YBCOT_4, reason: not valid java name */
    private static final Connector m4569createConnectorYBCOT_4(ColorSpace colorSpace, ColorSpace colorSpace2, int i10) {
        if (colorSpace == colorSpace2) {
            return Connector.Companion.identity$ui_graphics_release(colorSpace);
        }
        long jM4565getModelxdoWZVw = colorSpace.m4565getModelxdoWZVw();
        ColorModel.Companion companion = ColorModel.Companion;
        k kVar = null;
        return (ColorModel.m4556equalsimpl0(jM4565getModelxdoWZVw, companion.m4563getRgbxdoWZVw()) && ColorModel.m4556equalsimpl0(colorSpace2.m4565getModelxdoWZVw(), companion.m4563getRgbxdoWZVw())) ? new Connector.RgbConnector((Rgb) colorSpace, (Rgb) colorSpace2, i10, kVar) : new Connector(colorSpace, colorSpace2, i10, kVar);
    }

    public static final float[] inverse3x3(float[] fArr) {
        float f = fArr[0];
        float f8 = fArr[3];
        float f10 = fArr[6];
        float f11 = fArr[1];
        float f12 = fArr[4];
        float f13 = fArr[7];
        float f14 = fArr[2];
        float f15 = fArr[5];
        float f16 = fArr[8];
        float f17 = (f12 * f16) - (f13 * f15);
        float f18 = (f13 * f14) - (f11 * f16);
        float f19 = (f11 * f15) - (f12 * f14);
        float f20 = (f10 * f19) + (f8 * f18) + (f * f17);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f17 / f20;
        fArr2[1] = f18 / f20;
        fArr2[2] = f19 / f20;
        fArr2[3] = ((f10 * f15) - (f8 * f16)) / f20;
        fArr2[4] = ((f16 * f) - (f10 * f14)) / f20;
        fArr2[5] = ((f14 * f8) - (f15 * f)) / f20;
        fArr2[6] = ((f8 * f13) - (f10 * f12)) / f20;
        fArr2[7] = ((f10 * f11) - (f13 * f)) / f20;
        fArr2[8] = ((f * f12) - (f8 * f11)) / f20;
        return fArr2;
    }

    public static final float[] mul3x3(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[9];
        if (fArr.length < 9 || fArr2.length < 9) {
            return fArr3;
        }
        float f = fArr[0] * fArr2[0];
        float f8 = fArr[3];
        float f10 = fArr2[1];
        float f11 = fArr[6];
        float f12 = fArr2[2];
        fArr3[0] = (f11 * f12) + (f8 * f10) + f;
        float f13 = fArr[1];
        float f14 = fArr2[0];
        float f15 = fArr[4];
        float f16 = fArr[7];
        float f17 = f16 * f12;
        fArr3[1] = f17 + (f10 * f15) + (f13 * f14);
        float f18 = fArr[2] * f14;
        float f19 = fArr[5];
        float f20 = (fArr2[1] * f19) + f18;
        float f21 = fArr[8];
        fArr3[2] = (f12 * f21) + f20;
        float f22 = fArr[0];
        float f23 = fArr2[3] * f22;
        float f24 = fArr2[4];
        float f25 = (f8 * f24) + f23;
        float f26 = fArr2[5];
        fArr3[3] = (f11 * f26) + f25;
        float f27 = fArr[1];
        float f28 = fArr2[3];
        float f29 = f15 * f24;
        fArr3[4] = (f16 * f26) + f29 + (f27 * f28);
        float f30 = fArr[2];
        float f31 = f26 * f21;
        fArr3[5] = f31 + (f19 * fArr2[4]) + (f28 * f30);
        float f32 = f22 * fArr2[6];
        float f33 = fArr[3];
        float f34 = fArr2[7];
        float f35 = (f33 * f34) + f32;
        float f36 = fArr2[8];
        fArr3[6] = (f11 * f36) + f35;
        float f37 = fArr2[6];
        float f38 = f16 * f36;
        fArr3[7] = f38 + (fArr[4] * f34) + (f27 * f37);
        float f39 = f21 * f36;
        fArr3[8] = f39 + (fArr[5] * fArr2[7]) + (f30 * f37);
        return fArr3;
    }

    public static final float[] mul3x3Diag(float[] fArr, float[] fArr2) {
        float f = fArr[0];
        float f8 = fArr2[0] * f;
        float f10 = fArr[1];
        float f11 = fArr2[1] * f10;
        float f12 = fArr[2];
        return new float[]{f8, f11, fArr2[2] * f12, fArr2[3] * f, fArr2[4] * f10, fArr2[5] * f12, f * fArr2[6], f10 * fArr2[7], f12 * fArr2[8]};
    }

    public static final float[] mul3x3Float3(float[] fArr, float[] fArr2) {
        if (fArr.length < 9 || fArr2.length < 3) {
            return fArr2;
        }
        float f = fArr2[0];
        float f8 = fArr2[1];
        float f10 = fArr2[2];
        fArr2[0] = (fArr[6] * f10) + (fArr[3] * f8) + (fArr[0] * f);
        fArr2[1] = (fArr[7] * f10) + (fArr[4] * f8) + (fArr[1] * f);
        fArr2[2] = (fArr[8] * f10) + (fArr[5] * f8) + (fArr[2] * f);
        return fArr2;
    }

    public static final float mul3x3Float3_0(float[] fArr, float f, float f8, float f10) {
        return (fArr[6] * f10) + (fArr[3] * f8) + (fArr[0] * f);
    }

    public static final float mul3x3Float3_1(float[] fArr, float f, float f8, float f10) {
        return (fArr[7] * f10) + (fArr[4] * f8) + (fArr[1] * f);
    }

    public static final float mul3x3Float3_2(float[] fArr, float f, float f8, float f10) {
        return (fArr[8] * f10) + (fArr[5] * f8) + (fArr[2] * f);
    }

    public static final double rcpResponse(double d, double d10, double d11, double d12, double d13, double d14) {
        return d >= d13 * d12 ? (Math.pow(d, 1.0d / d14) - d11) / d10 : d / d12;
    }

    public static final double response(double d, double d10, double d11, double d12, double d13, double d14) {
        return d >= d13 ? Math.pow((d10 * d) + d11, d14) : d12 * d;
    }

    public static final ColorSpace adapt(ColorSpace colorSpace, WhitePoint whitePoint, Adaptation adaptation) {
        if (ColorModel.m4556equalsimpl0(colorSpace.m4565getModelxdoWZVw(), ColorModel.Companion.m4563getRgbxdoWZVw())) {
            Rgb rgb = (Rgb) colorSpace;
            if (!compare(rgb.getWhitePoint(), whitePoint)) {
                return new Rgb(rgb, mul3x3(chromaticAdaptation(adaptation.getTransform$ui_graphics_release(), rgb.getWhitePoint().toXyz$ui_graphics_release(), whitePoint.toXyz$ui_graphics_release()), rgb.getTransform$ui_graphics_release()), whitePoint);
            }
        }
        return colorSpace;
    }

    public static final double rcpResponse(double d, double d10, double d11, double d12, double d13, double d14, double d15, double d16) {
        return d >= d13 * d12 ? (Math.pow(d - d14, 1.0d / d16) - d11) / d10 : (d - d15) / d12;
    }

    public static final double response(double d, double d10, double d11, double d12, double d13, double d14, double d15, double d16) {
        return d >= d13 ? Math.pow((d10 * d) + d11, d16) + d14 : (d12 * d) + d15;
    }

    public static final boolean compare(WhitePoint whitePoint, WhitePoint whitePoint2) {
        if (whitePoint == whitePoint2) {
            return true;
        }
        return Math.abs(whitePoint.getX() - whitePoint2.getX()) < 0.001f && Math.abs(whitePoint.getY() - whitePoint2.getY()) < 0.001f;
    }

    public static final boolean compare(float[] fArr, float[] fArr2) {
        if (fArr == fArr2) {
            return true;
        }
        int length = fArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (Float.compare(fArr[i10], fArr2[i10]) != 0 && Math.abs(fArr[i10] - fArr2[i10]) > 0.001f) {
                return false;
            }
        }
        return true;
    }
}

package androidx.compose.ui.graphics;

import java.util.Arrays;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ColorMatrix {
    private final float[] values;

    private /* synthetic */ ColorMatrix(float[] fArr) {
        this.values = fArr;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ ColorMatrix m4187boximpl(float[] fArr) {
        return new ColorMatrix(fArr);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static float[] m4188constructorimpl(float[] fArr) {
        return fArr;
    }

    /* JADX INFO: renamed from: constructor-impl$default, reason: not valid java name */
    public static /* synthetic */ float[] m4189constructorimpl$default(float[] fArr, int i10, k kVar) {
        if ((i10 & 1) != 0) {
            fArr = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        }
        return m4188constructorimpl(fArr);
    }

    /* JADX INFO: renamed from: convertRgbToYuv-impl, reason: not valid java name */
    public static final void m4190convertRgbToYuvimpl(float[] fArr) {
        if (fArr.length < 20) {
            return;
        }
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 0.0f;
        fArr[6] = 1.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 0.0f;
        fArr[11] = 0.0f;
        fArr[12] = 1.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 0.0f;
        fArr[16] = 0.0f;
        fArr[17] = 0.0f;
        fArr[18] = 1.0f;
        fArr[19] = 0.0f;
        fArr[0] = 0.299f;
        fArr[1] = 0.587f;
        fArr[2] = 0.114f;
        fArr[5] = -0.16874f;
        fArr[6] = -0.33126f;
        fArr[7] = 0.5f;
        fArr[10] = 0.5f;
        fArr[11] = -0.41869f;
        fArr[12] = -0.08131f;
    }

    /* JADX INFO: renamed from: convertYuvToRgb-impl, reason: not valid java name */
    public static final void m4191convertYuvToRgbimpl(float[] fArr) {
        if (fArr.length < 20) {
            return;
        }
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 0.0f;
        fArr[6] = 1.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 0.0f;
        fArr[11] = 0.0f;
        fArr[12] = 1.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 0.0f;
        fArr[16] = 0.0f;
        fArr[17] = 0.0f;
        fArr[18] = 1.0f;
        fArr[19] = 0.0f;
        fArr[2] = 1.402f;
        fArr[5] = 1.0f;
        fArr[6] = -0.34414f;
        fArr[7] = -0.71414f;
        fArr[10] = 1.0f;
        fArr[11] = 1.772f;
        fArr[12] = 0.0f;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4192equalsimpl(float[] fArr, Object obj) {
        return (obj instanceof ColorMatrix) && s.b(fArr, ((ColorMatrix) obj).m4207unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4193equalsimpl0(float[] fArr, float[] fArr2) {
        return s.b(fArr, fArr2);
    }

    /* JADX INFO: renamed from: get-impl, reason: not valid java name */
    public static final float m4194getimpl(float[] fArr, int i10, int i11) {
        return fArr[(i10 * 5) + i11];
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4195hashCodeimpl(float[] fArr) {
        return Arrays.hashCode(fArr);
    }

    /* JADX INFO: renamed from: reset-impl, reason: not valid java name */
    public static final void m4196resetimpl(float[] fArr) {
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 0.0f;
        fArr[6] = 1.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 0.0f;
        fArr[11] = 0.0f;
        fArr[12] = 1.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 0.0f;
        fArr[16] = 0.0f;
        fArr[17] = 0.0f;
        fArr[18] = 1.0f;
        fArr[19] = 0.0f;
    }

    /* JADX INFO: renamed from: rotateInternal-impl, reason: not valid java name */
    private static final void m4197rotateInternalimpl(float[] fArr, float f, s9.e eVar) {
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 0.0f;
        fArr[6] = 1.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 0.0f;
        fArr[11] = 0.0f;
        fArr[12] = 1.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 0.0f;
        fArr[16] = 0.0f;
        fArr[17] = 0.0f;
        fArr[18] = 1.0f;
        fArr[19] = 0.0f;
        float f8 = f * 0.0027777778f;
        float fFloor = (0.25f + f8) - ((float) Math.floor(r8 + 0.5f));
        float fAbs = Math.abs(fFloor) * 2.0f;
        float f10 = 1.0f - fAbs;
        float fFloor2 = f8 - ((float) Math.floor(0.5f + f8));
        float fAbs2 = Math.abs(fFloor2) * 2.0f;
        float f11 = 1.0f - fAbs2;
        eVar.invoke(Float.valueOf(((fFloor * 8.0f) * f10) / (1.25f - (fAbs * f10))), Float.valueOf(((fFloor2 * 8.0f) * f11) / (1.25f - (fAbs2 * f11))));
    }

    /* JADX INFO: renamed from: set-impl, reason: not valid java name */
    public static final void m4198setimpl(float[] fArr, int i10, int i11, float f) {
        fArr[(i10 * 5) + i11] = f;
    }

    /* JADX INFO: renamed from: set-jHG-Opc, reason: not valid java name */
    public static final void m4199setjHGOpc(float[] fArr, float[] fArr2) {
        if (fArr.length >= 20 && fArr2.length >= 20) {
            fArr[0] = fArr2[0];
            fArr[1] = fArr2[1];
            fArr[2] = fArr2[2];
            fArr[3] = fArr2[3];
            fArr[4] = fArr2[4];
            fArr[5] = fArr2[5];
            fArr[6] = fArr2[6];
            fArr[7] = fArr2[7];
            fArr[8] = fArr2[8];
            fArr[9] = fArr2[9];
            fArr[10] = fArr2[10];
            fArr[11] = fArr2[11];
            fArr[12] = fArr2[12];
            fArr[13] = fArr2[13];
            fArr[14] = fArr2[14];
            fArr[15] = fArr2[15];
            fArr[16] = fArr2[16];
            fArr[17] = fArr2[17];
            fArr[18] = fArr2[18];
            fArr[19] = fArr2[19];
        }
    }

    /* JADX INFO: renamed from: setToRotateBlue-impl, reason: not valid java name */
    public static final void m4200setToRotateBlueimpl(float[] fArr, float f) {
        if (fArr.length < 20) {
            return;
        }
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 0.0f;
        fArr[6] = 1.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 0.0f;
        fArr[11] = 0.0f;
        fArr[12] = 1.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 0.0f;
        fArr[16] = 0.0f;
        fArr[17] = 0.0f;
        fArr[18] = 1.0f;
        fArr[19] = 0.0f;
        float f8 = f * 0.0027777778f;
        float fFloor = (0.25f + f8) - ((float) Math.floor(r3 + 0.5f));
        float fAbs = Math.abs(fFloor) * 2.0f;
        float f10 = 1.0f - fAbs;
        float f11 = ((fFloor * 8.0f) * f10) / (1.25f - (fAbs * f10));
        float fFloor2 = f8 - ((float) Math.floor(0.5f + f8));
        float fAbs2 = Math.abs(fFloor2) * 2.0f;
        float f12 = 1.0f - fAbs2;
        float f13 = ((fFloor2 * 8.0f) * f12) / (1.25f - (fAbs2 * f12));
        fArr[0] = f11;
        fArr[1] = f13;
        fArr[5] = -f13;
        fArr[6] = f11;
    }

    /* JADX INFO: renamed from: setToRotateGreen-impl, reason: not valid java name */
    public static final void m4201setToRotateGreenimpl(float[] fArr, float f) {
        if (fArr.length < 20) {
            return;
        }
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 0.0f;
        fArr[6] = 1.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 0.0f;
        fArr[11] = 0.0f;
        fArr[12] = 1.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 0.0f;
        fArr[16] = 0.0f;
        fArr[17] = 0.0f;
        fArr[18] = 1.0f;
        fArr[19] = 0.0f;
        float f8 = f * 0.0027777778f;
        float fFloor = (0.25f + f8) - ((float) Math.floor(r3 + 0.5f));
        float fAbs = Math.abs(fFloor) * 2.0f;
        float f10 = 1.0f - fAbs;
        float f11 = ((fFloor * 8.0f) * f10) / (1.25f - (fAbs * f10));
        float fFloor2 = f8 - ((float) Math.floor(0.5f + f8));
        float fAbs2 = Math.abs(fFloor2) * 2.0f;
        float f12 = 1.0f - fAbs2;
        float f13 = ((fFloor2 * 8.0f) * f12) / (1.25f - (fAbs2 * f12));
        fArr[0] = f11;
        fArr[2] = -f13;
        fArr[10] = f13;
        fArr[12] = f11;
    }

    /* JADX INFO: renamed from: setToRotateRed-impl, reason: not valid java name */
    public static final void m4202setToRotateRedimpl(float[] fArr, float f) {
        if (fArr.length < 20) {
            return;
        }
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 0.0f;
        fArr[6] = 1.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 0.0f;
        fArr[11] = 0.0f;
        fArr[12] = 1.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 0.0f;
        fArr[16] = 0.0f;
        fArr[17] = 0.0f;
        fArr[18] = 1.0f;
        fArr[19] = 0.0f;
        float f8 = f * 0.0027777778f;
        float fFloor = (0.25f + f8) - ((float) Math.floor(r2 + 0.5f));
        float fAbs = Math.abs(fFloor) * 2.0f;
        float f10 = 1.0f - fAbs;
        float f11 = ((fFloor * 8.0f) * f10) / (1.25f - (fAbs * f10));
        float fFloor2 = f8 - ((float) Math.floor(0.5f + f8));
        float fAbs2 = Math.abs(fFloor2) * 2.0f;
        float f12 = 1.0f - fAbs2;
        float f13 = ((fFloor2 * 8.0f) * f12) / (1.25f - (fAbs2 * f12));
        fArr[6] = f11;
        fArr[7] = f13;
        fArr[11] = -f13;
        fArr[12] = f11;
    }

    /* JADX INFO: renamed from: setToSaturation-impl, reason: not valid java name */
    public static final void m4203setToSaturationimpl(float[] fArr, float f) {
        if (fArr.length < 20) {
            return;
        }
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 0.0f;
        fArr[6] = 1.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 0.0f;
        fArr[11] = 0.0f;
        fArr[12] = 1.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 0.0f;
        fArr[16] = 0.0f;
        fArr[17] = 0.0f;
        fArr[18] = 1.0f;
        fArr[19] = 0.0f;
        float f8 = 1 - f;
        float f10 = 0.213f * f8;
        float f11 = 0.715f * f8;
        float f12 = f8 * 0.072f;
        fArr[0] = f10 + f;
        fArr[1] = f11;
        fArr[2] = f12;
        fArr[5] = f10;
        fArr[6] = f11 + f;
        fArr[7] = f12;
        fArr[10] = f10;
        fArr[11] = f11;
        fArr[12] = f12 + f;
    }

    /* JADX INFO: renamed from: setToScale-impl, reason: not valid java name */
    public static final void m4204setToScaleimpl(float[] fArr, float f, float f8, float f10, float f11) {
        if (fArr.length < 20) {
            return;
        }
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 0.0f;
        fArr[6] = 1.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 0.0f;
        fArr[11] = 0.0f;
        fArr[12] = 1.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 0.0f;
        fArr[16] = 0.0f;
        fArr[17] = 0.0f;
        fArr[18] = 1.0f;
        fArr[19] = 0.0f;
        fArr[0] = f;
        fArr[6] = f8;
        fArr[12] = f10;
        fArr[18] = f11;
    }

    /* JADX INFO: renamed from: timesAssign-jHG-Opc, reason: not valid java name */
    public static final void m4205timesAssignjHGOpc(float[] fArr, float[] fArr2) {
        if (fArr.length < 20) {
            return;
        }
        float f = fArr[0];
        float f8 = fArr2[0];
        float f10 = fArr[1];
        float f11 = fArr2[5];
        float f12 = fArr[2];
        float f13 = fArr2[10];
        float f14 = f12 * f13;
        float f15 = fArr[3];
        float f16 = fArr2[15];
        float f17 = f15 * f16;
        float f18 = f17 + f14 + (f10 * f11) + (f * f8);
        float f19 = fArr2[1];
        float f20 = fArr2[6];
        float f21 = fArr2[11];
        float f22 = f12 * f21;
        float f23 = fArr2[16];
        float f24 = f15 * f23;
        float f25 = f24 + f22 + (f10 * f20) + (f * f19);
        float f26 = fArr2[2];
        float f27 = fArr2[7];
        float f28 = fArr2[12];
        float f29 = f12 * f28;
        float f30 = fArr2[17];
        float f31 = f15 * f30;
        float f32 = f31 + f29 + (f10 * f27) + (f * f26);
        float f33 = fArr2[3];
        float f34 = fArr2[8];
        float f35 = fArr2[13];
        float f36 = f12 * f35;
        float f37 = fArr2[18];
        float f38 = f15 * f37;
        float f39 = f38 + f36 + (f10 * f34) + (f * f33);
        float f40 = fArr2[4];
        float f41 = fArr2[9];
        float f42 = fArr2[14];
        float f43 = f12 * f42;
        float f44 = fArr2[19];
        float f45 = f15 * f44;
        float f46 = f45 + f43 + (f10 * f41) + (f * f40) + fArr[4];
        float f47 = fArr[5];
        float f48 = fArr[6];
        float f49 = fArr[7];
        float f50 = (f49 * f13) + (f48 * f11) + (f47 * f8);
        float f51 = fArr[8];
        float f52 = (f51 * f16) + f50;
        float f53 = (f51 * f23) + (f49 * f21) + (f48 * f20) + (f47 * f19);
        float f54 = (f51 * f30) + (f49 * f28) + (f48 * f27) + (f47 * f26);
        float f55 = (f51 * f37) + (f49 * f35) + (f48 * f34) + (f47 * f33);
        float f56 = f49 * f42;
        float f57 = f51 * f44;
        float f58 = f57 + f56 + (f48 * f41) + (f47 * f40) + fArr[9];
        float f59 = fArr[10];
        float f60 = fArr[11];
        float f61 = fArr[12];
        float f62 = (f61 * f13) + (f60 * f11) + (f59 * f8);
        float f63 = fArr[13];
        float f64 = (f63 * f16) + f62;
        float f65 = (f63 * f23) + (f61 * f21) + (f60 * f20) + (f59 * f19);
        float f66 = (f63 * f30) + (f61 * f28) + (f60 * f27) + (f59 * f26);
        float f67 = (f63 * f37) + (f61 * f35) + (f60 * f34) + (f59 * f33);
        float f68 = f61 * f42;
        float f69 = f63 * f44;
        float f70 = f69 + f68 + (f60 * f41) + (f59 * f40) + fArr[14];
        float f71 = fArr[15];
        float f72 = fArr[16];
        float f73 = (f11 * f72) + (f8 * f71);
        float f74 = fArr[17];
        float f75 = (f13 * f74) + f73;
        float f76 = fArr[18];
        float f77 = (f16 * f76) + f75;
        float f78 = f21 * f74;
        float f79 = f23 * f76;
        float f80 = f79 + f78 + (f20 * f72) + (f19 * f71);
        float f81 = f28 * f74;
        float f82 = f30 * f76;
        float f83 = f82 + f81 + (f27 * f72) + (f26 * f71);
        float f84 = f35 * f74;
        float f85 = f37 * f76;
        float f86 = f85 + f84 + (f34 * f72) + (f33 * f71);
        float f87 = f74 * f42;
        float f88 = f76 * f44;
        float f89 = f88 + f87 + (f72 * f41) + (f71 * f40) + fArr[19];
        fArr[0] = f18;
        fArr[1] = f25;
        fArr[2] = f32;
        fArr[3] = f39;
        fArr[4] = f46;
        fArr[5] = f52;
        fArr[6] = f53;
        fArr[7] = f54;
        fArr[8] = f55;
        fArr[9] = f58;
        fArr[10] = f64;
        fArr[11] = f65;
        fArr[12] = f66;
        fArr[13] = f67;
        fArr[14] = f70;
        fArr[15] = f77;
        fArr[16] = f80;
        fArr[17] = f83;
        fArr[18] = f86;
        fArr[19] = f89;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4206toStringimpl(float[] fArr) {
        return "ColorMatrix(values=" + Arrays.toString(fArr) + ')';
    }

    public boolean equals(Object obj) {
        return m4192equalsimpl(this.values, obj);
    }

    public final float[] getValues() {
        return this.values;
    }

    public int hashCode() {
        return m4195hashCodeimpl(this.values);
    }

    public String toString() {
        return m4206toStringimpl(this.values);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ float[] m4207unboximpl() {
        return this.values;
    }
}

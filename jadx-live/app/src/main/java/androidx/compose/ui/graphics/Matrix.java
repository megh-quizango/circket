package androidx.compose.ui.graphics;

import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import ba.r;
import java.util.Arrays;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class Matrix {
    public static final Companion Companion = new Companion(null);
    public static final int Perspective0 = 3;
    public static final int Perspective1 = 7;
    public static final int Perspective2 = 15;
    public static final int ScaleX = 0;
    public static final int ScaleY = 5;
    public static final int ScaleZ = 10;
    public static final int SkewX = 4;
    public static final int SkewY = 1;
    public static final int TranslateX = 12;
    public static final int TranslateY = 13;
    public static final int TranslateZ = 14;
    private final float[] values;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        private Companion() {
        }
    }

    private /* synthetic */ Matrix(float[] fArr) {
        this.values = fArr;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Matrix m4371boximpl(float[] fArr) {
        return new Matrix(fArr);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static float[] m4372constructorimpl(float[] fArr) {
        return fArr;
    }

    /* JADX INFO: renamed from: constructor-impl$default, reason: not valid java name */
    public static /* synthetic */ float[] m4373constructorimpl$default(float[] fArr, int i10, k kVar) {
        if ((i10 & 1) != 0) {
            fArr = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        }
        return m4372constructorimpl(fArr);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4374equalsimpl(float[] fArr, Object obj) {
        return (obj instanceof Matrix) && s.b(fArr, ((Matrix) obj).m4396unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4375equalsimpl0(float[] fArr, float[] fArr2) {
        return s.b(fArr, fArr2);
    }

    /* JADX INFO: renamed from: get-impl, reason: not valid java name */
    public static final float m4376getimpl(float[] fArr, int i10, int i11) {
        return fArr[(i10 * 4) + i11];
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4377hashCodeimpl(float[] fArr) {
        return Arrays.hashCode(fArr);
    }

    /* JADX INFO: renamed from: invert-impl, reason: not valid java name */
    public static final void m4378invertimpl(float[] fArr) {
        if (fArr.length < 16) {
            return;
        }
        float f = fArr[0];
        float f8 = fArr[1];
        float f10 = fArr[2];
        float f11 = fArr[3];
        float f12 = fArr[4];
        float f13 = fArr[5];
        float f14 = fArr[6];
        float f15 = fArr[7];
        float f16 = fArr[8];
        float f17 = fArr[9];
        float f18 = fArr[10];
        float f19 = fArr[11];
        float f20 = fArr[12];
        float f21 = fArr[13];
        float f22 = fArr[14];
        float f23 = fArr[15];
        float f24 = (f * f13) - (f8 * f12);
        float f25 = (f * f14) - (f10 * f12);
        float f26 = (f * f15) - (f11 * f12);
        float f27 = (f8 * f14) - (f10 * f13);
        float f28 = (f8 * f15) - (f11 * f13);
        float f29 = (f10 * f15) - (f11 * f14);
        float f30 = (f16 * f21) - (f17 * f20);
        float f31 = (f16 * f22) - (f18 * f20);
        float f32 = (f16 * f23) - (f19 * f20);
        float f33 = (f17 * f22) - (f18 * f21);
        float f34 = (f17 * f23) - (f19 * f21);
        float f35 = (f18 * f23) - (f19 * f22);
        float f36 = (f29 * f30) + (((f27 * f32) + ((f26 * f33) + ((f24 * f35) - (f25 * f34)))) - (f28 * f31));
        if (f36 == 0.0f) {
            return;
        }
        float f37 = 1.0f / f36;
        fArr[0] = a5.a.D(f15, f33, (f13 * f35) - (f14 * f34), f37);
        fArr[1] = androidx.compose.foundation.b.a(f11, f33, (f10 * f34) + ((-f8) * f35), f37);
        fArr[2] = a5.a.D(f23, f27, (f21 * f29) - (f22 * f28), f37);
        fArr[3] = androidx.compose.foundation.b.a(f19, f27, (f18 * f28) + ((-f17) * f29), f37);
        float f38 = -f12;
        fArr[4] = androidx.compose.foundation.b.a(f15, f31, (f14 * f32) + (f38 * f35), f37);
        fArr[5] = a5.a.D(f11, f31, (f35 * f) - (f10 * f32), f37);
        float f39 = -f20;
        fArr[6] = androidx.compose.foundation.b.a(f23, f25, (f22 * f26) + (f39 * f29), f37);
        fArr[7] = a5.a.D(f19, f25, (f16 * f29) - (f18 * f26), f37);
        fArr[8] = a5.a.D(f15, f30, (f12 * f34) - (f13 * f32), f37);
        fArr[9] = androidx.compose.foundation.b.a(f11, f30, (f32 * f8) + ((-f) * f34), f37);
        fArr[10] = a5.a.D(f23, f24, (f20 * f28) - (f21 * f26), f37);
        fArr[11] = androidx.compose.foundation.b.a(f19, f24, (f26 * f17) + ((-f16) * f28), f37);
        fArr[12] = androidx.compose.foundation.b.a(f14, f30, (f13 * f31) + (f38 * f33), f37);
        fArr[13] = a5.a.D(f10, f30, (f * f33) - (f8 * f31), f37);
        fArr[14] = androidx.compose.foundation.b.a(f22, f24, (f21 * f25) + (f39 * f27), f37);
        fArr[15] = a5.a.D(f18, f24, (f16 * f27) - (f17 * f25), f37);
    }

    /* JADX INFO: renamed from: map-MK-Hz9U, reason: not valid java name */
    public static final long m4379mapMKHz9U(float[] fArr, long j10) {
        if (fArr.length < 16) {
            return j10;
        }
        float f = fArr[0];
        float f8 = fArr[1];
        float f10 = fArr[3];
        float f11 = fArr[4];
        float f12 = fArr[5];
        float f13 = fArr[7];
        float f14 = fArr[12];
        float f15 = fArr[13];
        float f16 = fArr[15];
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        float f17 = 1 / (((f13 * fIntBitsToFloat2) + (f10 * fIntBitsToFloat)) + f16);
        if ((Float.floatToRawIntBits(f17) & Integer.MAX_VALUE) >= 2139095040) {
            f17 = 0.0f;
        }
        return Offset.m3880constructorimpl((((long) Float.floatToRawIntBits((((f11 * fIntBitsToFloat2) + (f * fIntBitsToFloat)) + f14) * f17)) << 32) | (((long) Float.floatToRawIntBits(((f12 * fIntBitsToFloat2) + (f8 * fIntBitsToFloat) + f15) * f17)) & 4294967295L));
    }

    /* JADX INFO: renamed from: map-impl, reason: not valid java name */
    public static final Rect m4380mapimpl(float[] fArr, Rect rect) {
        if (fArr.length < 16) {
            return rect;
        }
        float f = fArr[0];
        float f8 = fArr[1];
        float f10 = fArr[3];
        float f11 = fArr[4];
        float f12 = fArr[5];
        float f13 = fArr[7];
        float f14 = fArr[12];
        float f15 = fArr[13];
        float f16 = fArr[15];
        float left = rect.getLeft();
        float top = rect.getTop();
        float right = rect.getRight();
        float bottom = rect.getBottom();
        float f17 = f10 * left;
        float f18 = f13 * top;
        float f19 = 1.0f / ((f17 + f18) + f16);
        if ((Float.floatToRawIntBits(f19) & Integer.MAX_VALUE) >= 2139095040) {
            f19 = 0.0f;
        }
        float f20 = f * left;
        float f21 = f11 * top;
        float f22 = (f20 + f21 + f14) * f19;
        float f23 = left * f8;
        float f24 = top * f12;
        float f25 = f19 * (f23 + f24 + f15);
        float f26 = f13 * bottom;
        float f27 = 1.0f / ((f17 + f26) + f16);
        if ((Float.floatToRawIntBits(f27) & Integer.MAX_VALUE) >= 2139095040) {
            f27 = 0.0f;
        }
        float f28 = f11 * bottom;
        float f29 = (f20 + f28 + f14) * f27;
        float f30 = f12 * bottom;
        float f31 = (f23 + f30 + f15) * f27;
        float f32 = f10 * right;
        float f33 = 1.0f / ((f18 + f32) + f16);
        if ((Float.floatToRawIntBits(f33) & Integer.MAX_VALUE) >= 2139095040) {
            f33 = 0.0f;
        }
        float f34 = f * right;
        float f35 = (f34 + f21 + f14) * f33;
        float f36 = right * f8;
        float f37 = (f24 + f36 + f15) * f33;
        float f38 = 1.0f / ((f32 + f26) + f16);
        float f39 = (Float.floatToRawIntBits(f38) & Integer.MAX_VALUE) < 2139095040 ? f38 : 0.0f;
        float f40 = (f34 + f28 + f14) * f39;
        float f41 = (f36 + f30 + f15) * f39;
        return new Rect(Math.min(f22, Math.min(f29, Math.min(f35, f40))), Math.min(f25, Math.min(f31, Math.min(f37, f41))), Math.max(f22, Math.max(f29, Math.max(f35, f40))), Math.max(f25, Math.max(f31, Math.max(f37, f41))));
    }

    /* JADX INFO: renamed from: reset-impl, reason: not valid java name */
    public static final void m4382resetimpl(float[] fArr) {
        if (fArr.length < 16) {
            return;
        }
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 1.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = 0.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 1.0f;
    }

    /* JADX INFO: renamed from: resetToPivotedTransform-impl, reason: not valid java name */
    public static final void m4383resetToPivotedTransformimpl(float[] fArr, float f, float f8, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        double d = ((double) f13) * 0.017453292519943295d;
        float fSin = (float) Math.sin(d);
        float fCos = (float) Math.cos(d);
        float f19 = -fSin;
        float f20 = (f11 * fCos) - (f12 * fSin);
        float f21 = (f12 * fCos) + (f11 * fSin);
        double d10 = ((double) f14) * 0.017453292519943295d;
        float fSin2 = (float) Math.sin(d10);
        float fCos2 = (float) Math.cos(d10);
        float f22 = -fSin2;
        float f23 = fSin * fSin2;
        float f24 = fSin * fCos2;
        float f25 = fCos * fSin2;
        float f26 = fCos * fCos2;
        float f27 = (f21 * fSin2) + (f10 * fCos2);
        float f28 = (f21 * fCos2) + ((-f10) * fSin2);
        double d11 = ((double) f15) * 0.017453292519943295d;
        float fSin3 = (float) Math.sin(d11);
        float fCos3 = (float) Math.cos(d11);
        float f29 = -fSin3;
        float f30 = (fCos3 * f23) + (f29 * fCos2);
        float f31 = (f23 * fSin3) + (fCos2 * fCos3);
        float f32 = fSin3 * fCos;
        float f33 = f31 * f16;
        float f34 = f32 * f16;
        float f35 = ((fSin3 * f24) + (fCos3 * f22)) * f16;
        float f36 = f30 * f17;
        float f37 = fCos * fCos3 * f17;
        float f38 = ((fCos3 * f24) + (f29 * f22)) * f17;
        float f39 = f25 * f18;
        float f40 = f19 * f18;
        float f41 = f26 * f18;
        if (fArr.length < 16) {
            return;
        }
        fArr[0] = f33;
        fArr[1] = f34;
        fArr[2] = f35;
        fArr[3] = 0.0f;
        fArr[4] = f36;
        fArr[5] = f37;
        fArr[6] = f38;
        fArr[7] = 0.0f;
        fArr[8] = f39;
        fArr[9] = f40;
        fArr[10] = f41;
        fArr[11] = 0.0f;
        float f42 = -f;
        fArr[12] = ((f33 * f42) - (f36 * f8)) + f27 + f;
        fArr[13] = ((f34 * f42) - (f37 * f8)) + f20 + f8;
        fArr[14] = ((f42 * f35) - (f8 * f38)) + f28;
        fArr[15] = 1.0f;
    }

    /* JADX INFO: renamed from: resetToPivotedTransform-impl$default, reason: not valid java name */
    public static /* synthetic */ void m4384resetToPivotedTransformimpl$default(float[] fArr, float f, float f8, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = 0.0f;
        }
        if ((i10 & 2) != 0) {
            f8 = 0.0f;
        }
        if ((i10 & 4) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 8) != 0) {
            f11 = 0.0f;
        }
        if ((i10 & 16) != 0) {
            f12 = 0.0f;
        }
        if ((i10 & 32) != 0) {
            f13 = 0.0f;
        }
        if ((i10 & 64) != 0) {
            f14 = 0.0f;
        }
        if ((i10 & 128) != 0) {
            f15 = 0.0f;
        }
        if ((i10 & 256) != 0) {
            f16 = 1.0f;
        }
        if ((i10 & 512) != 0) {
            f17 = 1.0f;
        }
        if ((i10 & 1024) != 0) {
            f18 = 1.0f;
        }
        m4383resetToPivotedTransformimpl(fArr, f, f8, f10, f11, f12, f13, f14, f15, f16, f17, f18);
    }

    /* JADX INFO: renamed from: rotateX-impl, reason: not valid java name */
    public static final void m4385rotateXimpl(float[] fArr, float f) {
        if (fArr.length < 16) {
            return;
        }
        double d = ((double) f) * 0.017453292519943295d;
        float fSin = (float) Math.sin(d);
        float fCos = (float) Math.cos(d);
        float f8 = fArr[1];
        float f10 = fArr[2];
        float f11 = (f8 * fCos) - (f10 * fSin);
        float f12 = fArr[5];
        float f13 = fArr[6];
        float f14 = (f12 * fCos) - (f13 * fSin);
        float f15 = fArr[9];
        float f16 = fArr[10];
        float f17 = (f15 * fCos) - (f16 * fSin);
        float f18 = fArr[13];
        float f19 = fArr[14];
        float f20 = (f18 * fCos) - (f19 * fSin);
        fArr[1] = f11;
        fArr[2] = (f10 * fCos) + (f8 * fSin);
        fArr[5] = f14;
        fArr[6] = (f13 * fCos) + (f12 * fSin);
        fArr[9] = f17;
        fArr[10] = (f16 * fCos) + (f15 * fSin);
        fArr[13] = f20;
        fArr[14] = (f19 * fCos) + (f18 * fSin);
    }

    /* JADX INFO: renamed from: rotateY-impl, reason: not valid java name */
    public static final void m4386rotateYimpl(float[] fArr, float f) {
        if (fArr.length < 16) {
            return;
        }
        double d = ((double) f) * 0.017453292519943295d;
        float fSin = (float) Math.sin(d);
        float fCos = (float) Math.cos(d);
        float f8 = fArr[0];
        float f10 = fArr[2];
        float f11 = (f10 * fSin) + (f8 * fCos);
        float f12 = fArr[4];
        float f13 = fArr[6];
        float f14 = (f13 * fSin) + (f12 * fCos);
        float f15 = fArr[8];
        float f16 = fArr[10];
        float f17 = (f16 * fSin) + (f15 * fCos);
        float f18 = fArr[12];
        float f19 = fArr[14];
        float f20 = (f19 * fSin) + (f18 * fCos);
        fArr[0] = f11;
        fArr[2] = (f10 * fCos) + ((-f8) * fSin);
        fArr[4] = f14;
        fArr[6] = (f13 * fCos) + ((-f12) * fSin);
        fArr[8] = f17;
        fArr[10] = (f16 * fCos) + ((-f15) * fSin);
        fArr[12] = f20;
        fArr[14] = (f19 * fCos) + ((-f18) * fSin);
    }

    /* JADX INFO: renamed from: rotateZ-impl, reason: not valid java name */
    public static final void m4387rotateZimpl(float[] fArr, float f) {
        if (fArr.length < 16) {
            return;
        }
        double d = ((double) f) * 0.017453292519943295d;
        float fSin = (float) Math.sin(d);
        float fCos = (float) Math.cos(d);
        float f8 = fArr[0];
        float f10 = fArr[4];
        float f11 = (fSin * f10) + (fCos * f8);
        float f12 = -fSin;
        float f13 = (f10 * fCos) + (f8 * f12);
        float f14 = fArr[1];
        float f15 = fArr[5];
        float f16 = (fSin * f15) + (fCos * f14);
        float f17 = (f15 * fCos) + (f14 * f12);
        float f18 = fArr[2];
        float f19 = fArr[6];
        float f20 = (fSin * f19) + (fCos * f18);
        float f21 = (f19 * fCos) + (f18 * f12);
        float f22 = fArr[3];
        float f23 = fArr[7];
        float f24 = (fSin * f23) + (fCos * f22);
        fArr[0] = f11;
        fArr[1] = f16;
        fArr[2] = f20;
        fArr[3] = f24;
        fArr[4] = f13;
        fArr[5] = f17;
        fArr[6] = f21;
        fArr[7] = (fCos * f23) + (f12 * f22);
    }

    /* JADX INFO: renamed from: scale-impl, reason: not valid java name */
    public static final void m4388scaleimpl(float[] fArr, float f, float f8, float f10) {
        if (fArr.length < 16) {
            return;
        }
        fArr[0] = fArr[0] * f;
        fArr[1] = fArr[1] * f;
        fArr[2] = fArr[2] * f;
        fArr[3] = fArr[3] * f;
        fArr[4] = fArr[4] * f8;
        fArr[5] = fArr[5] * f8;
        fArr[6] = fArr[6] * f8;
        fArr[7] = fArr[7] * f8;
        fArr[8] = fArr[8] * f10;
        fArr[9] = fArr[9] * f10;
        fArr[10] = fArr[10] * f10;
        fArr[11] = fArr[11] * f10;
    }

    /* JADX INFO: renamed from: scale-impl$default, reason: not valid java name */
    public static /* synthetic */ void m4389scaleimpl$default(float[] fArr, float f, float f8, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = 1.0f;
        }
        if ((i10 & 2) != 0) {
            f8 = 1.0f;
        }
        if ((i10 & 4) != 0) {
            f10 = 1.0f;
        }
        m4388scaleimpl(fArr, f, f8, f10);
    }

    /* JADX INFO: renamed from: set-impl, reason: not valid java name */
    public static final void m4390setimpl(float[] fArr, int i10, int i11, float f) {
        fArr[(i10 * 4) + i11] = f;
    }

    /* JADX INFO: renamed from: setFrom-58bKbWc, reason: not valid java name */
    public static final void m4391setFrom58bKbWc(float[] fArr, float[] fArr2) {
        if (fArr.length >= 16 && fArr2.length >= 16) {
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
        }
    }

    /* JADX INFO: renamed from: timesAssign-58bKbWc, reason: not valid java name */
    public static final void m4392timesAssign58bKbWc(float[] fArr, float[] fArr2) {
        if (fArr.length >= 16 && fArr2.length >= 16) {
            float f = fArr[0];
            float f8 = fArr2[0];
            float f10 = fArr[1];
            float f11 = fArr2[4];
            float f12 = fArr[2];
            float f13 = fArr2[8];
            float f14 = f12 * f13;
            float f15 = fArr[3];
            float f16 = fArr2[12];
            float f17 = f15 * f16;
            float f18 = f17 + f14 + (f10 * f11) + (f * f8);
            float f19 = fArr2[1];
            float f20 = fArr2[5];
            float f21 = fArr2[9];
            float f22 = f12 * f21;
            float f23 = fArr2[13];
            float f24 = f15 * f23;
            float f25 = f24 + f22 + (f10 * f20) + (f * f19);
            float f26 = fArr2[2];
            float f27 = fArr2[6];
            float f28 = fArr2[10];
            float f29 = f12 * f28;
            float f30 = fArr2[14];
            float f31 = f15 * f30;
            float f32 = f31 + f29 + (f10 * f27) + (f * f26);
            float f33 = fArr2[3];
            float f34 = fArr2[7];
            float f35 = fArr2[11];
            float f36 = f12 * f35;
            float f37 = fArr2[15];
            float f38 = f15 * f37;
            float f39 = f38 + f36 + (f10 * f34) + (f * f33);
            float f40 = fArr[4];
            float f41 = fArr[5];
            float f42 = fArr[6];
            float f43 = (f42 * f13) + (f41 * f11) + (f40 * f8);
            float f44 = fArr[7];
            float f45 = (f44 * f16) + f43;
            float f46 = (f44 * f23) + (f42 * f21) + (f41 * f20) + (f40 * f19);
            float f47 = (f44 * f30) + (f42 * f28) + (f41 * f27) + (f40 * f26);
            float f48 = f42 * f35;
            float f49 = f44 * f37;
            float f50 = f49 + f48 + (f41 * f34) + (f40 * f33);
            float f51 = fArr[8];
            float f52 = fArr[9];
            float f53 = fArr[10];
            float f54 = (f53 * f13) + (f52 * f11) + (f51 * f8);
            float f55 = fArr[11];
            float f56 = (f55 * f16) + f54;
            float f57 = (f55 * f23) + (f53 * f21) + (f52 * f20) + (f51 * f19);
            float f58 = (f55 * f30) + (f53 * f28) + (f52 * f27) + (f51 * f26);
            float f59 = f53 * f35;
            float f60 = f55 * f37;
            float f61 = f60 + f59 + (f52 * f34) + (f51 * f33);
            float f62 = fArr[12];
            float f63 = fArr[13];
            float f64 = (f11 * f63) + (f8 * f62);
            float f65 = fArr[14];
            float f66 = (f13 * f65) + f64;
            float f67 = fArr[15];
            float f68 = (f16 * f67) + f66;
            float f69 = f21 * f65;
            float f70 = f23 * f67;
            float f71 = f70 + f69 + (f20 * f63) + (f19 * f62);
            float f72 = f28 * f65;
            float f73 = f30 * f67;
            float f74 = f73 + f72 + (f27 * f63) + (f26 * f62);
            float f75 = f65 * f35;
            float f76 = f67 * f37;
            fArr[0] = f18;
            fArr[1] = f25;
            fArr[2] = f32;
            fArr[3] = f39;
            fArr[4] = f45;
            fArr[5] = f46;
            fArr[6] = f47;
            fArr[7] = f50;
            fArr[8] = f56;
            fArr[9] = f57;
            fArr[10] = f58;
            fArr[11] = f61;
            fArr[12] = f68;
            fArr[13] = f71;
            fArr[14] = f74;
            fArr[15] = f76 + f75 + (f63 * f34) + (f62 * f33);
        }
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4393toStringimpl(float[] fArr) {
        return r.b("\n            |" + fArr[0] + ' ' + fArr[1] + ' ' + fArr[2] + ' ' + fArr[3] + "|\n            |" + fArr[4] + ' ' + fArr[5] + ' ' + fArr[6] + ' ' + fArr[7] + "|\n            |" + fArr[8] + ' ' + fArr[9] + ' ' + fArr[10] + ' ' + fArr[11] + "|\n            |" + fArr[12] + ' ' + fArr[13] + ' ' + fArr[14] + ' ' + fArr[15] + "|\n        ");
    }

    /* JADX INFO: renamed from: translate-impl, reason: not valid java name */
    public static final void m4394translateimpl(float[] fArr, float f, float f8, float f10) {
        if (fArr.length < 16) {
            return;
        }
        float f11 = (fArr[8] * f10) + (fArr[4] * f8) + (fArr[0] * f) + fArr[12];
        float f12 = (fArr[9] * f10) + (fArr[5] * f8) + (fArr[1] * f) + fArr[13];
        float f13 = (fArr[10] * f10) + (fArr[6] * f8) + (fArr[2] * f) + fArr[14];
        float f14 = (fArr[11] * f10) + (fArr[7] * f8) + (fArr[3] * f) + fArr[15];
        fArr[12] = f11;
        fArr[13] = f12;
        fArr[14] = f13;
        fArr[15] = f14;
    }

    /* JADX INFO: renamed from: translate-impl$default, reason: not valid java name */
    public static /* synthetic */ void m4395translateimpl$default(float[] fArr, float f, float f8, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = 0.0f;
        }
        if ((i10 & 2) != 0) {
            f8 = 0.0f;
        }
        if ((i10 & 4) != 0) {
            f10 = 0.0f;
        }
        m4394translateimpl(fArr, f, f8, f10);
    }

    public boolean equals(Object obj) {
        return m4374equalsimpl(this.values, obj);
    }

    public final float[] getValues() {
        return this.values;
    }

    public int hashCode() {
        return m4377hashCodeimpl(this.values);
    }

    public String toString() {
        return m4393toStringimpl(this.values);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ float[] m4396unboximpl() {
        return this.values;
    }

    /* JADX INFO: renamed from: map-impl, reason: not valid java name */
    public static final void m4381mapimpl(float[] fArr, MutableRect mutableRect) {
        if (fArr.length < 16) {
            return;
        }
        float f = fArr[0];
        float f8 = fArr[1];
        float f10 = fArr[3];
        float f11 = fArr[4];
        float f12 = fArr[5];
        float f13 = fArr[7];
        float f14 = fArr[12];
        float f15 = fArr[13];
        float f16 = fArr[15];
        float left = mutableRect.getLeft();
        float top = mutableRect.getTop();
        float right = mutableRect.getRight();
        float bottom = mutableRect.getBottom();
        float f17 = f10 * left;
        float f18 = f13 * top;
        float f19 = 1.0f / ((f17 + f18) + f16);
        if ((Float.floatToRawIntBits(f19) & Integer.MAX_VALUE) >= 2139095040) {
            f19 = 0.0f;
        }
        float f20 = f * left;
        float f21 = f11 * top;
        float f22 = (f20 + f21 + f14) * f19;
        float f23 = left * f8;
        float f24 = top * f12;
        float f25 = (f23 + f24 + f15) * f19;
        float f26 = f13 * bottom;
        float f27 = 1.0f / ((f17 + f26) + f16);
        if ((Float.floatToRawIntBits(f27) & Integer.MAX_VALUE) >= 2139095040) {
            f27 = 0.0f;
        }
        float f28 = f11 * bottom;
        float f29 = (f20 + f28 + f14) * f27;
        float f30 = f12 * bottom;
        float f31 = (f23 + f30 + f15) * f27;
        float f32 = f10 * right;
        float f33 = 1.0f / ((f18 + f32) + f16);
        if ((Float.floatToRawIntBits(f33) & Integer.MAX_VALUE) >= 2139095040) {
            f33 = 0.0f;
        }
        float f34 = f * right;
        float f35 = (f34 + f21 + f14) * f33;
        float f36 = right * f8;
        float f37 = (f24 + f36 + f15) * f33;
        float f38 = 1.0f / ((f32 + f26) + f16);
        float f39 = (Float.floatToRawIntBits(f38) & Integer.MAX_VALUE) < 2139095040 ? f38 : 0.0f;
        float f40 = (f34 + f28 + f14) * f39;
        float f41 = (f36 + f30 + f15) * f39;
        mutableRect.setLeft(Math.min(f22, Math.min(f29, Math.min(f35, f40))));
        mutableRect.setTop(Math.min(f25, Math.min(f31, Math.min(f37, f41))));
        mutableRect.setRight(Math.max(f22, Math.max(f29, Math.max(f35, f40))));
        mutableRect.setBottom(Math.max(f25, Math.max(f31, Math.max(f37, f41))));
    }
}

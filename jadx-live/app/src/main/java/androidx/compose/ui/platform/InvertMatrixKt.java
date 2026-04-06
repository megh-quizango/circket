package androidx.compose.ui.platform;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class InvertMatrixKt {
    /* JADX INFO: renamed from: invertTo-JiSxe2E, reason: not valid java name */
    public static final boolean m6012invertToJiSxe2E(float[] fArr, float[] fArr2) {
        if (fArr.length < 16 || fArr2.length < 16) {
            return false;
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
        if (f36 != 0.0f) {
            float f37 = 1.0f / f36;
            fArr2[0] = a5.a.D(f15, f33, (f13 * f35) - (f14 * f34), f37);
            fArr2[1] = androidx.compose.foundation.b.a(f11, f33, (f10 * f34) + ((-f8) * f35), f37);
            fArr2[2] = a5.a.D(f23, f27, (f21 * f29) - (f22 * f28), f37);
            fArr2[3] = androidx.compose.foundation.b.a(f19, f27, (f18 * f28) + ((-f17) * f29), f37);
            float f38 = -f12;
            fArr2[4] = androidx.compose.foundation.b.a(f15, f31, (f14 * f32) + (f38 * f35), f37);
            fArr2[5] = a5.a.D(f11, f31, (f35 * f) - (f10 * f32), f37);
            float f39 = -f20;
            fArr2[6] = androidx.compose.foundation.b.a(f23, f25, (f22 * f26) + (f39 * f29), f37);
            fArr2[7] = a5.a.D(f19, f25, (f16 * f29) - (f18 * f26), f37);
            fArr2[8] = a5.a.D(f15, f30, (f12 * f34) - (f13 * f32), f37);
            fArr2[9] = androidx.compose.foundation.b.a(f11, f30, (f32 * f8) + ((-f) * f34), f37);
            fArr2[10] = a5.a.D(f23, f24, (f20 * f28) - (f21 * f26), f37);
            fArr2[11] = androidx.compose.foundation.b.a(f19, f24, (f26 * f17) + ((-f16) * f28), f37);
            fArr2[12] = androidx.compose.foundation.b.a(f14, f30, (f13 * f31) + (f38 * f33), f37);
            fArr2[13] = a5.a.D(f10, f30, (f * f33) - (f8 * f31), f37);
            fArr2[14] = androidx.compose.foundation.b.a(f22, f24, (f21 * f25) + (f39 * f27), f37);
            fArr2[15] = a5.a.D(f18, f24, (f16 * f27) - (f17 * f25), f37);
        }
        return !(f36 == 0.0f);
    }
}

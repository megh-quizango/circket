package androidx.compose.animation;

import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpecKt;
import androidx.compose.ui.unit.Density;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SplineBasedDecayKt {
    private static final float EndTension = 1.0f;
    private static final float Inflection = 0.35f;
    private static final float P1 = 0.175f;
    private static final float P2 = 0.35000002f;
    private static final float StartTension = 0.5f;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void computeSplineInfo(float[] fArr, float[] fArr2, int i10) {
        float f;
        float f8;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17 = 0.0f;
        int i11 = 0;
        float f18 = 0.0f;
        while (true) {
            float f19 = 1.0f;
            if (i11 >= i10) {
                fArr2[i10] = 1.0f;
                fArr[i10] = 1.0f;
                return;
            }
            float f20 = i11 / i10;
            float f21 = 1.0f;
            while (true) {
                f = ((f21 - f17) / 2.0f) + f17;
                f8 = f19 - f;
                f10 = f * 3.0f * f8;
                f11 = f * f * f;
                float fD = a5.a.D(f, P2, f8 * P1, f10) + f11;
                f12 = f19;
                if (Math.abs(fD - f20) < 1.0E-5d) {
                    break;
                }
                if (fD > f20) {
                    f21 = f;
                } else {
                    f17 = f;
                }
                f19 = f12;
            }
            float f22 = 0.5f;
            fArr[i11] = (((f8 * 0.5f) + f) * f10) + f11;
            float f23 = f12;
            while (true) {
                f13 = ((f23 - f18) / 2.0f) + f18;
                f14 = f12 - f13;
                f15 = f13 * 3.0f * f14;
                f16 = f13 * f13 * f13;
                float fD2 = a5.a.D(f14, f22, f13, f15) + f16;
                float f24 = f20;
                if (Math.abs(fD2 - f20) >= 1.0E-5d) {
                    if (fD2 > f24) {
                        f23 = f13;
                    } else {
                        f18 = f13;
                    }
                    f20 = f24;
                    f22 = 0.5f;
                }
            }
            fArr2[i11] = (((f13 * P2) + (f14 * P1)) * f15) + f16;
            i11++;
        }
    }

    public static final <T> DecayAnimationSpec<T> splineBasedDecay(Density density) {
        return DecayAnimationSpecKt.generateDecayAnimationSpec(new SplineBasedFloatDecayAnimationSpec(density));
    }
}

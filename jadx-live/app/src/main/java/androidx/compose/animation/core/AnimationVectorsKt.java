package androidx.compose.animation.core;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AnimationVectorsKt {
    public static final AnimationVector1D AnimationVector(float f) {
        return new AnimationVector1D(f);
    }

    public static final <T extends AnimationVector> T copy(T t2) {
        T t10 = (T) newInstance(t2);
        int size$animation_core_release = t10.getSize$animation_core_release();
        for (int i10 = 0; i10 < size$animation_core_release; i10++) {
            t10.set$animation_core_release(i10, t2.get$animation_core_release(i10));
        }
        return t10;
    }

    public static final <T extends AnimationVector> void copyFrom(T t2, T t10) {
        int size$animation_core_release = t2.getSize$animation_core_release();
        for (int i10 = 0; i10 < size$animation_core_release; i10++) {
            t2.set$animation_core_release(i10, t10.get$animation_core_release(i10));
        }
    }

    public static final <T extends AnimationVector> T newInstance(T t2) {
        T t10 = (T) t2.newVector$animation_core_release();
        s.e(t10, "null cannot be cast to non-null type T of androidx.compose.animation.core.AnimationVectorsKt.newInstance");
        return t10;
    }

    public static final AnimationVector2D AnimationVector(float f, float f8) {
        return new AnimationVector2D(f, f8);
    }

    public static final AnimationVector3D AnimationVector(float f, float f8, float f10) {
        return new AnimationVector3D(f, f8, f10);
    }

    public static final AnimationVector4D AnimationVector(float f, float f8, float f10, float f11) {
        return new AnimationVector4D(f, f8, f10, f11);
    }
}

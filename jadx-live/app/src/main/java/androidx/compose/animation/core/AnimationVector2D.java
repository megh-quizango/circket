package androidx.compose.animation.core;

import androidx.compose.runtime.internal.StabilityInferred;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class AnimationVector2D extends AnimationVector {
    public static final int $stable = 8;
    private final int size;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private float f220v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private float f221v2;

    public AnimationVector2D(float f, float f8) {
        super(null);
        this.f220v1 = f;
        this.f221v2 = f8;
        this.size = 2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AnimationVector2D)) {
            return false;
        }
        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
        return animationVector2D.f220v1 == this.f220v1 && animationVector2D.f221v2 == this.f221v2;
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public float get$animation_core_release(int i10) {
        if (i10 == 0) {
            return this.f220v1;
        }
        if (i10 != 1) {
            return 0.0f;
        }
        return this.f221v2;
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public int getSize$animation_core_release() {
        return this.size;
    }

    public final float getV1() {
        return this.f220v1;
    }

    public final float getV2() {
        return this.f221v2;
    }

    public int hashCode() {
        return Float.hashCode(this.f221v2) + (Float.hashCode(this.f220v1) * 31);
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public void reset$animation_core_release() {
        this.f220v1 = 0.0f;
        this.f221v2 = 0.0f;
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public void set$animation_core_release(int i10, float f) {
        if (i10 == 0) {
            this.f220v1 = f;
        } else {
            if (i10 != 1) {
                return;
            }
            this.f221v2 = f;
        }
    }

    public final void setV1$animation_core_release(float f) {
        this.f220v1 = f;
    }

    public final void setV2$animation_core_release(float f) {
        this.f221v2 = f;
    }

    public String toString() {
        return "AnimationVector2D: v1 = " + this.f220v1 + ", v2 = " + this.f221v2;
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public AnimationVector2D newVector$animation_core_release() {
        return new AnimationVector2D(0.0f, 0.0f);
    }
}

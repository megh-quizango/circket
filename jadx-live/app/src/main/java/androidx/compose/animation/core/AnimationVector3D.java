package androidx.compose.animation.core;

import androidx.compose.runtime.internal.StabilityInferred;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class AnimationVector3D extends AnimationVector {
    public static final int $stable = 8;
    private final int size;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private float f222v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private float f223v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private float f224v3;

    public AnimationVector3D(float f, float f8, float f10) {
        super(null);
        this.f222v1 = f;
        this.f223v2 = f8;
        this.f224v3 = f10;
        this.size = 3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AnimationVector3D)) {
            return false;
        }
        AnimationVector3D animationVector3D = (AnimationVector3D) obj;
        return animationVector3D.f222v1 == this.f222v1 && animationVector3D.f223v2 == this.f223v2 && animationVector3D.f224v3 == this.f224v3;
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public float get$animation_core_release(int i10) {
        if (i10 == 0) {
            return this.f222v1;
        }
        if (i10 == 1) {
            return this.f223v2;
        }
        if (i10 != 2) {
            return 0.0f;
        }
        return this.f224v3;
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public int getSize$animation_core_release() {
        return this.size;
    }

    public final float getV1() {
        return this.f222v1;
    }

    public final float getV2() {
        return this.f223v2;
    }

    public final float getV3() {
        return this.f224v3;
    }

    public int hashCode() {
        return Float.hashCode(this.f224v3) + a5.a.b(this.f223v2, Float.hashCode(this.f222v1) * 31, 31);
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public void reset$animation_core_release() {
        this.f222v1 = 0.0f;
        this.f223v2 = 0.0f;
        this.f224v3 = 0.0f;
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public void set$animation_core_release(int i10, float f) {
        if (i10 == 0) {
            this.f222v1 = f;
        } else if (i10 == 1) {
            this.f223v2 = f;
        } else {
            if (i10 != 2) {
                return;
            }
            this.f224v3 = f;
        }
    }

    public final void setV1$animation_core_release(float f) {
        this.f222v1 = f;
    }

    public final void setV2$animation_core_release(float f) {
        this.f223v2 = f;
    }

    public final void setV3$animation_core_release(float f) {
        this.f224v3 = f;
    }

    public String toString() {
        return "AnimationVector3D: v1 = " + this.f222v1 + ", v2 = " + this.f223v2 + ", v3 = " + this.f224v3;
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public AnimationVector3D newVector$animation_core_release() {
        return new AnimationVector3D(0.0f, 0.0f, 0.0f);
    }
}

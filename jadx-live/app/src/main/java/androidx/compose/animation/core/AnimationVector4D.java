package androidx.compose.animation.core;

import androidx.compose.runtime.internal.StabilityInferred;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class AnimationVector4D extends AnimationVector {
    public static final int $stable = 8;
    private final int size;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private float f225v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private float f226v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private float f227v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private float f228v4;

    public AnimationVector4D(float f, float f8, float f10, float f11) {
        super(null);
        this.f225v1 = f;
        this.f226v2 = f8;
        this.f227v3 = f10;
        this.f228v4 = f11;
        this.size = 4;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AnimationVector4D)) {
            return false;
        }
        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
        return animationVector4D.f225v1 == this.f225v1 && animationVector4D.f226v2 == this.f226v2 && animationVector4D.f227v3 == this.f227v3 && animationVector4D.f228v4 == this.f228v4;
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public float get$animation_core_release(int i10) {
        if (i10 == 0) {
            return this.f225v1;
        }
        if (i10 == 1) {
            return this.f226v2;
        }
        if (i10 == 2) {
            return this.f227v3;
        }
        if (i10 != 3) {
            return 0.0f;
        }
        return this.f228v4;
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public int getSize$animation_core_release() {
        return this.size;
    }

    public final float getV1() {
        return this.f225v1;
    }

    public final float getV2() {
        return this.f226v2;
    }

    public final float getV3() {
        return this.f227v3;
    }

    public final float getV4() {
        return this.f228v4;
    }

    public int hashCode() {
        return Float.hashCode(this.f228v4) + a5.a.b(this.f227v3, a5.a.b(this.f226v2, Float.hashCode(this.f225v1) * 31, 31), 31);
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public void reset$animation_core_release() {
        this.f225v1 = 0.0f;
        this.f226v2 = 0.0f;
        this.f227v3 = 0.0f;
        this.f228v4 = 0.0f;
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public void set$animation_core_release(int i10, float f) {
        if (i10 == 0) {
            this.f225v1 = f;
            return;
        }
        if (i10 == 1) {
            this.f226v2 = f;
        } else if (i10 == 2) {
            this.f227v3 = f;
        } else {
            if (i10 != 3) {
                return;
            }
            this.f228v4 = f;
        }
    }

    public final void setV1$animation_core_release(float f) {
        this.f225v1 = f;
    }

    public final void setV2$animation_core_release(float f) {
        this.f226v2 = f;
    }

    public final void setV3$animation_core_release(float f) {
        this.f227v3 = f;
    }

    public final void setV4$animation_core_release(float f) {
        this.f228v4 = f;
    }

    public String toString() {
        return "AnimationVector4D: v1 = " + this.f225v1 + ", v2 = " + this.f226v2 + ", v3 = " + this.f227v3 + ", v4 = " + this.f228v4;
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public AnimationVector4D newVector$animation_core_release() {
        return new AnimationVector4D(0.0f, 0.0f, 0.0f, 0.0f);
    }
}

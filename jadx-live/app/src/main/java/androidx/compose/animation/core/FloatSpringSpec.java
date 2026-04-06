package androidx.compose.animation.core;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class FloatSpringSpec implements FloatAnimationSpec {
    public static final int $stable = 8;
    private final float dampingRatio;
    private final SpringSimulation spring;
    private final float stiffness;
    private final float visibilityThreshold;

    public FloatSpringSpec() {
        this(0.0f, 0.0f, 0.0f, 7, null);
    }

    public final float getDampingRatio() {
        return this.dampingRatio;
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public long getDurationNanos(float f, float f8, float f10) {
        float stiffness = this.spring.getStiffness();
        float dampingRatio = this.spring.getDampingRatio();
        float f11 = f - f8;
        float f12 = this.visibilityThreshold;
        return SpringEstimationKt.estimateAnimationDurationMillis(stiffness, dampingRatio, f10 / f12, f11 / f12, 1.0f) * 1000000;
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public float getEndVelocity(float f, float f8, float f10) {
        return 0.0f;
    }

    public final float getStiffness() {
        return this.stiffness;
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public float getValueFromNanos(long j10, float f, float f8, float f10) {
        this.spring.setFinalPosition(f8);
        return Motion.m157getValueimpl(this.spring.m164updateValuesIJZedt4$animation_core_release(f, f10, j10 / 1000000));
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public float getVelocityFromNanos(long j10, float f, float f8, float f10) {
        this.spring.setFinalPosition(f8);
        return Motion.m158getVelocityimpl(this.spring.m164updateValuesIJZedt4$animation_core_release(f, f10, j10 / 1000000));
    }

    public FloatSpringSpec(float f, float f8, float f10) {
        this.dampingRatio = f;
        this.stiffness = f8;
        this.visibilityThreshold = f10;
        SpringSimulation springSimulation = new SpringSimulation(1.0f);
        springSimulation.setDampingRatio(f);
        springSimulation.setStiffness(f8);
        this.spring = springSimulation;
    }

    public /* synthetic */ FloatSpringSpec(float f, float f8, float f10, int i10, k kVar) {
        this((i10 & 1) != 0 ? 1.0f : f, (i10 & 2) != 0 ? 1500.0f : f8, (i10 & 4) != 0 ? 0.01f : f10);
    }
}

package androidx.compose.foundation.layout;

import androidx.compose.animation.core.FloatDecayAnimationSpec;
import androidx.compose.foundation.layout.AndroidFlingSpline;
import androidx.compose.ui.unit.Density;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class SplineBasedFloatDecayAnimationSpec implements FloatDecayAnimationSpec {
    private final float magicPhysicalCoefficient;

    public SplineBasedFloatDecayAnimationSpec(Density density) {
        this.magicPhysicalCoefficient = density.getDensity() * 386.0878f * 160.0f * 0.84f;
    }

    private final double getSplineDeceleration(float f) {
        return AndroidFlingSpline.INSTANCE.deceleration(f, WindowInsetsConnection_androidKt.PlatformFlingScrollFriction * this.magicPhysicalCoefficient);
    }

    public final float flingDistance(float f) {
        double splineDeceleration = getSplineDeceleration(f);
        return Math.signum(f) * ((float) (Math.exp((WindowInsetsConnection_androidKt.DecelerationRate / WindowInsetsConnection_androidKt.DecelMinusOne) * splineDeceleration) * ((double) (WindowInsetsConnection_androidKt.PlatformFlingScrollFriction * this.magicPhysicalCoefficient))));
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public float getAbsVelocityThreshold() {
        return 0.0f;
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public long getDurationNanos(float f, float f8) {
        return (long) (Math.exp(getSplineDeceleration(f8) / WindowInsetsConnection_androidKt.DecelMinusOne) * 1.0E9d);
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public float getTargetValue(float f, float f8) {
        return f + flingDistance(f8);
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public float getValueFromNanos(long j10, float f, float f8) {
        long durationNanos = getDurationNanos(0.0f, f8);
        return (AndroidFlingSpline.FlingResult.m568getDistanceCoefficientimpl(AndroidFlingSpline.INSTANCE.m563flingPositionLfoxSSI(durationNanos > 0 ? j10 / durationNanos : 1.0f)) * flingDistance(f8)) + f;
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public float getVelocityFromNanos(long j10, float f, float f8) {
        long durationNanos = getDurationNanos(0.0f, f8);
        return ((AndroidFlingSpline.FlingResult.m569getVelocityCoefficientimpl(AndroidFlingSpline.INSTANCE.m563flingPositionLfoxSSI(durationNanos > 0 ? j10 / durationNanos : 1.0f)) * flingDistance(f8)) / durationNanos) * 1.0E9f;
    }
}

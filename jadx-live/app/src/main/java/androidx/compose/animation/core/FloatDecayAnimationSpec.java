package androidx.compose.animation.core;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface FloatDecayAnimationSpec {
    float getAbsVelocityThreshold();

    long getDurationNanos(float f, float f8);

    float getTargetValue(float f, float f8);

    float getValueFromNanos(long j10, float f, float f8);

    float getVelocityFromNanos(long j10, float f, float f8);
}

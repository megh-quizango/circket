package androidx.compose.animation.core;

import androidx.collection.IntList;
import androidx.collection.IntObjectMap;
import androidx.compose.animation.core.AnimationVector;
import androidx.compose.runtime.internal.StabilityInferred;
import d9.q;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
@ExperimentalAnimationSpecApi
public final class VectorizedMonoSplineKeyframesSpec<V extends AnimationVector> implements VectorizedDurationBasedAnimationSpec<V> {
    public static final int $stable = 8;
    private final int delayMillis;
    private final int durationMillis;
    private final IntObjectMap<q> keyframes;
    private V lastInitialValue;
    private V lastTargetValue;
    private MonoSpline monoSpline;
    private final float periodicBias;
    private float[] times;
    private final IntList timestamps;
    private V valueVector;
    private float[][] values;
    private V velocityVector;

    public VectorizedMonoSplineKeyframesSpec(IntList intList, IntObjectMap<q> intObjectMap, int i10, int i11, float f) {
        this.timestamps = intList;
        this.keyframes = intObjectMap;
        this.durationMillis = i10;
        this.delayMillis = i11;
        this.periodicBias = f;
    }

    private final int findEntryForTimeMillis(int i10) {
        int iBinarySearch$default = IntListExtensionKt.binarySearch$default(this.timestamps, i10, 0, 0, 6, null);
        return iBinarySearch$default < -1 ? -(iBinarySearch$default + 2) : iBinarySearch$default;
    }

    private final float getEasedTimeFromIndex(int i10, int i11) {
        float fTransform;
        IntList intList = this.timestamps;
        if (i10 >= intList._size - 1) {
            fTransform = i11;
        } else {
            int i12 = intList.get(i10);
            int i13 = this.timestamps.get(i10 + 1);
            if (i11 == i12) {
                fTransform = i12;
            } else {
                float f = i13 - i12;
                fTransform = (getEasing(i10).transform((i11 - i12) / f) * f) + i12;
            }
        }
        return fTransform / 1000;
    }

    private final Easing getEasing(int i10) {
        Easing easing;
        q qVar = this.keyframes.get(this.timestamps.get(i10));
        return (qVar == null || (easing = (Easing) qVar.k) == null) ? EasingKt.getLinearEasing() : easing;
    }

    private final void init(V v10, V v11, V v12) {
        float[] fArr;
        float[] fArr2;
        if (this.valueVector == null) {
            this.valueVector = (V) AnimationVectorsKt.newInstance(v10);
            this.velocityVector = (V) AnimationVectorsKt.newInstance(v12);
            int size = this.timestamps.getSize();
            float[] fArr3 = new float[size];
            for (int i10 = 0; i10 < size; i10++) {
                fArr3[i10] = this.timestamps.get(i10) / 1000;
            }
            this.times = fArr3;
        }
        if (this.monoSpline != null && s.b(this.lastInitialValue, v10) && s.b(this.lastTargetValue, v11)) {
            return;
        }
        boolean zB = s.b(this.lastInitialValue, v10);
        boolean zB2 = s.b(this.lastTargetValue, v11);
        this.lastInitialValue = v10;
        this.lastTargetValue = v11;
        int size$animation_core_release = v10.getSize$animation_core_release();
        if (this.values == null) {
            int size2 = this.timestamps.getSize();
            float[][] fArr4 = new float[size2][];
            for (int i11 = 0; i11 < size2; i11++) {
                int i12 = this.timestamps.get(i11);
                if (i12 != 0) {
                    if (i12 != getDurationMillis()) {
                        fArr = new float[size$animation_core_release];
                        q qVar = this.keyframes.get(i12);
                        s.d(qVar);
                        AnimationVector animationVector = (AnimationVector) qVar.f1832j;
                        for (int i13 = 0; i13 < size$animation_core_release; i13++) {
                            fArr[i13] = animationVector.get$animation_core_release(i13);
                        }
                    } else if (this.keyframes.contains(i12)) {
                        fArr = new float[size$animation_core_release];
                        q qVar2 = this.keyframes.get(i12);
                        s.d(qVar2);
                        AnimationVector animationVector2 = (AnimationVector) qVar2.f1832j;
                        for (int i14 = 0; i14 < size$animation_core_release; i14++) {
                            fArr[i14] = animationVector2.get$animation_core_release(i14);
                        }
                    } else {
                        fArr2 = new float[size$animation_core_release];
                        for (int i15 = 0; i15 < size$animation_core_release; i15++) {
                            fArr2[i15] = v11.get$animation_core_release(i15);
                        }
                    }
                    fArr2 = fArr;
                } else if (this.keyframes.contains(i12)) {
                    fArr = new float[size$animation_core_release];
                    q qVar3 = this.keyframes.get(i12);
                    s.d(qVar3);
                    AnimationVector animationVector3 = (AnimationVector) qVar3.f1832j;
                    for (int i16 = 0; i16 < size$animation_core_release; i16++) {
                        fArr[i16] = animationVector3.get$animation_core_release(i16);
                    }
                    fArr2 = fArr;
                } else {
                    fArr2 = new float[size$animation_core_release];
                    for (int i17 = 0; i17 < size$animation_core_release; i17++) {
                        fArr2[i17] = v10.get$animation_core_release(i17);
                    }
                }
                fArr4[i11] = fArr2;
            }
            this.values = fArr4;
        } else {
            if (!zB && !this.keyframes.contains(0)) {
                float[][] fArr5 = this.values;
                if (fArr5 == null) {
                    s.o("values");
                    throw null;
                }
                int iBinarySearch$default = IntListExtensionKt.binarySearch$default(this.timestamps, 0, 0, 0, 6, null);
                float[] fArr6 = new float[size$animation_core_release];
                for (int i18 = 0; i18 < size$animation_core_release; i18++) {
                    fArr6[i18] = v10.get$animation_core_release(i18);
                }
                fArr5[iBinarySearch$default] = fArr6;
            }
            if (!zB2 && !this.keyframes.contains(getDurationMillis())) {
                float[][] fArr7 = this.values;
                if (fArr7 == null) {
                    s.o("values");
                    throw null;
                }
                int iBinarySearch$default2 = IntListExtensionKt.binarySearch$default(this.timestamps, getDurationMillis(), 0, 0, 6, null);
                float[] fArr8 = new float[size$animation_core_release];
                for (int i19 = 0; i19 < size$animation_core_release; i19++) {
                    fArr8[i19] = v11.get$animation_core_release(i19);
                }
                fArr7[iBinarySearch$default2] = fArr8;
            }
        }
        float[] fArr9 = this.times;
        if (fArr9 == null) {
            s.o("times");
            throw null;
        }
        float[][] fArr10 = this.values;
        if (fArr10 == null) {
            s.o("values");
            throw null;
        }
        this.monoSpline = new MonoSpline(fArr9, fArr10, this.periodicBias);
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec
    public int getDelayMillis() {
        return this.delayMillis;
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec
    public int getDurationMillis() {
        return this.durationMillis;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public V getValueFromNanos(long j10, V v10, V v11, V v12) {
        int iClampPlayTime = (int) VectorizedAnimationSpecKt.clampPlayTime(this, j10 / 1000000);
        if (this.keyframes.containsKey(iClampPlayTime)) {
            q qVar = this.keyframes.get(iClampPlayTime);
            s.d(qVar);
            return (V) qVar.f1832j;
        }
        if (iClampPlayTime >= getDurationMillis()) {
            return v11;
        }
        if (iClampPlayTime <= 0) {
            return v10;
        }
        init(v10, v11, v12);
        int iFindEntryForTimeMillis = findEntryForTimeMillis(iClampPlayTime);
        MonoSpline monoSpline = this.monoSpline;
        if (monoSpline == null) {
            s.o("monoSpline");
            throw null;
        }
        float easedTimeFromIndex = getEasedTimeFromIndex(iFindEntryForTimeMillis, iClampPlayTime);
        V v13 = this.valueVector;
        if (v13 == null) {
            s.o("valueVector");
            throw null;
        }
        monoSpline.getPos(easedTimeFromIndex, v13, iFindEntryForTimeMillis);
        V v14 = this.valueVector;
        if (v14 != null) {
            return v14;
        }
        s.o("valueVector");
        throw null;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public V getVelocityFromNanos(long j10, V v10, V v11, V v12) {
        int iClampPlayTime = (int) VectorizedAnimationSpecKt.clampPlayTime(this, j10 / 1000000);
        if (iClampPlayTime < 0) {
            return v12;
        }
        init(v10, v11, v12);
        int iFindEntryForTimeMillis = findEntryForTimeMillis(iClampPlayTime);
        MonoSpline monoSpline = this.monoSpline;
        if (monoSpline == null) {
            s.o("monoSpline");
            throw null;
        }
        float easedTimeFromIndex = getEasedTimeFromIndex(iFindEntryForTimeMillis, iClampPlayTime);
        V v13 = this.velocityVector;
        if (v13 == null) {
            s.o("velocityVector");
            throw null;
        }
        monoSpline.getSlope(easedTimeFromIndex, v13, iFindEntryForTimeMillis);
        V v14 = this.velocityVector;
        if (v14 != null) {
            return v14;
        }
        s.o("velocityVector");
        throw null;
    }
}

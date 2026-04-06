package androidx.compose.animation.core;

import androidx.collection.IntList;
import androidx.collection.IntObjectMap;
import androidx.collection.MutableIntList;
import androidx.collection.MutableIntObjectMap;
import androidx.compose.animation.core.AnimationVector;
import androidx.compose.runtime.internal.StabilityInferred;
import d9.q;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class VectorizedKeyframesSpec<V extends AnimationVector> implements VectorizedDurationBasedAnimationSpec<V> {
    public static final int $stable = 8;
    private ArcSpline arcSpline;
    private final Easing defaultEasing;
    private final int delayMillis;
    private final int durationMillis;
    private final int initialArcMode;
    private final IntObjectMap<VectorizedKeyframeSpecElementInfo<V>> keyframes;
    private V lastInitialValue;
    private V lastTargetValue;
    private int[] modes;
    private float[] posArray;
    private float[] slopeArray;
    private float[] times;
    private final IntList timestamps;
    private V valueVector;
    private V velocityVector;

    public /* synthetic */ VectorizedKeyframesSpec(IntList intList, IntObjectMap intObjectMap, int i10, int i11, Easing easing, int i12, k kVar) {
        this(intList, intObjectMap, i10, i11, easing, i12);
    }

    private final int findEntryForTimeMillis(int i10) {
        int iBinarySearch$default = IntListExtensionKt.binarySearch$default(this.timestamps, i10, 0, 0, 6, null);
        return iBinarySearch$default < -1 ? -(iBinarySearch$default + 2) : iBinarySearch$default;
    }

    private final float getEasedTime(int i10) {
        return getEasedTimeFromIndex(findEntryForTimeMillis(i10), i10, false);
    }

    private final float getEasedTimeFromIndex(int i10, int i11, boolean z10) {
        Easing easing;
        float f;
        IntList intList = this.timestamps;
        if (i10 >= intList._size - 1) {
            f = i11;
        } else {
            int i12 = intList.get(i10);
            int i13 = this.timestamps.get(i10 + 1);
            if (i11 == i12) {
                f = i12;
            } else {
                int i14 = i13 - i12;
                VectorizedKeyframeSpecElementInfo<V> vectorizedKeyframeSpecElementInfo = this.keyframes.get(i12);
                if (vectorizedKeyframeSpecElementInfo == null || (easing = vectorizedKeyframeSpecElementInfo.getEasing()) == null) {
                    easing = this.defaultEasing;
                }
                float f8 = i14;
                float fTransform = easing.transform((i11 - i12) / f8);
                if (z10) {
                    return fTransform;
                }
                f = (f8 * fTransform) + i12;
            }
        }
        return f / 1000;
    }

    private final void init(V v10, V v11, V v12) {
        float[] fArr;
        float[] fArr2;
        boolean z10 = this.arcSpline != null;
        if (this.valueVector == null) {
            this.valueVector = (V) AnimationVectorsKt.newInstance(v10);
            this.velocityVector = (V) AnimationVectorsKt.newInstance(v12);
            int size = this.timestamps.getSize();
            float[] fArr3 = new float[size];
            for (int i10 = 0; i10 < size; i10++) {
                fArr3[i10] = this.timestamps.get(i10) / 1000;
            }
            this.times = fArr3;
            int size2 = this.timestamps.getSize();
            int[] iArr = new int[size2];
            for (int i11 = 0; i11 < size2; i11++) {
                VectorizedKeyframeSpecElementInfo<V> vectorizedKeyframeSpecElementInfo = this.keyframes.get(this.timestamps.get(i11));
                int iM202getArcMode9TMq4 = vectorizedKeyframeSpecElementInfo != null ? vectorizedKeyframeSpecElementInfo.m202getArcMode9TMq4() : this.initialArcMode;
                if (!ArcMode.m139equalsimpl0(iM202getArcMode9TMq4, ArcMode.Companion.m145getArcLinear9TMq4())) {
                    z10 = true;
                }
                iArr[i11] = iM202getArcMode9TMq4;
            }
            this.modes = iArr;
        }
        if (z10) {
            if (this.arcSpline != null) {
                V v13 = this.lastInitialValue;
                if (v13 == null) {
                    s.o("lastInitialValue");
                    throw null;
                }
                if (v13.equals(v10)) {
                    V v14 = this.lastTargetValue;
                    if (v14 == null) {
                        s.o("lastTargetValue");
                        throw null;
                    }
                    if (v14.equals(v11)) {
                        return;
                    }
                }
            }
            this.lastInitialValue = v10;
            this.lastTargetValue = v11;
            int size$animation_core_release = v10.getSize$animation_core_release() + (v10.getSize$animation_core_release() % 2);
            this.posArray = new float[size$animation_core_release];
            this.slopeArray = new float[size$animation_core_release];
            int size3 = this.timestamps.getSize();
            float[][] fArr4 = new float[size3][];
            for (int i12 = 0; i12 < size3; i12++) {
                int i13 = this.timestamps.get(i12);
                if (i13 != 0) {
                    if (i13 != getDurationMillis()) {
                        fArr = new float[size$animation_core_release];
                        VectorizedKeyframeSpecElementInfo<V> vectorizedKeyframeSpecElementInfo2 = this.keyframes.get(i13);
                        s.d(vectorizedKeyframeSpecElementInfo2);
                        AnimationVector vectorValue = vectorizedKeyframeSpecElementInfo2.getVectorValue();
                        for (int i14 = 0; i14 < size$animation_core_release; i14++) {
                            fArr[i14] = vectorValue.get$animation_core_release(i14);
                        }
                    } else if (this.keyframes.contains(i13)) {
                        fArr = new float[size$animation_core_release];
                        VectorizedKeyframeSpecElementInfo<V> vectorizedKeyframeSpecElementInfo3 = this.keyframes.get(i13);
                        s.d(vectorizedKeyframeSpecElementInfo3);
                        AnimationVector vectorValue2 = vectorizedKeyframeSpecElementInfo3.getVectorValue();
                        for (int i15 = 0; i15 < size$animation_core_release; i15++) {
                            fArr[i15] = vectorValue2.get$animation_core_release(i15);
                        }
                    } else {
                        fArr2 = new float[size$animation_core_release];
                        for (int i16 = 0; i16 < size$animation_core_release; i16++) {
                            fArr2[i16] = v11.get$animation_core_release(i16);
                        }
                    }
                    fArr2 = fArr;
                } else if (this.keyframes.contains(i13)) {
                    fArr = new float[size$animation_core_release];
                    VectorizedKeyframeSpecElementInfo<V> vectorizedKeyframeSpecElementInfo4 = this.keyframes.get(i13);
                    s.d(vectorizedKeyframeSpecElementInfo4);
                    AnimationVector vectorValue3 = vectorizedKeyframeSpecElementInfo4.getVectorValue();
                    for (int i17 = 0; i17 < size$animation_core_release; i17++) {
                        fArr[i17] = vectorValue3.get$animation_core_release(i17);
                    }
                    fArr2 = fArr;
                } else {
                    fArr2 = new float[size$animation_core_release];
                    for (int i18 = 0; i18 < size$animation_core_release; i18++) {
                        fArr2[i18] = v10.get$animation_core_release(i18);
                    }
                }
                fArr4[i12] = fArr2;
            }
            int[] iArr2 = this.modes;
            if (iArr2 == null) {
                s.o("modes");
                throw null;
            }
            float[] fArr5 = this.times;
            if (fArr5 == null) {
                s.o("times");
                throw null;
            }
            this.arcSpline = new ArcSpline(iArr2, fArr5, fArr4);
        }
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
        if (this.keyframes.contains(iClampPlayTime)) {
            VectorizedKeyframeSpecElementInfo<V> vectorizedKeyframeSpecElementInfo = this.keyframes.get(iClampPlayTime);
            s.d(vectorizedKeyframeSpecElementInfo);
            return (V) vectorizedKeyframeSpecElementInfo.getVectorValue();
        }
        if (iClampPlayTime >= getDurationMillis()) {
            return v11;
        }
        if (iClampPlayTime <= 0) {
            return v10;
        }
        init(v10, v11, v12);
        int i10 = 0;
        if (this.arcSpline == null) {
            int iFindEntryForTimeMillis = findEntryForTimeMillis(iClampPlayTime);
            float easedTimeFromIndex = getEasedTimeFromIndex(iFindEntryForTimeMillis, iClampPlayTime, true);
            int i11 = this.timestamps.get(iFindEntryForTimeMillis);
            if (this.keyframes.contains(i11)) {
                VectorizedKeyframeSpecElementInfo<V> vectorizedKeyframeSpecElementInfo2 = this.keyframes.get(i11);
                s.d(vectorizedKeyframeSpecElementInfo2);
                v10 = (V) vectorizedKeyframeSpecElementInfo2.getVectorValue();
            }
            int i12 = this.timestamps.get(iFindEntryForTimeMillis + 1);
            if (this.keyframes.contains(i12)) {
                VectorizedKeyframeSpecElementInfo<V> vectorizedKeyframeSpecElementInfo3 = this.keyframes.get(i12);
                s.d(vectorizedKeyframeSpecElementInfo3);
                v11 = (V) vectorizedKeyframeSpecElementInfo3.getVectorValue();
            }
            V v13 = this.valueVector;
            if (v13 == null) {
                s.o("valueVector");
                throw null;
            }
            int size$animation_core_release = v13.getSize$animation_core_release();
            while (i10 < size$animation_core_release) {
                V v14 = this.valueVector;
                if (v14 == null) {
                    s.o("valueVector");
                    throw null;
                }
                v14.set$animation_core_release(i10, VectorConvertersKt.lerp(v10.get$animation_core_release(i10), v11.get$animation_core_release(i10), easedTimeFromIndex));
                i10++;
            }
            V v15 = this.valueVector;
            if (v15 != null) {
                return v15;
            }
            s.o("valueVector");
            throw null;
        }
        float easedTime = getEasedTime(iClampPlayTime);
        ArcSpline arcSpline = this.arcSpline;
        if (arcSpline == null) {
            s.o("arcSpline");
            throw null;
        }
        float[] fArr = this.posArray;
        if (fArr == null) {
            s.o("posArray");
            throw null;
        }
        arcSpline.getPos(easedTime, fArr);
        float[] fArr2 = this.posArray;
        if (fArr2 == null) {
            s.o("posArray");
            throw null;
        }
        int length = fArr2.length;
        while (i10 < length) {
            V v16 = this.valueVector;
            if (v16 == null) {
                s.o("valueVector");
                throw null;
            }
            float[] fArr3 = this.posArray;
            if (fArr3 == null) {
                s.o("posArray");
                throw null;
            }
            v16.set$animation_core_release(i10, fArr3[i10]);
            i10++;
        }
        V v17 = this.valueVector;
        if (v17 != null) {
            return v17;
        }
        s.o("valueVector");
        throw null;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public V getVelocityFromNanos(long j10, V v10, V v11, V v12) {
        long jClampPlayTime = VectorizedAnimationSpecKt.clampPlayTime(this, j10 / 1000000);
        if (jClampPlayTime < 0) {
            return v12;
        }
        init(v10, v11, v12);
        int i10 = 0;
        if (this.arcSpline == null) {
            AnimationVector valueFromMillis = VectorizedAnimationSpecKt.getValueFromMillis(this, jClampPlayTime - 1, v10, v11, v12);
            AnimationVector valueFromMillis2 = VectorizedAnimationSpecKt.getValueFromMillis(this, jClampPlayTime, v10, v11, v12);
            int size$animation_core_release = valueFromMillis.getSize$animation_core_release();
            while (i10 < size$animation_core_release) {
                V v13 = this.velocityVector;
                if (v13 == null) {
                    s.o("velocityVector");
                    throw null;
                }
                v13.set$animation_core_release(i10, (valueFromMillis.get$animation_core_release(i10) - valueFromMillis2.get$animation_core_release(i10)) * 1000.0f);
                i10++;
            }
            V v14 = this.velocityVector;
            if (v14 != null) {
                return v14;
            }
            s.o("velocityVector");
            throw null;
        }
        float easedTime = getEasedTime((int) jClampPlayTime);
        ArcSpline arcSpline = this.arcSpline;
        if (arcSpline == null) {
            s.o("arcSpline");
            throw null;
        }
        float[] fArr = this.slopeArray;
        if (fArr == null) {
            s.o("slopeArray");
            throw null;
        }
        arcSpline.getSlope(easedTime, fArr);
        float[] fArr2 = this.slopeArray;
        if (fArr2 == null) {
            s.o("slopeArray");
            throw null;
        }
        int length = fArr2.length;
        while (i10 < length) {
            V v15 = this.velocityVector;
            if (v15 == null) {
                s.o("velocityVector");
                throw null;
            }
            float[] fArr3 = this.slopeArray;
            if (fArr3 == null) {
                s.o("slopeArray");
                throw null;
            }
            v15.set$animation_core_release(i10, fArr3[i10]);
            i10++;
        }
        V v16 = this.velocityVector;
        if (v16 != null) {
            return v16;
        }
        s.o("velocityVector");
        throw null;
    }

    private VectorizedKeyframesSpec(IntList intList, IntObjectMap<VectorizedKeyframeSpecElementInfo<V>> intObjectMap, int i10, int i11, Easing easing, int i12) {
        this.timestamps = intList;
        this.keyframes = intObjectMap;
        this.durationMillis = i10;
        this.delayMillis = i11;
        this.defaultEasing = easing;
        this.initialArcMode = i12;
    }

    public /* synthetic */ VectorizedKeyframesSpec(Map map, int i10, int i11, int i12, k kVar) {
        this(map, i10, (i12 & 4) != 0 ? 0 : i11);
    }

    public VectorizedKeyframesSpec(Map<Integer, ? extends q> map, int i10, int i11) {
        MutableIntList mutableIntList = new MutableIntList(map.size() + 2);
        Iterator<Map.Entry<Integer, ? extends q>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            mutableIntList.add(it.next().getKey().intValue());
        }
        if (!map.containsKey(0)) {
            mutableIntList.add(0, 0);
        }
        if (!map.containsKey(Integer.valueOf(i10))) {
            mutableIntList.add(i10);
        }
        mutableIntList.sort();
        MutableIntObjectMap mutableIntObjectMap = new MutableIntObjectMap(0, 1, null);
        for (Map.Entry<Integer, ? extends q> entry : map.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            q value = entry.getValue();
            mutableIntObjectMap.set(iIntValue, new VectorizedKeyframeSpecElementInfo((AnimationVector) value.f1832j, (Easing) value.k, ArcMode.Companion.m145getArcLinear9TMq4(), null));
        }
        this(mutableIntList, mutableIntObjectMap, i10, i11, EasingKt.getLinearEasing(), ArcMode.Companion.m145getArcLinear9TMq4(), null);
    }
}

package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
import androidx.compose.runtime.internal.StabilityInferred;
import e9.w0;
import java.util.Iterator;
import kotlin.jvm.internal.s;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class VectorizedFloatAnimationSpec<V extends AnimationVector> implements VectorizedFiniteAnimationSpec<V> {
    public static final int $stable = 8;
    private final Animations anims;
    private V endVelocityVector;
    private V valueVector;
    private V velocityVector;

    public VectorizedFloatAnimationSpec(Animations animations) {
        this.anims = animations;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public long getDurationNanos(V v10, V v11, V v12) {
        Iterator it = h.h(0, v10.getSize$animation_core_release()).iterator();
        long jMax = 0;
        while (it.hasNext()) {
            int iNextInt = ((w0) it).nextInt();
            jMax = Math.max(jMax, this.anims.get(iNextInt).getDurationNanos(v10.get$animation_core_release(iNextInt), v11.get$animation_core_release(iNextInt), v12.get$animation_core_release(iNextInt)));
        }
        return jMax;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public V getEndVelocity(V v10, V v11, V v12) {
        if (this.endVelocityVector == null) {
            this.endVelocityVector = (V) AnimationVectorsKt.newInstance(v12);
        }
        V v13 = this.endVelocityVector;
        if (v13 == null) {
            s.o("endVelocityVector");
            throw null;
        }
        int size$animation_core_release = v13.getSize$animation_core_release();
        for (int i10 = 0; i10 < size$animation_core_release; i10++) {
            V v14 = this.endVelocityVector;
            if (v14 == null) {
                s.o("endVelocityVector");
                throw null;
            }
            v14.set$animation_core_release(i10, this.anims.get(i10).getEndVelocity(v10.get$animation_core_release(i10), v11.get$animation_core_release(i10), v12.get$animation_core_release(i10)));
        }
        V v15 = this.endVelocityVector;
        if (v15 != null) {
            return v15;
        }
        s.o("endVelocityVector");
        throw null;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public V getValueFromNanos(long j10, V v10, V v11, V v12) {
        if (this.valueVector == null) {
            this.valueVector = (V) AnimationVectorsKt.newInstance(v10);
        }
        V v13 = this.valueVector;
        if (v13 == null) {
            s.o("valueVector");
            throw null;
        }
        int size$animation_core_release = v13.getSize$animation_core_release();
        for (int i10 = 0; i10 < size$animation_core_release; i10++) {
            V v14 = this.valueVector;
            if (v14 == null) {
                s.o("valueVector");
                throw null;
            }
            v14.set$animation_core_release(i10, this.anims.get(i10).getValueFromNanos(j10, v10.get$animation_core_release(i10), v11.get$animation_core_release(i10), v12.get$animation_core_release(i10)));
        }
        V v15 = this.valueVector;
        if (v15 != null) {
            return v15;
        }
        s.o("valueVector");
        throw null;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public V getVelocityFromNanos(long j10, V v10, V v11, V v12) {
        if (this.velocityVector == null) {
            this.velocityVector = (V) AnimationVectorsKt.newInstance(v12);
        }
        V v13 = this.velocityVector;
        if (v13 == null) {
            s.o("velocityVector");
            throw null;
        }
        int size$animation_core_release = v13.getSize$animation_core_release();
        for (int i10 = 0; i10 < size$animation_core_release; i10++) {
            V v14 = this.velocityVector;
            if (v14 == null) {
                s.o("velocityVector");
                throw null;
            }
            v14.set$animation_core_release(i10, this.anims.get(i10).getVelocityFromNanos(j10, v10.get$animation_core_release(i10), v11.get$animation_core_release(i10), v12.get$animation_core_release(i10)));
        }
        V v15 = this.velocityVector;
        if (v15 != null) {
            return v15;
        }
        s.o("velocityVector");
        throw null;
    }

    public VectorizedFloatAnimationSpec(final FloatAnimationSpec floatAnimationSpec) {
        this(new Animations() { // from class: androidx.compose.animation.core.VectorizedFloatAnimationSpec.1
            @Override // androidx.compose.animation.core.Animations
            public FloatAnimationSpec get(int i10) {
                return floatAnimationSpec;
            }
        });
    }
}

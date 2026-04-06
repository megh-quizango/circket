package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.animation.core.VectorizedAnimationSpec;
import androidx.compose.runtime.internal.StabilityInferred;
import d9.r0;
import k9.c;
import k9.e;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class UpdatableAnimationState {

    @Deprecated
    public static final float VisibilityThreshold = 0.01f;
    private boolean isRunning;
    private long lastFrameTime = Long.MIN_VALUE;
    private AnimationVector1D lastVelocity = ZeroVector;
    private float value;
    private final VectorizedAnimationSpec<AnimationVector1D> vectorizedSpec;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final AnimationVector1D ZeroVector = new AnimationVector1D(0.0f);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        public final AnimationVector1D getZeroVector() {
            return UpdatableAnimationState.ZeroVector;
        }

        public final boolean isZeroish(float f) {
            return Math.abs(f) < 0.01f;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.foundation.gestures.UpdatableAnimationState", f = "UpdatableAnimationState.kt", l = {101, 147}, m = "animateToZero")
    public static final class AnonymousClass1 extends c {
        float F$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(i9.e<? super AnonymousClass1> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UpdatableAnimationState.this.animateToZero(null, null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass4 extends t implements s9.c {
        final /* synthetic */ s9.c $beforeFrame;
        final /* synthetic */ float $durationScale;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(float f, s9.c cVar) {
            super(1);
            this.$durationScale = f;
            this.$beforeFrame = cVar;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Number) obj).longValue());
            return r0.f1833a;
        }

        public final void invoke(long j10) {
            if (UpdatableAnimationState.this.lastFrameTime == Long.MIN_VALUE) {
                UpdatableAnimationState.this.lastFrameTime = j10;
            }
            AnimationVector1D animationVector1D = new AnimationVector1D(UpdatableAnimationState.this.getValue());
            long durationNanos = this.$durationScale == 0.0f ? UpdatableAnimationState.this.vectorizedSpec.getDurationNanos(new AnimationVector1D(UpdatableAnimationState.this.getValue()), UpdatableAnimationState.Companion.getZeroVector(), UpdatableAnimationState.this.lastVelocity) : u9.c.c((j10 - UpdatableAnimationState.this.lastFrameTime) / this.$durationScale);
            float value = ((AnimationVector1D) UpdatableAnimationState.this.vectorizedSpec.getValueFromNanos(durationNanos, animationVector1D, UpdatableAnimationState.Companion.getZeroVector(), UpdatableAnimationState.this.lastVelocity)).getValue();
            UpdatableAnimationState updatableAnimationState = UpdatableAnimationState.this;
            updatableAnimationState.lastVelocity = (AnimationVector1D) updatableAnimationState.vectorizedSpec.getVelocityFromNanos(durationNanos, animationVector1D, UpdatableAnimationState.Companion.getZeroVector(), UpdatableAnimationState.this.lastVelocity);
            UpdatableAnimationState.this.lastFrameTime = j10;
            float value2 = UpdatableAnimationState.this.getValue() - value;
            UpdatableAnimationState.this.setValue(value);
            this.$beforeFrame.invoke(Float.valueOf(value2));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass5 extends t implements s9.c {
        final /* synthetic */ s9.c $beforeFrame;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(s9.c cVar) {
            super(1);
            this.$beforeFrame = cVar;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Number) obj).longValue());
            return r0.f1833a;
        }

        public final void invoke(long j10) {
            float value = UpdatableAnimationState.this.getValue();
            UpdatableAnimationState.this.setValue(0.0f);
            this.$beforeFrame.invoke(Float.valueOf(value));
        }
    }

    public UpdatableAnimationState(AnimationSpec<Float> animationSpec) {
        this.vectorizedSpec = animationSpec.vectorize(VectorConvertersKt.getVectorConverter(l.f2479a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00cc, code lost:
    
        if (androidx.compose.runtime.MonotonicFrameClockKt.withFrameNanos(r0, r2) == r1) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080 A[Catch: all -> 0x00ac, PHI: r0 r2 r12 r13 r14
  0x0080: PHI (r0v9 ??) = (r0v3 ??), (r0v15 ??) binds: [B:30:0x0079, B:38:0x00a5] A[DONT_GENERATE, DONT_INLINE]
  0x0080: PHI (r2v4 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1) = 
  (r2v2 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1)
  (r2v5 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1)
 binds: [B:30:0x0079, B:38:0x00a5] A[DONT_GENERATE, DONT_INLINE]
  0x0080: PHI (r12v7 float) = (r12v4 float), (r12v8 float) binds: [B:30:0x0079, B:38:0x00a5] A[DONT_GENERATE, DONT_INLINE]
  0x0080: PHI (r13v7 s9.c) = (r13v4 s9.c), (r13v8 s9.c) binds: [B:30:0x0079, B:38:0x00a5] A[DONT_GENERATE, DONT_INLINE]
  0x0080: PHI (r14v15 androidx.compose.foundation.gestures.UpdatableAnimationState) = 
  (r14v9 androidx.compose.foundation.gestures.UpdatableAnimationState)
  (r14v16 androidx.compose.foundation.gestures.UpdatableAnimationState)
 binds: [B:30:0x0079, B:38:0x00a5] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #2 {all -> 0x00ac, blocks: (B:36:0x00a0, B:31:0x0080, B:33:0x008a), top: B:59:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008a A[Catch: all -> 0x00ac, TryCatch #2 {all -> 0x00ac, blocks: (B:36:0x00a0, B:31:0x0080, B:33:0x008a), top: B:59:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a7 A[PHI: r0 r2 r13 r14
  0x00a7: PHI (r0v4 ??) = (r0v16 ??), (r0v17 ??) binds: [B:32:0x0088, B:38:0x00a5] A[DONT_GENERATE, DONT_INLINE]
  0x00a7: PHI (r2v3 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1) = 
  (r2v4 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1)
  (r2v5 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1)
 binds: [B:32:0x0088, B:38:0x00a5] A[DONT_GENERATE, DONT_INLINE]
  0x00a7: PHI (r13v5 s9.c) = (r13v7 s9.c), (r13v8 s9.c) binds: [B:32:0x0088, B:38:0x00a5] A[DONT_GENERATE, DONT_INLINE]
  0x00a7: PHI (r14v11 androidx.compose.foundation.gestures.UpdatableAnimationState) = 
  (r14v15 androidx.compose.foundation.gestures.UpdatableAnimationState)
  (r14v16 androidx.compose.foundation.gestures.UpdatableAnimationState)
 binds: [B:32:0x0088, B:38:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v10, types: [s9.a] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v12, types: [s9.a] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v0, types: [s9.a] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10, types: [androidx.compose.foundation.gestures.UpdatableAnimationState] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v2, types: [androidx.compose.foundation.gestures.UpdatableAnimationState] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x009d -> B:59:0x00a0). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object animateToZero(s9.c r12, s9.a r13, i9.e<? super d9.r0> r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.UpdatableAnimationState.animateToZero(s9.c, s9.a, i9.e):java.lang.Object");
    }

    public final float getValue() {
        return this.value;
    }

    public final void setValue(float f) {
        this.value = f;
    }
}

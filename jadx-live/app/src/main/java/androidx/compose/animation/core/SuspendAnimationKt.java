package androidx.compose.animation.core;

import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.ui.MotionDurationScale;
import d9.r0;
import i9.j;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.c;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SuspendAnimationKt {

    /* JADX INFO: renamed from: androidx.compose.animation.core.SuspendAnimationKt$animate$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass3 extends t implements c {
        final /* synthetic */ e $block;
        final /* synthetic */ TwoWayConverter<T, V> $typeConverter;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(e eVar, TwoWayConverter<T, V> twoWayConverter) {
            super(1);
            this.$block = eVar;
            this.$typeConverter = twoWayConverter;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AnimationScope) obj);
            return r0.f1833a;
        }

        public final void invoke(AnimationScope<T, V> animationScope) {
            this.$block.invoke(animationScope.getValue(), this.$typeConverter.getConvertFromVector().invoke(animationScope.getVelocityVector()));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.SuspendAnimationKt$animate$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @k9.e(c = "androidx.compose.animation.core.SuspendAnimationKt", f = "SuspendAnimation.kt", l = {239, 278}, m = "animate")
    public static final class AnonymousClass4<T, V extends AnimationVector> extends k9.c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass4(i9.e<? super AnonymousClass4> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SuspendAnimationKt.animate(null, null, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.SuspendAnimationKt$animate$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass5 extends t implements c {
        public static final AnonymousClass5 INSTANCE = new AnonymousClass5();

        public AnonymousClass5() {
            super(1);
        }

        public final void invoke(AnimationScope animationScope) {
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AnimationScope) obj);
            return r0.f1833a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.SuspendAnimationKt$animate$6, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass6 extends t implements c {
        final /* synthetic */ Animation<T, V> $animation;
        final /* synthetic */ c $block;
        final /* synthetic */ float $durationScale;
        final /* synthetic */ T $initialValue;

        /* JADX INFO: Incorrect field signature: TV; */
        final /* synthetic */ AnimationVector $initialVelocityVector;
        final /* synthetic */ l0 $lateInitScope;
        final /* synthetic */ AnimationState<T, V> $this_animate;

        /* JADX INFO: renamed from: androidx.compose.animation.core.SuspendAnimationKt$animate$6$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class AnonymousClass1 extends t implements s9.a {
            final /* synthetic */ AnimationState<T, V> $this_animate;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AnimationState<T, V> animationState) {
                super(0);
                this.$this_animate = animationState;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m185invoke() {
                this.$this_animate.setRunning$animation_core_release(false);
            }

            @Override // s9.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m185invoke();
                return r0.f1833a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Incorrect types in method signature: (Lkotlin/jvm/internal/l0;TT;Landroidx/compose/animation/core/Animation<TT;TV;>;TV;Landroidx/compose/animation/core/AnimationState<TT;TV;>;FLs9/c;)V */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass6(l0 l0Var, Object obj, Animation animation, AnimationVector animationVector, AnimationState animationState, float f, c cVar) {
            super(1);
            this.$lateInitScope = l0Var;
            this.$initialValue = obj;
            this.$animation = animation;
            this.$initialVelocityVector = animationVector;
            this.$this_animate = animationState;
            this.$durationScale = f;
            this.$block = cVar;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Number) obj).longValue());
            return r0.f1833a;
        }

        public final void invoke(long j10) {
            l0 l0Var = this.$lateInitScope;
            AnimationScope animationScope = new AnimationScope(this.$initialValue, this.$animation.getTypeConverter(), this.$initialVelocityVector, j10, this.$animation.getTargetValue(), j10, true, new AnonymousClass1(this.$this_animate));
            SuspendAnimationKt.doAnimationFrameWithScale(animationScope, j10, this.$durationScale, this.$animation, this.$this_animate, this.$block);
            l0Var.f2480j = animationScope;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.SuspendAnimationKt$animate$7, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass7 extends t implements s9.a {
        final /* synthetic */ AnimationState<T, V> $this_animate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(AnimationState<T, V> animationState) {
            super(0);
            this.$this_animate = animationState;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m186invoke() {
            this.$this_animate.setRunning$animation_core_release(false);
        }

        @Override // s9.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m186invoke();
            return r0.f1833a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.SuspendAnimationKt$animate$9, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass9 extends t implements c {
        final /* synthetic */ Animation<T, V> $animation;
        final /* synthetic */ c $block;
        final /* synthetic */ float $durationScale;
        final /* synthetic */ l0 $lateInitScope;
        final /* synthetic */ AnimationState<T, V> $this_animate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass9(l0 l0Var, float f, Animation<T, V> animation, AnimationState<T, V> animationState, c cVar) {
            super(1);
            this.$lateInitScope = l0Var;
            this.$durationScale = f;
            this.$animation = animation;
            this.$this_animate = animationState;
            this.$block = cVar;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Number) obj).longValue());
            return r0.f1833a;
        }

        public final void invoke(long j10) {
            Object obj = this.$lateInitScope.f2480j;
            s.d(obj);
            SuspendAnimationKt.doAnimationFrameWithScale((AnimationScope) obj, j10, this.$durationScale, this.$animation, this.$this_animate, this.$block);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.SuspendAnimationKt$animateDecay$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass2 extends t implements c {
        final /* synthetic */ e $block;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(e eVar) {
            super(1);
            this.$block = eVar;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AnimationScope<Float, AnimationVector1D>) obj);
            return r0.f1833a;
        }

        public final void invoke(AnimationScope<Float, AnimationVector1D> animationScope) {
            this.$block.invoke(animationScope.getValue(), Float.valueOf(((AnimationVector1D) animationScope.getVelocityVector()).getValue()));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.SuspendAnimationKt$animateDecay$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C02844 extends t implements c {
        public static final C02844 INSTANCE = new C02844();

        public C02844() {
            super(1);
        }

        public final void invoke(AnimationScope animationScope) {
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AnimationScope) obj);
            return r0.f1833a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.SuspendAnimationKt$animateTo$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C02852 extends t implements c {
        public static final C02852 INSTANCE = new C02852();

        public C02852() {
            super(1);
        }

        public final void invoke(AnimationScope animationScope) {
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AnimationScope) obj);
            return r0.f1833a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.SuspendAnimationKt$callWithFrameNanos$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C02862 extends t implements c {
        final /* synthetic */ c $onFrame;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02862(c cVar) {
            super(1);
            this.$onFrame = cVar;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).longValue());
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [R, java.lang.Object] */
        public final R invoke(long j10) {
            return this.$onFrame.invoke(Long.valueOf(j10));
        }
    }

    public static final Object animate(float f, float f8, float f10, AnimationSpec<Float> animationSpec, e eVar, i9.e<? super r0> eVar2) {
        Object objAnimate = animate(VectorConvertersKt.getVectorConverter(l.f2479a), new Float(f), new Float(f8), new Float(f10), animationSpec, eVar, eVar2);
        return objAnimate == j9.a.f2417j ? objAnimate : r0.f1833a;
    }

    public static /* synthetic */ Object animate$default(float f, float f8, float f10, AnimationSpec animationSpec, e eVar, i9.e eVar2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 8) != 0) {
            animationSpec = AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null);
        }
        return animate(f, f8, f10, animationSpec, eVar, eVar2);
    }

    public static final Object animateDecay(float f, float f8, FloatDecayAnimationSpec floatDecayAnimationSpec, e eVar, i9.e<? super r0> eVar2) {
        Object objAnimate$default = animate$default(AnimationStateKt.AnimationState$default(f, f8, 0L, 0L, false, 28, null), AnimationKt.DecayAnimation(floatDecayAnimationSpec, f, f8), 0L, new AnonymousClass2(eVar), eVar2, 2, null);
        return objAnimate$default == j9.a.f2417j ? objAnimate$default : r0.f1833a;
    }

    public static /* synthetic */ Object animateDecay$default(AnimationState animationState, DecayAnimationSpec decayAnimationSpec, boolean z10, c cVar, i9.e eVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            cVar = C02844.INSTANCE;
        }
        return animateDecay(animationState, decayAnimationSpec, z10, cVar, (i9.e<? super r0>) eVar);
    }

    public static final <T, V extends AnimationVector> Object animateTo(AnimationState<T, V> animationState, T t2, AnimationSpec<T> animationSpec, boolean z10, c cVar, i9.e<? super r0> eVar) {
        Object objAnimate = animate(animationState, new TargetBasedAnimation(animationSpec, animationState.getTypeConverter(), animationState.getValue(), t2, animationState.getVelocityVector()), z10 ? animationState.getLastFrameTimeNanos() : Long.MIN_VALUE, cVar, eVar);
        return objAnimate == j9.a.f2417j ? objAnimate : r0.f1833a;
    }

    public static /* synthetic */ Object animateTo$default(AnimationState animationState, Object obj, AnimationSpec animationSpec, boolean z10, c cVar, i9.e eVar, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            animationSpec = AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null);
        }
        AnimationSpec animationSpec2 = animationSpec;
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i10 & 8) != 0) {
            cVar = C02852.INSTANCE;
        }
        return animateTo(animationState, obj, animationSpec2, z11, cVar, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <R, T, V extends AnimationVector> Object callWithFrameNanos(Animation<T, V> animation, c cVar, i9.e<? super R> eVar) {
        return animation.isInfinite() ? InfiniteAnimationPolicyKt.withInfiniteAnimationFrameNanos(cVar, eVar) : MonotonicFrameClockKt.withFrameNanos(new C02862(cVar), eVar);
    }

    private static final <T, V extends AnimationVector> void doAnimationFrame(AnimationScope<T, V> animationScope, long j10, long j11, Animation<T, V> animation, AnimationState<T, V> animationState, c cVar) {
        animationScope.setLastFrameTimeNanos$animation_core_release(j10);
        animationScope.setValue$animation_core_release(animation.getValueFromNanos(j11));
        animationScope.setVelocityVector$animation_core_release(animation.getVelocityVectorFromNanos(j11));
        if (animation.isFinishedFromNanos(j11)) {
            animationScope.setFinishedTimeNanos$animation_core_release(animationScope.getLastFrameTimeNanos());
            animationScope.setRunning$animation_core_release(false);
        }
        updateState(animationScope, animationState);
        cVar.invoke(animationScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T, V extends AnimationVector> void doAnimationFrameWithScale(AnimationScope<T, V> animationScope, long j10, float f, Animation<T, V> animation, AnimationState<T, V> animationState, c cVar) {
        doAnimationFrame(animationScope, j10, f == 0.0f ? animation.getDurationNanos() : (long) ((j10 - animationScope.getStartTimeNanos()) / f), animation, animationState, cVar);
    }

    public static final float getDurationScale(j jVar) {
        MotionDurationScale motionDurationScale = (MotionDurationScale) jVar.get(MotionDurationScale.Key);
        float scaleFactor = motionDurationScale != null ? motionDurationScale.getScaleFactor() : 1.0f;
        if (!(scaleFactor >= 0.0f)) {
            PreconditionsKt.throwIllegalStateException("negative scale factor");
        }
        return scaleFactor;
    }

    public static final <T, V extends AnimationVector> void updateState(AnimationScope<T, V> animationScope, AnimationState<T, V> animationState) {
        animationState.setValue$animation_core_release(animationScope.getValue());
        AnimationVectorsKt.copyFrom(animationState.getVelocityVector(), animationScope.getVelocityVector());
        animationState.setFinishedTimeNanos$animation_core_release(animationScope.getFinishedTimeNanos());
        animationState.setLastFrameTimeNanos$animation_core_release(animationScope.getLastFrameTimeNanos());
        animationState.setRunning$animation_core_release(animationScope.isRunning());
    }

    public static /* synthetic */ Object animate$default(TwoWayConverter twoWayConverter, Object obj, Object obj2, Object obj3, AnimationSpec animationSpec, e eVar, i9.e eVar2, int i10, Object obj4) {
        if ((i10 & 8) != 0) {
            obj3 = null;
        }
        if ((i10 & 16) != 0) {
            animationSpec = AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null);
        }
        return animate(twoWayConverter, obj, obj2, obj3, animationSpec, eVar, eVar2);
    }

    public static final <T, V extends AnimationVector> Object animateDecay(AnimationState<T, V> animationState, DecayAnimationSpec<T> decayAnimationSpec, boolean z10, c cVar, i9.e<? super r0> eVar) {
        Object objAnimate = animate(animationState, new DecayAnimation((DecayAnimationSpec) decayAnimationSpec, (TwoWayConverter<T, AnimationVector>) animationState.getTypeConverter(), (Object) animationState.getValue(), animationState.getVelocityVector()), z10 ? animationState.getLastFrameTimeNanos() : Long.MIN_VALUE, cVar, eVar);
        return objAnimate == j9.a.f2417j ? objAnimate : r0.f1833a;
    }

    public static /* synthetic */ Object animate$default(AnimationState animationState, Animation animation, long j10, c cVar, i9.e eVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = Long.MIN_VALUE;
        }
        long j11 = j10;
        if ((i10 & 4) != 0) {
            cVar = AnonymousClass5.INSTANCE;
        }
        return animate(animationState, animation, j11, cVar, eVar);
    }

    public static final <T, V extends AnimationVector> Object animate(TwoWayConverter<T, V> twoWayConverter, T t2, T t10, T t11, AnimationSpec<T> animationSpec, e eVar, i9.e<? super r0> eVar2) {
        AnimationVector animationVectorNewInstance;
        if (t11 == null || (animationVectorNewInstance = (AnimationVector) twoWayConverter.getConvertToVector().invoke(t11)) == null) {
            animationVectorNewInstance = AnimationVectorsKt.newInstance((AnimationVector) twoWayConverter.getConvertToVector().invoke(t2));
        }
        AnimationVector animationVector = animationVectorNewInstance;
        Object objAnimate$default = animate$default(new AnimationState(twoWayConverter, t2, animationVector, 0L, 0L, false, 56, null), new TargetBasedAnimation(animationSpec, twoWayConverter, t2, t10, animationVector), 0L, new AnonymousClass3(eVar, twoWayConverter), eVar2, 2, null);
        return objAnimate$default == j9.a.f2417j ? objAnimate$default : r0.f1833a;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T, V extends androidx.compose.animation.core.AnimationVector> java.lang.Object animate(androidx.compose.animation.core.AnimationState<T, V> r23, androidx.compose.animation.core.Animation<T, V> r24, long r25, s9.c r27, i9.e<? super d9.r0> r28) {
        /*
            Method dump skipped, instruction units count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.SuspendAnimationKt.animate(androidx.compose.animation.core.AnimationState, androidx.compose.animation.core.Animation, long, s9.c, i9.e):java.lang.Object");
    }
}

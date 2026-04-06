package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.MotionDurationScale;
import com.bumptech.glide.d;
import d9.r0;
import ea.c0;
import ea.f0;
import j9.a;
import java.util.concurrent.CancellationException;
import k9.e;
import k9.j;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class DefaultFlingBehavior implements FlingBehavior {
    public static final int $stable = 0;
    private DecayAnimationSpec<Float> flingDecay;
    private int lastAnimationCycleCount;
    private final MotionDurationScale motionDurationScale;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2", f = "Scrollable.kt", l = {893}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends j implements s9.e {
        final /* synthetic */ float $initialVelocity;
        final /* synthetic */ ScrollScope $this_performFling;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ DefaultFlingBehavior this$0;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class AnonymousClass1 extends t implements c {
            final /* synthetic */ i0 $lastValue;
            final /* synthetic */ ScrollScope $this_performFling;
            final /* synthetic */ i0 $velocityLeft;
            final /* synthetic */ DefaultFlingBehavior this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(i0 i0Var, ScrollScope scrollScope, i0 i0Var2, DefaultFlingBehavior defaultFlingBehavior) {
                super(1);
                this.$lastValue = i0Var;
                this.$this_performFling = scrollScope;
                this.$velocityLeft = i0Var2;
                this.this$0 = defaultFlingBehavior;
            }

            @Override // s9.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AnimationScope<Float, AnimationVector1D>) obj);
                return r0.f1833a;
            }

            public final void invoke(AnimationScope<Float, AnimationVector1D> animationScope) {
                float fFloatValue = animationScope.getValue().floatValue() - this.$lastValue.f2475j;
                float fScrollBy = this.$this_performFling.scrollBy(fFloatValue);
                this.$lastValue.f2475j = animationScope.getValue().floatValue();
                this.$velocityLeft.f2475j = animationScope.getVelocity().floatValue();
                if (Math.abs(fFloatValue - fScrollBy) > 0.5f) {
                    animationScope.cancelAnimation();
                }
                DefaultFlingBehavior defaultFlingBehavior = this.this$0;
                defaultFlingBehavior.setLastAnimationCycleCount(defaultFlingBehavior.getLastAnimationCycleCount() + 1);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(float f, DefaultFlingBehavior defaultFlingBehavior, ScrollScope scrollScope, i9.e<? super AnonymousClass2> eVar) {
            super(2, eVar);
            this.$initialVelocity = f;
            this.this$0 = defaultFlingBehavior;
            this.$this_performFling = scrollScope;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return new AnonymousClass2(this.$initialVelocity, this.this$0, this.$this_performFling, eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super Float> eVar) {
            return ((AnonymousClass2) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            float f;
            AnimationState animationState;
            i0 i0Var;
            DecayAnimationSpec<Float> flingDecay;
            AnonymousClass1 anonymousClass1;
            a aVar = a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                if (Math.abs(this.$initialVelocity) > 1.0f) {
                    i0 i0Var2 = new i0();
                    i0Var2.f2475j = this.$initialVelocity;
                    i0 i0Var3 = new i0();
                    AnimationState animationStateAnimationState$default = AnimationStateKt.AnimationState$default(0.0f, this.$initialVelocity, 0L, 0L, false, 28, null);
                    try {
                        flingDecay = this.this$0.getFlingDecay();
                        anonymousClass1 = new AnonymousClass1(i0Var3, this.$this_performFling, i0Var2, this.this$0);
                        this.L$0 = i0Var2;
                        this.L$1 = animationStateAnimationState$default;
                        this.label = 1;
                        animationState = animationStateAnimationState$default;
                        try {
                        } catch (CancellationException unused) {
                            i0Var = i0Var2;
                            i0Var.f2475j = ((Number) animationState.getVelocity()).floatValue();
                        }
                    } catch (CancellationException unused2) {
                        animationState = animationStateAnimationState$default;
                    }
                    if (SuspendAnimationKt.animateDecay$default(animationState, flingDecay, false, anonymousClass1, this, 2, null) == aVar) {
                        return aVar;
                    }
                    i0Var = i0Var2;
                    f = i0Var.f2475j;
                } else {
                    f = this.$initialVelocity;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                animationState = (AnimationState) this.L$1;
                i0Var = (i0) this.L$0;
                try {
                    d.p0(obj);
                } catch (CancellationException unused3) {
                    i0Var.f2475j = ((Number) animationState.getVelocity()).floatValue();
                }
                f = i0Var.f2475j;
            }
            return new Float(f);
        }
    }

    public DefaultFlingBehavior(DecayAnimationSpec<Float> decayAnimationSpec, MotionDurationScale motionDurationScale) {
        this.flingDecay = decayAnimationSpec;
        this.motionDurationScale = motionDurationScale;
    }

    public final DecayAnimationSpec<Float> getFlingDecay() {
        return this.flingDecay;
    }

    public final int getLastAnimationCycleCount() {
        return this.lastAnimationCycleCount;
    }

    @Override // androidx.compose.foundation.gestures.FlingBehavior
    public Object performFling(ScrollScope scrollScope, float f, i9.e<? super Float> eVar) {
        this.lastAnimationCycleCount = 0;
        return f0.j0(this.motionDurationScale, new AnonymousClass2(f, this, scrollScope, null), eVar);
    }

    public final void setFlingDecay(DecayAnimationSpec<Float> decayAnimationSpec) {
        this.flingDecay = decayAnimationSpec;
    }

    public final void setLastAnimationCycleCount(int i10) {
        this.lastAnimationCycleCount = i10;
    }

    public /* synthetic */ DefaultFlingBehavior(DecayAnimationSpec decayAnimationSpec, MotionDurationScale motionDurationScale, int i10, k kVar) {
        this(decayAnimationSpec, (i10 & 2) != 0 ? ScrollableKt.getDefaultScrollMotionDurationScale() : motionDurationScale);
    }
}

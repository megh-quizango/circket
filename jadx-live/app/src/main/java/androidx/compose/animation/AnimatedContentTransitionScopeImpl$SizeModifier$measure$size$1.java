package androidx.compose.animation;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.State;
import androidx.compose.ui.unit.IntSize;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AnimatedContentTransitionScopeImpl$SizeModifier$measure$size$1 extends t implements c {
    final /* synthetic */ AnimatedContentTransitionScopeImpl<S> this$0;
    final /* synthetic */ AnimatedContentTransitionScopeImpl<S>.SizeModifier this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedContentTransitionScopeImpl$SizeModifier$measure$size$1(AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl, AnimatedContentTransitionScopeImpl<S>.SizeModifier sizeModifier) {
        super(1);
        this.this$0 = animatedContentTransitionScopeImpl;
        this.this$1 = sizeModifier;
    }

    @Override // s9.c
    public final FiniteAnimationSpec<IntSize> invoke(Transition.Segment<S> segment) {
        FiniteAnimationSpec<IntSize> finiteAnimationSpecMo115createAnimationSpecTemP2vQ;
        State state = (State) this.this$0.getTargetSizeMap$animation_release().get(segment.getInitialState());
        long jM7014unboximpl = state != null ? ((IntSize) state.getValue()).m7014unboximpl() : IntSize.Companion.m7015getZeroYbymL2g();
        State state2 = (State) this.this$0.getTargetSizeMap$animation_release().get(segment.getTargetState());
        long jM7014unboximpl2 = state2 != null ? ((IntSize) state2.getValue()).m7014unboximpl() : IntSize.Companion.m7015getZeroYbymL2g();
        SizeTransform value = this.this$1.getSizeTransform().getValue();
        return (value == null || (finiteAnimationSpecMo115createAnimationSpecTemP2vQ = value.mo115createAnimationSpecTemP2vQ(jM7014unboximpl, jM7014unboximpl2)) == null) ? AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null) : finiteAnimationSpecMo115createAnimationSpecTemP2vQ;
    }
}

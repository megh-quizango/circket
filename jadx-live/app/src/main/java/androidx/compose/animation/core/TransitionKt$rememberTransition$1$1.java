package androidx.compose.animation.core;

import com.bumptech.glide.d;
import d9.r0;
import d9.u;
import ea.c0;
import ea.i;
import k9.e;
import k9.j;
import na.b;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.animation.core.TransitionKt$rememberTransition$1$1", f = "Transition.kt", l = {2191}, m = "invokeSuspend")
public final class TransitionKt$rememberTransition$1$1 extends j implements s9.e {
    final /* synthetic */ TransitionState<T> $transitionState;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransitionKt$rememberTransition$1$1(TransitionState<T> transitionState, i9.e<? super TransitionKt$rememberTransition$1$1> eVar) {
        super(2, eVar);
        this.$transitionState = transitionState;
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        return new TransitionKt$rememberTransition$1$1(this.$transitionState, eVar);
    }

    @Override // s9.e
    public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
        return ((TransitionKt$rememberTransition$1$1) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        TransitionState transitionState;
        na.a aVar;
        j9.a aVar2 = j9.a.f2417j;
        int i10 = this.label;
        if (i10 == 0) {
            d.p0(obj);
            ((SeekableTransitionState) this.$transitionState).observeTotalDuration$animation_core_release();
            na.a compositionContinuationMutex$animation_core_release = ((SeekableTransitionState) this.$transitionState).getCompositionContinuationMutex$animation_core_release();
            TransitionState transitionState2 = this.$transitionState;
            this.L$0 = compositionContinuationMutex$animation_core_release;
            this.L$1 = transitionState2;
            this.label = 1;
            b bVar = (b) compositionContinuationMutex$animation_core_release;
            if (bVar.d(this) == aVar2) {
                return aVar2;
            }
            transitionState = transitionState2;
            aVar = bVar;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            transitionState = (TransitionState) this.L$1;
            aVar = (na.a) this.L$0;
            d.p0(obj);
        }
        try {
            ((SeekableTransitionState) transitionState).setComposedTargetState$animation_core_release(transitionState.getTargetState());
            i compositionContinuation$animation_core_release = ((SeekableTransitionState) transitionState).getCompositionContinuation$animation_core_release();
            if (compositionContinuation$animation_core_release != null) {
                int i11 = u.f1836j;
                compositionContinuation$animation_core_release.resumeWith(transitionState.getTargetState());
            }
            ((SeekableTransitionState) transitionState).setCompositionContinuation$animation_core_release(null);
            ((b) aVar).f(null);
            return r0.f1833a;
        } catch (Throwable th) {
            ((b) aVar).f(null);
            throw th;
        }
    }
}

package androidx.compose.animation.core;

import androidx.collection.MutableObjectList;
import androidx.compose.animation.core.SeekableTransitionState;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;
import y9.f;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SeekableTransitionState$animateOneFrameLambda$1 extends t implements c {
    final /* synthetic */ SeekableTransitionState<S> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeekableTransitionState$animateOneFrameLambda$1(SeekableTransitionState<S> seekableTransitionState) {
        super(1);
        this.this$0 = seekableTransitionState;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).longValue());
        return r0.f1833a;
    }

    public final void invoke(long j10) {
        long j11 = j10 - ((SeekableTransitionState) this.this$0).lastFrameTimeNanos;
        ((SeekableTransitionState) this.this$0).lastFrameTimeNanos = j10;
        long jC = u9.c.c(j11 / ((double) ((SeekableTransitionState) this.this$0).durationScale));
        if (((SeekableTransitionState) this.this$0).initialValueAnimations.isNotEmpty()) {
            MutableObjectList mutableObjectList = ((SeekableTransitionState) this.this$0).initialValueAnimations;
            SeekableTransitionState<S> seekableTransitionState = this.this$0;
            Object[] objArr = mutableObjectList.content;
            int i10 = mutableObjectList._size;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                SeekableTransitionState.SeekingAnimationState seekingAnimationState = (SeekableTransitionState.SeekingAnimationState) objArr[i12];
                seekableTransitionState.recalculateAnimationValue(seekingAnimationState, jC);
                seekingAnimationState.setComplete(true);
            }
            Transition transition = ((SeekableTransitionState) this.this$0).transition;
            if (transition != null) {
                transition.updateInitialValues$animation_core_release();
            }
            MutableObjectList mutableObjectList2 = ((SeekableTransitionState) this.this$0).initialValueAnimations;
            int i13 = mutableObjectList2._size;
            Object[] objArr2 = mutableObjectList2.content;
            f fVarH = h.h(0, i13);
            int i14 = fVarH.f4030j;
            int i15 = fVarH.k;
            if (i14 <= i15) {
                while (true) {
                    objArr2[i14 - i11] = objArr2[i14];
                    if (((SeekableTransitionState.SeekingAnimationState) objArr2[i14]).isComplete()) {
                        i11++;
                    }
                    if (i14 == i15) {
                        break;
                    } else {
                        i14++;
                    }
                }
            }
            e9.t.r(i13 - i11, i13, objArr2);
            mutableObjectList2._size -= i11;
        }
        SeekableTransitionState.SeekingAnimationState seekingAnimationState2 = ((SeekableTransitionState) this.this$0).currentAnimation;
        if (seekingAnimationState2 != null) {
            seekingAnimationState2.setDurationNanos(this.this$0.getTotalDurationNanos$animation_core_release());
            this.this$0.recalculateAnimationValue(seekingAnimationState2, jC);
            this.this$0.setFraction(seekingAnimationState2.getValue());
            if (seekingAnimationState2.getValue() == 1.0f) {
                ((SeekableTransitionState) this.this$0).currentAnimation = null;
            }
            this.this$0.seekToFraction();
        }
    }
}

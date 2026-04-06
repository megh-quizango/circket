package androidx.compose.animation;

import androidx.compose.runtime.State;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AnimatedContentTransitionScopeImpl$slideOutOfContainer$4 extends t implements c {
    final /* synthetic */ c $targetOffset;
    final /* synthetic */ AnimatedContentTransitionScopeImpl<S> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedContentTransitionScopeImpl$slideOutOfContainer$4(AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl, c cVar) {
        super(1);
        this.this$0 = animatedContentTransitionScopeImpl;
        this.$targetOffset = cVar;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).intValue());
    }

    public final Integer invoke(int i10) {
        State state = (State) this.this$0.getTargetSizeMap$animation_release().get(this.this$0.getTransition$animation_release().getTargetState());
        long jM7014unboximpl = state != null ? ((IntSize) state.getValue()).m7014unboximpl() : IntSize.Companion.m7015getZeroYbymL2g();
        return (Integer) this.$targetOffset.invoke(Integer.valueOf(IntSize.m7009getHeightimpl(jM7014unboximpl) + (-IntOffset.m6968getYimpl(this.this$0.m50calculateOffsetemnUabE(IntSizeKt.IntSize(i10, i10), jM7014unboximpl)))));
    }
}

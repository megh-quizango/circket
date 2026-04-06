package androidx.compose.material3.internal;

import androidx.compose.animation.core.AnimationSpec;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AnchoredDraggableState$Companion$Saver$2 extends t implements c {
    final /* synthetic */ AnimationSpec<Float> $animationSpec;
    final /* synthetic */ c $confirmValueChange;
    final /* synthetic */ c $positionalThreshold;
    final /* synthetic */ s9.a $velocityThreshold;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchoredDraggableState$Companion$Saver$2(c cVar, s9.a aVar, AnimationSpec<Float> animationSpec, c cVar2) {
        super(1);
        this.$positionalThreshold = cVar;
        this.$velocityThreshold = aVar;
        this.$animationSpec = animationSpec;
        this.$confirmValueChange = cVar2;
    }

    @Override // s9.c
    public final AnchoredDraggableState<T> invoke(T t2) {
        return new AnchoredDraggableState<>(t2, this.$positionalThreshold, this.$velocityThreshold, this.$animationSpec, this.$confirmValueChange);
    }
}

package androidx.compose.foundation.gestures;

import d9.r0;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AnchoredDraggableKt$animateTo$2$2 extends t implements e {
    final /* synthetic */ i0 $prev;
    final /* synthetic */ AnchoredDragScope $this_with;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchoredDraggableKt$animateTo$2$2(AnchoredDragScope anchoredDragScope, i0 i0Var) {
        super(2);
        this.$this_with = anchoredDragScope;
        this.$prev = i0Var;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue());
        return r0.f1833a;
    }

    public final void invoke(float f, float f8) {
        this.$this_with.dragTo(f, f8);
        this.$prev.f2475j = f;
    }
}

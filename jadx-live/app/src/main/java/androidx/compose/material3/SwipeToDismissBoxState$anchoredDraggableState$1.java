package androidx.compose.material3;

import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SwipeToDismissBoxState$anchoredDraggableState$1 extends t implements s9.a {
    final /* synthetic */ SwipeToDismissBoxState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipeToDismissBoxState$anchoredDraggableState$1(SwipeToDismissBoxState swipeToDismissBoxState) {
        super(0);
        this.this$0 = swipeToDismissBoxState;
    }

    @Override // s9.a
    public final Float invoke() {
        return Float.valueOf(this.this$0.getDensity$material3_release().mo374toPx0680j_4(SwipeToDismissBoxKt.DismissVelocityThreshold));
    }
}

package androidx.compose.foundation.gestures;

import kotlin.jvm.internal.t;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AnchoredDraggableState$targetValue$2 extends t implements a {
    final /* synthetic */ AnchoredDraggableState<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchoredDraggableState$targetValue$2(AnchoredDraggableState<T> anchoredDraggableState) {
        super(0);
        this.this$0 = anchoredDraggableState;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Object] */
    @Override // s9.a
    public final T invoke() {
        ?? dragTarget = this.this$0.getDragTarget();
        if (dragTarget != 0) {
            return dragTarget;
        }
        AnchoredDraggableState<T> anchoredDraggableState = this.this$0;
        if (Float.isNaN(anchoredDraggableState.getOffset())) {
            return anchoredDraggableState.getCurrentValue();
        }
        ?? ClosestAnchor = anchoredDraggableState.getAnchors().closestAnchor(anchoredDraggableState.getOffset());
        return ClosestAnchor == 0 ? anchoredDraggableState.getCurrentValue() : ClosestAnchor;
    }
}

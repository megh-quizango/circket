package androidx.compose.foundation.gestures;

import kotlin.jvm.internal.t;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DragGestureNode$initializePointerInputNode$1$shouldAwaitTouchSlop$1 extends t implements a {
    final /* synthetic */ DragGestureNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragGestureNode$initializePointerInputNode$1$shouldAwaitTouchSlop$1(DragGestureNode dragGestureNode) {
        super(0);
        this.this$0 = dragGestureNode;
    }

    @Override // s9.a
    public final Boolean invoke() {
        return Boolean.valueOf(!this.this$0.startDragImmediately());
    }
}

package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.DragEvent;
import d9.r0;
import ga.h;
import ga.l;
import ga.n;
import kotlin.jvm.internal.t;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DragGestureNode$initializePointerInputNode$1$onDragCancel$1 extends t implements a {
    final /* synthetic */ DragGestureNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragGestureNode$initializePointerInputNode$1$onDragCancel$1(DragGestureNode dragGestureNode) {
        super(0);
        this.this$0 = dragGestureNode;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m443invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m443invoke() {
        h hVar = this.this$0.channel;
        if (hVar != null) {
            hVar.h(DragEvent.DragCancelled.INSTANCE);
            l lVar = n.b;
        }
    }
}

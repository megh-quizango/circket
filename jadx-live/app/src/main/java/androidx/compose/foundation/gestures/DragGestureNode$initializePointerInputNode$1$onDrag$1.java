package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.input.pointer.util.VelocityTrackerKt;
import d9.r0;
import ga.h;
import ga.l;
import ga.n;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DragGestureNode$initializePointerInputNode$1$onDrag$1 extends t implements e {
    final /* synthetic */ VelocityTracker $velocityTracker;
    final /* synthetic */ DragGestureNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragGestureNode$initializePointerInputNode$1$onDrag$1(VelocityTracker velocityTracker, DragGestureNode dragGestureNode) {
        super(2);
        this.$velocityTracker = velocityTracker;
        this.this$0 = dragGestureNode;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m442invokeUv8p0NA((PointerInputChange) obj, ((Offset) obj2).m3898unboximpl());
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
    public final void m442invokeUv8p0NA(PointerInputChange pointerInputChange, long j10) {
        VelocityTrackerKt.addPointerInputChange(this.$velocityTracker, pointerInputChange);
        h hVar = this.this$0.channel;
        if (hVar != null) {
            hVar.h(new DragEvent.DragDelta(j10, null));
            l lVar = n.b;
        }
    }
}

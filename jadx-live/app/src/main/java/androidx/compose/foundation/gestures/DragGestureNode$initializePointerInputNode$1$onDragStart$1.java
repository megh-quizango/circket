package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.input.pointer.util.VelocityTrackerKt;
import com.bumptech.glide.d;
import d9.r0;
import ga.h;
import ga.l;
import ga.n;
import kotlin.jvm.internal.t;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DragGestureNode$initializePointerInputNode$1$onDragStart$1 extends t implements f {
    final /* synthetic */ VelocityTracker $velocityTracker;
    final /* synthetic */ DragGestureNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragGestureNode$initializePointerInputNode$1$onDragStart$1(DragGestureNode dragGestureNode, VelocityTracker velocityTracker) {
        super(3);
        this.this$0 = dragGestureNode;
        this.$velocityTracker = velocityTracker;
    }

    @Override // s9.f
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m444invoke0AR0LA0((PointerInputChange) obj, (PointerInputChange) obj2, ((Offset) obj3).m3898unboximpl());
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke-0AR0LA0, reason: not valid java name */
    public final void m444invoke0AR0LA0(PointerInputChange pointerInputChange, PointerInputChange pointerInputChange2, long j10) {
        if (((Boolean) this.this$0.getCanDrag().invoke(pointerInputChange)).booleanValue()) {
            if (!this.this$0.isListeningForEvents) {
                if (this.this$0.channel == null) {
                    this.this$0.channel = d.a(Integer.MAX_VALUE, 6, null);
                }
                this.this$0.startListeningForEvents();
            }
            VelocityTrackerKt.addPointerInputChange(this.$velocityTracker, pointerInputChange);
            long jM3892minusMKHz9U = Offset.m3892minusMKHz9U(pointerInputChange2.m5415getPositionF1C5BW0(), j10);
            h hVar = this.this$0.channel;
            if (hVar != null) {
                hVar.h(new DragEvent.DragStarted(jM3892minusMKHz9U, null));
                l lVar = n.b;
            }
        }
    }
}

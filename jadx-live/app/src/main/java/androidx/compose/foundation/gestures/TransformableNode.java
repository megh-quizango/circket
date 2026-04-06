package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode;
import androidx.compose.ui.node.DelegatingNode;
import com.bumptech.glide.d;
import ga.h;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class TransformableNode extends DelegatingNode {
    private c canPan;
    private boolean enabled;
    private boolean lockRotationOnZoomPan;
    private TransformableState state;
    private final c updatedCanPan = new TransformableNode$updatedCanPan$1(this);
    private final h channel = d.a(Integer.MAX_VALUE, 6, null);
    private final SuspendingPointerInputModifierNode pointerInputNode = (SuspendingPointerInputModifierNode) delegate(SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(new TransformableNode$pointerInputNode$1(this, null)));

    public TransformableNode(TransformableState transformableState, c cVar, boolean z10, boolean z11) {
        this.state = transformableState;
        this.canPan = cVar;
        this.lockRotationOnZoomPan = z10;
        this.enabled = z11;
    }

    public final void update(TransformableState transformableState, c cVar, boolean z10, boolean z11) {
        this.canPan = cVar;
        if (s.b(this.state, transformableState) && this.enabled == z11 && this.lockRotationOnZoomPan == z10) {
            return;
        }
        this.state = transformableState;
        this.enabled = z11;
        this.lockRotationOnZoomPan = z10;
        this.pointerInputNode.resetPointerInputHandler();
    }
}

package androidx.compose.ui.draganddrop;

import androidx.compose.ui.node.DelegatableNode;
import d9.e;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e
public interface DragAndDropModifierNode extends DelegatableNode, DragAndDropTarget {
    boolean acceptDragAndDropTransfer(DragAndDropEvent dragAndDropEvent);

    @e
    /* JADX INFO: renamed from: drag-12SF9DM, reason: not valid java name */
    void mo3637drag12SF9DM(DragAndDropTransferData dragAndDropTransferData, long j10, c cVar);
}

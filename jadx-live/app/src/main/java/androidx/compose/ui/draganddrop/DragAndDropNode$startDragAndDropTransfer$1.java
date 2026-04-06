package androidx.compose.ui.draganddrop;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.jvm.internal.t;
import s9.a;
import s9.c;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DragAndDropNode$startDragAndDropTransfer$1 extends t implements c {
    final /* synthetic */ a $isTransferStarted;
    final /* synthetic */ LayoutCoordinates $nodeCoordinates;
    final /* synthetic */ long $offset;
    final /* synthetic */ DragAndDropStartTransferScope $this_startDragAndDropTransfer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragAndDropNode$startDragAndDropTransfer$1(long j10, LayoutCoordinates layoutCoordinates, DragAndDropStartTransferScope dragAndDropStartTransferScope, a aVar) {
        super(1);
        this.$offset = j10;
        this.$nodeCoordinates = layoutCoordinates;
        this.$this_startDragAndDropTransfer = dragAndDropStartTransferScope;
        this.$isTransferStarted = aVar;
    }

    @Override // s9.c
    public final TraversableNode.Companion.TraverseDescendantsAction invoke(DragAndDropNode dragAndDropNode) {
        if (!dragAndDropNode.isAttached()) {
            return TraversableNode.Companion.TraverseDescendantsAction.SkipSubtreeAndContinueTraversal;
        }
        e eVar = dragAndDropNode.onStartTransfer;
        if (eVar == null) {
            return TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal;
        }
        long j10 = this.$offset;
        Offset.Companion companion = Offset.Companion;
        if (Offset.m3885equalsimpl0(j10, companion.m3903getUnspecifiedF1C5BW0())) {
            eVar.invoke(this.$this_startDragAndDropTransfer, Offset.m3877boximpl(companion.m3903getUnspecifiedF1C5BW0()));
        } else {
            long jMo5552localPositionOfR5De75A = DelegatableNodeKt.requireLayoutNode(dragAndDropNode).getCoordinates().mo5552localPositionOfR5De75A(this.$nodeCoordinates, this.$offset);
            if (!SizeKt.m3978toRectuvyYCjk(IntSizeKt.m7022toSizeozmzZPI(dragAndDropNode.m3638getSizeYbymL2g$ui_release())).m3914containsk4lQ0M(jMo5552localPositionOfR5De75A)) {
                return TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal;
            }
            eVar.invoke(this.$this_startDragAndDropTransfer, Offset.m3877boximpl(jMo5552localPositionOfR5De75A));
        }
        return ((Boolean) this.$isTransferStarted.invoke()).booleanValue() ? TraversableNode.Companion.TraverseDescendantsAction.CancelTraversal : TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal;
    }
}

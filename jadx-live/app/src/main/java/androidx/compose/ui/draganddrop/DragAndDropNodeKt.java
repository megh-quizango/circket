package androidx.compose.ui.draganddrop;

import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.node.TraversableNodeKt;
import d9.e;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DragAndDropNodeKt {

    /* JADX INFO: renamed from: androidx.compose.ui.draganddrop.DragAndDropNodeKt$DragAndDropModifierNode$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements c {
        final /* synthetic */ c $shouldStartDragAndDrop;
        final /* synthetic */ DragAndDropTarget $target;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(c cVar, DragAndDropTarget dragAndDropTarget) {
            super(1);
            this.$shouldStartDragAndDrop = cVar;
            this.$target = dragAndDropTarget;
        }

        @Override // s9.c
        public final DragAndDropTarget invoke(DragAndDropEvent dragAndDropEvent) {
            if (((Boolean) this.$shouldStartDragAndDrop.invoke(dragAndDropEvent)).booleanValue()) {
                return this.$target;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.draganddrop.DragAndDropNodeKt$DragAndDropTargetModifierNode$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C06161 extends t implements c {
        final /* synthetic */ c $shouldStartDragAndDrop;
        final /* synthetic */ DragAndDropTarget $target;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06161(c cVar, DragAndDropTarget dragAndDropTarget) {
            super(1);
            this.$shouldStartDragAndDrop = cVar;
            this.$target = dragAndDropTarget;
        }

        @Override // s9.c
        public final DragAndDropTarget invoke(DragAndDropEvent dragAndDropEvent) {
            if (((Boolean) this.$shouldStartDragAndDrop.invoke(dragAndDropEvent)).booleanValue()) {
                return this.$target;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.draganddrop.DragAndDropNodeKt$firstDescendantOrNull$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C06171 extends t implements c {
        final /* synthetic */ l0 $match;
        final /* synthetic */ c $predicate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06171(c cVar, l0 l0Var) {
            super(1);
            this.$predicate = cVar;
            this.$match = l0Var;
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)Landroidx/compose/ui/node/TraversableNode$Companion$TraverseDescendantsAction; */
        @Override // s9.c
        public final TraversableNode.Companion.TraverseDescendantsAction invoke(TraversableNode traversableNode) {
            if (!((Boolean) this.$predicate.invoke(traversableNode)).booleanValue()) {
                return TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal;
            }
            this.$match.f2480j = traversableNode;
            return TraversableNode.Companion.TraverseDescendantsAction.CancelTraversal;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @e
    public static final DragAndDropModifierNode DragAndDropModifierNode() {
        return new DragAndDropNode(null, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final DragAndDropSourceModifierNode DragAndDropSourceModifierNode(s9.e eVar) {
        return new DragAndDropNode(eVar, null, 2, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final DragAndDropTargetModifierNode DragAndDropTargetModifierNode(c cVar, DragAndDropTarget dragAndDropTarget) {
        return new DragAndDropNode(null, new C06161(cVar, dragAndDropTarget), 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: contains-Uv8p0NA, reason: not valid java name */
    public static final boolean m3644containsUv8p0NA(DragAndDropNode dragAndDropNode, long j10) {
        if (!dragAndDropNode.getNode().isAttached()) {
            return false;
        }
        LayoutCoordinates coordinates = DelegatableNodeKt.requireLayoutNode(dragAndDropNode).getCoordinates();
        if (!coordinates.isAttached()) {
            return false;
        }
        long jPositionInRoot = LayoutCoordinatesKt.positionInRoot(coordinates);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jPositionInRoot >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jPositionInRoot & 4294967295L));
        float fM3638getSizeYbymL2g$ui_release = ((int) (dragAndDropNode.m3638getSizeYbymL2g$ui_release() >> 32)) + fIntBitsToFloat;
        float fM3638getSizeYbymL2g$ui_release2 = ((int) (dragAndDropNode.m3638getSizeYbymL2g$ui_release() & 4294967295L)) + fIntBitsToFloat2;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j10 >> 32));
        if (fIntBitsToFloat <= fIntBitsToFloat3 && fIntBitsToFloat3 <= fM3638getSizeYbymL2g$ui_release) {
            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j10 & 4294967295L));
            if (fIntBitsToFloat2 <= fIntBitsToFloat4 && fIntBitsToFloat4 <= fM3638getSizeYbymL2g$ui_release2) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchEntered(DragAndDropTarget dragAndDropTarget, DragAndDropEvent dragAndDropEvent) {
        dragAndDropTarget.onEntered(dragAndDropEvent);
        dragAndDropTarget.onMoved(dragAndDropEvent);
    }

    private static final <T extends TraversableNode> T firstDescendantOrNull(T t2, c cVar) {
        if (!t2.getNode().isAttached()) {
            return null;
        }
        l0 l0Var = new l0();
        TraversableNodeKt.traverseDescendants(t2, new C06171(cVar, l0Var));
        return (T) l0Var.f2480j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends TraversableNode> void traverseSelfAndDescendants(T t2, c cVar) {
        if (cVar.invoke(t2) != TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal) {
            return;
        }
        TraversableNodeKt.traverseDescendants(t2, cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @e
    public static final DragAndDropModifierNode DragAndDropModifierNode(c cVar, DragAndDropTarget dragAndDropTarget) {
        return new DragAndDropNode(null, new AnonymousClass1(cVar, dragAndDropTarget), 1, 0 == true ? 1 : 0);
    }
}

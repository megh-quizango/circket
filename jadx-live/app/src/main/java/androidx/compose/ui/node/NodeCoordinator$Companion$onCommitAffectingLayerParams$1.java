package androidx.compose.ui.node;

import androidx.compose.ui.spatial.RectManager;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class NodeCoordinator$Companion$onCommitAffectingLayerParams$1 extends t implements c {
    public static final NodeCoordinator$Companion$onCommitAffectingLayerParams$1 INSTANCE = new NodeCoordinator$Companion$onCommitAffectingLayerParams$1();

    public NodeCoordinator$Companion$onCommitAffectingLayerParams$1() {
        super(1);
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((NodeCoordinator) obj);
        return r0.f1833a;
    }

    public final void invoke(NodeCoordinator nodeCoordinator) {
        if (nodeCoordinator.isValidOwnerScope() && NodeCoordinator.updateLayerParameters$default(nodeCoordinator, false, 1, null)) {
            LayoutNode layoutNode = nodeCoordinator.getLayoutNode();
            LayoutNodeLayoutDelegate layoutDelegate$ui_release = layoutNode.getLayoutDelegate$ui_release();
            if (layoutDelegate$ui_release.getChildrenAccessingCoordinatesDuringPlacement() > 0) {
                if (layoutDelegate$ui_release.getCoordinatesAccessedDuringModifierPlacement() || layoutDelegate$ui_release.getCoordinatesAccessedDuringPlacement()) {
                    LayoutNode.requestRelayout$ui_release$default(layoutNode, false, 1, null);
                }
                layoutDelegate$ui_release.getMeasurePassDelegate$ui_release().notifyChildrenUsingCoordinatesWhilePlacing();
            }
            layoutNode.onCoordinatorPositionChanged$ui_release();
            Owner ownerRequireOwner = LayoutNodeKt.requireOwner(layoutNode);
            RectManager rectManager = ownerRequireOwner.getRectManager();
            if (nodeCoordinator == layoutNode.getOuterCoordinator$ui_release()) {
                rectManager.onLayoutPositionChanged(layoutNode, false);
                rectManager.invalidateCallbacksFor(layoutNode);
            } else {
                rectManager.onLayoutLayerPositionalPropertiesChanged(layoutNode);
            }
            if (layoutNode.getGloballyPositionedObservers() > 0) {
                ownerRequireOwner.requestOnPositionedCallback(layoutNode);
            }
        }
    }
}

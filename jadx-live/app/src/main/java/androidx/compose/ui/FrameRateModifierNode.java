package androidx.compose.ui;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.OwnedLayer;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.node.TraversableNodeKt;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class FrameRateModifierNode extends Modifier.Node implements TraversableNode, DrawModifierNode {
    public static final int $stable = 8;
    private float frameRate;
    private boolean shouldUpdateFrameRates = true;
    private final String traverseKey = "TRAVERSAL_NODE_KEY_FRAME_RATE_MODIFIER_NODE";

    public FrameRateModifierNode(float f) {
        this.frameRate = f;
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(ContentDrawScope contentDrawScope) {
        OwnedLayer layer;
        if (this.shouldUpdateFrameRates) {
            NodeCoordinator coordinator$ui_release = getCoordinator$ui_release();
            if (coordinator$ui_release != null && (layer = coordinator$ui_release.getLayer()) != null) {
                layer.setFrameRate(this.frameRate);
            }
            NodeCoordinator coordinator$ui_release2 = getCoordinator$ui_release();
            setChildrenLayerFrameRate(coordinator$ui_release2 != null ? coordinator$ui_release2.getWrapped$ui_release() : null, this.frameRate);
            this.shouldUpdateFrameRates = false;
        }
        contentDrawScope.drawContent();
    }

    public final float getFrameRate() {
        return this.frameRate;
    }

    public final boolean getShouldUpdateFrameRates() {
        return this.shouldUpdateFrameRates;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
        this.shouldUpdateFrameRates = true;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
        FrameRateModifierNode frameRateModifierNode = (FrameRateModifierNode) TraversableNodeKt.findNearestAncestor(this);
        if (frameRateModifierNode != null) {
            NodeCoordinator coordinator$ui_release = getCoordinator$ui_release();
            setChildrenLayerFrameRate(coordinator$ui_release != null ? coordinator$ui_release.getWrapped$ui_release() : null, frameRateModifierNode.frameRate);
        } else {
            NodeCoordinator coordinator$ui_release2 = getCoordinator$ui_release();
            setChildrenLayerFrameRate(coordinator$ui_release2 != null ? coordinator$ui_release2.getWrapped$ui_release() : null, 0.0f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setChildrenLayerFrameRate(NodeCoordinator nodeCoordinator, float f) {
        LayoutNode layoutNode;
        List<LayoutNode> children$ui_release;
        OwnedLayer layer;
        NodeCoordinator wrapped$ui_release = nodeCoordinator;
        while (true) {
            if (wrapped$ui_release == null) {
                if (nodeCoordinator == null) {
                    nodeCoordinator = getCoordinator$ui_release();
                }
                if (nodeCoordinator == null || (layoutNode = nodeCoordinator.getLayoutNode()) == null || (children$ui_release = layoutNode.getChildren$ui_release()) == null) {
                    return;
                }
                int size = children$ui_release.size();
                while (i < size) {
                    setChildrenLayerFrameRate(children$ui_release.get(i).getOuterCoordinator$ui_release(), f);
                    i++;
                }
                return;
            }
            if (nodeCoordinator != null && (layer = nodeCoordinator.getLayer()) != null) {
                if (layer.getFrameRate() != 0.0f && !layer.isFrameRateFromParent()) {
                    return;
                }
                layer.setFrameRate(f);
                layer.setFrameRateFromParent((f == 0.0f ? 1 : 0) ^ 1);
            }
            wrapped$ui_release = wrapped$ui_release.getWrapped$ui_release();
        }
    }

    public final void setFrameRate(float f) {
        this.frameRate = f;
    }

    public final void setShouldUpdateFrameRates(boolean z10) {
        this.shouldUpdateFrameRates = z10;
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public String getTraverseKey() {
        return this.traverseKey;
    }
}

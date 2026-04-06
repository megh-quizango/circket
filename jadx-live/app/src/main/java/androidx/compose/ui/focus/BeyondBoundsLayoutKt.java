package androidx.compose.ui.focus;

import androidx.compose.foundation.b;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.layout.BeyondBoundsLayout;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeKind;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BeyondBoundsLayoutKt {
    /* JADX INFO: renamed from: searchBeyondBounds--OM-vw8, reason: not valid java name */
    public static final <T> T m3759searchBeyondBoundsOMvw8(FocusTargetNode focusTargetNode, int i10, c cVar) {
        Modifier.Node nodePop;
        BeyondBoundsLayout beyondBoundsLayoutParent;
        int iM5532getBeforehoxUOeE;
        NodeChain nodes$ui_release;
        int iM5856constructorimpl = NodeKind.m5856constructorimpl(1024);
        if (!focusTargetNode.getNode().isAttached()) {
            InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.Node parent$ui_release = focusTargetNode.getNode().getParent$ui_release();
        LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(focusTargetNode);
        loop0: while (true) {
            if (layoutNodeRequireLayoutNode == null) {
                nodePop = null;
                break;
            }
            if ((b.i(layoutNodeRequireLayoutNode) & iM5856constructorimpl) != 0) {
                while (parent$ui_release != null) {
                    if ((parent$ui_release.getKindSet$ui_release() & iM5856constructorimpl) != 0) {
                        nodePop = parent$ui_release;
                        MutableVector mutableVector = null;
                        while (nodePop != null) {
                            if (nodePop instanceof FocusTargetNode) {
                                break loop0;
                            }
                            if ((nodePop.getKindSet$ui_release() & iM5856constructorimpl) != 0 && (nodePop instanceof DelegatingNode)) {
                                int i11 = 0;
                                for (Modifier.Node delegate$ui_release = ((DelegatingNode) nodePop).getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
                                    if ((delegate$ui_release.getKindSet$ui_release() & iM5856constructorimpl) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            nodePop = delegate$ui_release;
                                        } else {
                                            if (mutableVector == null) {
                                                mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                            }
                                            if (nodePop != null) {
                                                mutableVector.add(nodePop);
                                                nodePop = null;
                                            }
                                            mutableVector.add(delegate$ui_release);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            nodePop = DelegatableNodeKt.pop(mutableVector);
                        }
                    }
                    parent$ui_release = parent$ui_release.getParent$ui_release();
                }
            }
            layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui_release();
            parent$ui_release = (layoutNodeRequireLayoutNode == null || (nodes$ui_release = layoutNodeRequireLayoutNode.getNodes$ui_release()) == null) ? null : nodes$ui_release.getTail$ui_release();
        }
        FocusTargetNode focusTargetNode2 = (FocusTargetNode) nodePop;
        if ((focusTargetNode2 != null && s.b(focusTargetNode2.getBeyondBoundsLayoutParent(), focusTargetNode.getBeyondBoundsLayoutParent())) || (beyondBoundsLayoutParent = focusTargetNode.getBeyondBoundsLayoutParent()) == null) {
            return null;
        }
        FocusDirection.Companion companion = FocusDirection.Companion;
        if (FocusDirection.m3764equalsimpl0(i10, companion.m3775getUpdhqQ8s())) {
            iM5532getBeforehoxUOeE = BeyondBoundsLayout.LayoutDirection.Companion.m5530getAbovehoxUOeE();
        } else if (FocusDirection.m3764equalsimpl0(i10, companion.m3768getDowndhqQ8s())) {
            iM5532getBeforehoxUOeE = BeyondBoundsLayout.LayoutDirection.Companion.m5533getBelowhoxUOeE();
        } else if (FocusDirection.m3764equalsimpl0(i10, companion.m3771getLeftdhqQ8s())) {
            iM5532getBeforehoxUOeE = BeyondBoundsLayout.LayoutDirection.Companion.m5534getLefthoxUOeE();
        } else if (FocusDirection.m3764equalsimpl0(i10, companion.m3774getRightdhqQ8s())) {
            iM5532getBeforehoxUOeE = BeyondBoundsLayout.LayoutDirection.Companion.m5535getRighthoxUOeE();
        } else if (FocusDirection.m3764equalsimpl0(i10, companion.m3772getNextdhqQ8s())) {
            iM5532getBeforehoxUOeE = BeyondBoundsLayout.LayoutDirection.Companion.m5531getAfterhoxUOeE();
        } else {
            if (!FocusDirection.m3764equalsimpl0(i10, companion.m3773getPreviousdhqQ8s())) {
                throw new IllegalStateException("Unsupported direction for beyond bounds layout");
            }
            iM5532getBeforehoxUOeE = BeyondBoundsLayout.LayoutDirection.Companion.m5532getBeforehoxUOeE();
        }
        return (T) beyondBoundsLayoutParent.mo846layouto7g1Pn8(iM5532getBeforehoxUOeE, cVar);
    }
}

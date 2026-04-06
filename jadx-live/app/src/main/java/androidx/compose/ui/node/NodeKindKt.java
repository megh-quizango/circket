package androidx.compose.ui.node;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.ObjectIntMapKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifier;
import androidx.compose.ui.focus.FocusEventModifier;
import androidx.compose.ui.focus.FocusEventModifierNode;
import androidx.compose.ui.focus.FocusEventModifierNodeKt;
import androidx.compose.ui.focus.FocusOrderModifier;
import androidx.compose.ui.focus.FocusPropertiesModifierNode;
import androidx.compose.ui.focus.FocusPropertiesModifierNodeKt;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.input.indirect.IndirectTouchInputModifierNode;
import androidx.compose.ui.input.key.KeyInputModifierNode;
import androidx.compose.ui.input.key.SoftKeyboardInterceptionModifierNode;
import androidx.compose.ui.input.pointer.PointerInputModifier;
import androidx.compose.ui.input.rotary.RotaryInputModifierNode;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.layout.ApproachLayoutModifierNode;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.OnGloballyPositionedModifier;
import androidx.compose.ui.layout.OnPlacedModifier;
import androidx.compose.ui.layout.OnRemeasuredModifier;
import androidx.compose.ui.layout.ParentDataModifier;
import androidx.compose.ui.modifier.ModifierLocalConsumer;
import androidx.compose.ui.modifier.ModifierLocalModifierNode;
import androidx.compose.ui.modifier.ModifierLocalProvider;
import androidx.compose.ui.relocation.BringIntoViewModifierNode;
import androidx.compose.ui.semantics.SemanticsModifier;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class NodeKindKt {
    private static final int Inserted = 1;
    private static final int Removed = 2;
    private static final int Updated = 0;
    private static final MutableObjectIntMap<Object> classToKindSetMap = ObjectIntMapKt.mutableObjectIntMapOf();

    public static final void autoInvalidateInsertedNode(Modifier.Node node) {
        if (!node.isAttached()) {
            InlineClassHelperKt.throwIllegalStateException("autoInvalidateInsertedNode called on unattached node");
        }
        autoInvalidateNodeIncludingDelegates(node, -1, 1);
    }

    public static final void autoInvalidateNodeIncludingDelegates(Modifier.Node node, int i10, int i11) {
        if (!(node instanceof DelegatingNode)) {
            autoInvalidateNodeSelf(node, i10 & node.getKindSet$ui_release(), i11);
            return;
        }
        DelegatingNode delegatingNode = (DelegatingNode) node;
        autoInvalidateNodeSelf(node, delegatingNode.getSelfKindSet$ui_release() & i10, i11);
        int i12 = (~delegatingNode.getSelfKindSet$ui_release()) & i10;
        for (Modifier.Node delegate$ui_release = delegatingNode.getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
            autoInvalidateNodeIncludingDelegates(delegate$ui_release, i12, i11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void autoInvalidateNodeSelf(Modifier.Node node, int i10, int i11) {
        if (i11 != 0 || node.getShouldAutoInvalidate()) {
            if ((NodeKind.m5856constructorimpl(2) & i10) != 0 && (node instanceof LayoutModifierNode)) {
                LayoutModifierNodeKt.invalidateMeasurement((LayoutModifierNode) node);
                if (i11 == 2) {
                    DelegatableNodeKt.m5696requireCoordinator64DMado(node, NodeKind.m5856constructorimpl(2)).onRelease();
                }
            }
            if ((NodeKind.m5856constructorimpl(128) & i10) != 0 && (node instanceof LayoutAwareModifierNode) && i11 != 2) {
                DelegatableNodeKt.requireLayoutNode(node).invalidateMeasurements$ui_release();
            }
            if ((NodeKind.m5856constructorimpl(256) & i10) != 0 && (node instanceof GlobalPositionAwareModifierNode)) {
                if (i11 == 1) {
                    LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(node);
                    layoutNodeRequireLayoutNode.setGloballyPositionedObservers(layoutNodeRequireLayoutNode.getGloballyPositionedObservers() + 1);
                } else if (i11 == 2) {
                    DelegatableNodeKt.requireLayoutNode(node).setGloballyPositionedObservers(r1.getGloballyPositionedObservers() - 1);
                }
                if (i11 != 2) {
                    DelegatableNodeKt.requireLayoutNode(node).invalidateOnPositioned$ui_release();
                }
            }
            if ((NodeKind.m5856constructorimpl(4) & i10) != 0 && (node instanceof DrawModifierNode)) {
                DrawModifierNodeKt.invalidateDraw((DrawModifierNode) node);
            }
            if ((NodeKind.m5856constructorimpl(8) & i10) != 0 && (node instanceof SemanticsModifierNode)) {
                DelegatableNodeKt.requireLayoutNode(node).setSemanticsInvalidated$ui_release(true);
            }
            if ((NodeKind.m5856constructorimpl(64) & i10) != 0 && (node instanceof ParentDataModifierNode)) {
                ParentDataModifierNodeKt.invalidateParentData((ParentDataModifierNode) node);
            }
            if ((NodeKind.m5856constructorimpl(2048) & i10) != 0 && (node instanceof FocusPropertiesModifierNode)) {
                FocusPropertiesModifierNode focusPropertiesModifierNode = (FocusPropertiesModifierNode) node;
                if (specifiesCanFocusProperty(focusPropertiesModifierNode)) {
                    FocusPropertiesModifierNodeKt.invalidateFocusProperties(focusPropertiesModifierNode);
                }
            }
            if ((i10 & NodeKind.m5856constructorimpl(4096)) == 0 || !(node instanceof FocusEventModifierNode)) {
                return;
            }
            FocusEventModifierNodeKt.invalidateFocusEvent((FocusEventModifierNode) node);
        }
    }

    public static final void autoInvalidateRemovedNode(Modifier.Node node) {
        if (!node.isAttached()) {
            InlineClassHelperKt.throwIllegalStateException("autoInvalidateRemovedNode called on unattached node");
        }
        autoInvalidateNodeIncludingDelegates(node, -1, 2);
    }

    public static final void autoInvalidateUpdatedNode(Modifier.Node node) {
        if (!node.isAttached()) {
            InlineClassHelperKt.throwIllegalStateException("autoInvalidateUpdatedNode called on unattached node");
        }
        autoInvalidateNodeIncludingDelegates(node, -1, 0);
    }

    public static final int calculateNodeKindSetFrom(Modifier.Node node) {
        if (node.getKindSet$ui_release() != 0) {
            return node.getKindSet$ui_release();
        }
        MutableObjectIntMap<Object> mutableObjectIntMap = classToKindSetMap;
        Object objClassKeyForObject = Actual_jvmKt.classKeyForObject(node);
        int iFindKeyIndex = mutableObjectIntMap.findKeyIndex(objClassKeyForObject);
        if (iFindKeyIndex >= 0) {
            return mutableObjectIntMap.values[iFindKeyIndex];
        }
        int iM5856constructorimpl = NodeKind.m5856constructorimpl(1);
        if (node instanceof LayoutModifierNode) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(2);
        }
        if (node instanceof DrawModifierNode) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(4);
        }
        if (node instanceof SemanticsModifierNode) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(8);
        }
        if (node instanceof PointerInputModifierNode) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(16);
        }
        if (node instanceof ModifierLocalModifierNode) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(32);
        }
        if (node instanceof ParentDataModifierNode) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(64);
        }
        if (node instanceof LayoutAwareModifierNode) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(128);
        }
        if (node instanceof GlobalPositionAwareModifierNode) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(256);
        }
        if (node instanceof ApproachLayoutModifierNode) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(512);
        }
        if (node instanceof FocusTargetNode) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(1024);
        }
        if (node instanceof FocusPropertiesModifierNode) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(2048);
        }
        if (node instanceof FocusEventModifierNode) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(4096);
        }
        if (node instanceof KeyInputModifierNode) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(8192);
        }
        if (node instanceof RotaryInputModifierNode) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(16384);
        }
        if (node instanceof CompositionLocalConsumerModifierNode) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(32768);
        }
        if (node instanceof SoftKeyboardInterceptionModifierNode) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(131072);
        }
        if (node instanceof TraversableNode) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(262144);
        }
        if (node instanceof BringIntoViewModifierNode) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(524288);
        }
        if (node instanceof OnUnplacedModifierNode) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(1048576);
        }
        if (node instanceof IndirectTouchInputModifierNode) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(2097152);
        }
        mutableObjectIntMap.set(objClassKeyForObject, iM5856constructorimpl);
        return iM5856constructorimpl;
    }

    public static final int calculateNodeKindSetFromIncludingDelegates(Modifier.Node node) {
        if (!(node instanceof DelegatingNode)) {
            return calculateNodeKindSetFrom(node);
        }
        DelegatingNode delegatingNode = (DelegatingNode) node;
        int selfKindSet$ui_release = delegatingNode.getSelfKindSet$ui_release();
        for (Modifier.Node delegate$ui_release = delegatingNode.getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
            selfKindSet$ui_release |= calculateNodeKindSetFromIncludingDelegates(delegate$ui_release);
        }
        return selfKindSet$ui_release;
    }

    /* JADX INFO: renamed from: contains-64DMado, reason: not valid java name */
    public static final boolean m5864contains64DMado(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    /* JADX INFO: renamed from: getIncludeSelfInTraversal-H91voCI, reason: not valid java name */
    public static final boolean m5865getIncludeSelfInTraversalH91voCI(int i10) {
        return (i10 & NodeKind.m5856constructorimpl(128)) != 0;
    }

    private static /* synthetic */ void getInserted$annotations() {
    }

    private static /* synthetic */ void getRemoved$annotations() {
    }

    private static /* synthetic */ void getUpdated$annotations() {
    }

    /* JADX INFO: renamed from: or-64DMado, reason: not valid java name */
    public static final int m5866or64DMado(int i10, int i11) {
        return i10 | i11;
    }

    private static final boolean specifiesCanFocusProperty(FocusPropertiesModifierNode focusPropertiesModifierNode) {
        CanFocusChecker canFocusChecker = CanFocusChecker.INSTANCE;
        canFocusChecker.reset();
        focusPropertiesModifierNode.applyFocusProperties(canFocusChecker);
        return canFocusChecker.isCanFocusSet();
    }

    public static final int calculateNodeKindSetFrom(Modifier.Element element) {
        int iM5856constructorimpl = NodeKind.m5856constructorimpl(1);
        if (element instanceof LayoutModifier) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(2);
        }
        if (element instanceof DrawModifier) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(4);
        }
        if (element instanceof SemanticsModifier) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(8);
        }
        if (element instanceof PointerInputModifier) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(16);
        }
        if ((element instanceof ModifierLocalConsumer) || (element instanceof ModifierLocalProvider)) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(32);
        }
        if (element instanceof FocusEventModifier) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(4096);
        }
        if (element instanceof FocusOrderModifier) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(2048);
        }
        if (element instanceof OnGloballyPositionedModifier) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(256);
        }
        if (element instanceof ParentDataModifier) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(64);
        }
        if ((element instanceof OnPlacedModifier) || (element instanceof OnRemeasuredModifier)) {
            iM5856constructorimpl |= NodeKind.m5856constructorimpl(128);
        }
        return element instanceof BringIntoViewModifierNode ? NodeKind.m5856constructorimpl(524288) | iM5856constructorimpl : iM5856constructorimpl;
    }
}

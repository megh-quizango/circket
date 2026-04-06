package androidx.compose.ui.focus;

import androidx.compose.ui.node.DelegatableNode;
import d9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface FocusTargetModifierNode extends DelegatableNode {
    /* JADX INFO: renamed from: requestFocus-3ESFkO8$default, reason: not valid java name */
    static /* synthetic */ boolean m3795requestFocus3ESFkO8$default(FocusTargetModifierNode focusTargetModifierNode, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestFocus-3ESFkO8");
        }
        if ((i11 & 1) != 0) {
            i10 = FocusDirection.Companion.m3769getEnterdhqQ8s();
        }
        return focusTargetModifierNode.mo3797requestFocus3ESFkO8(i10);
    }

    FocusState getFocusState();

    /* JADX INFO: renamed from: getFocusability-LCbbffg, reason: not valid java name */
    int mo3796getFocusabilityLCbbffg();

    @e
    /* synthetic */ boolean requestFocus();

    /* JADX INFO: renamed from: requestFocus-3ESFkO8, reason: not valid java name */
    boolean mo3797requestFocus3ESFkO8(int i10);

    /* JADX INFO: renamed from: setFocusability-josRg5g, reason: not valid java name */
    void mo3798setFocusabilityjosRg5g(int i10);
}

package androidx.compose.ui.node;

import java.util.Comparator;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DepthSortedSetKt {
    private static final Comparator<LayoutNode> DepthComparator = new Comparator<LayoutNode>() { // from class: androidx.compose.ui.node.DepthSortedSetKt$DepthComparator$1
        @Override // java.util.Comparator
        public int compare(LayoutNode layoutNode, LayoutNode layoutNode2) {
            int i10 = s.i(layoutNode.getDepth$ui_release(), layoutNode2.getDepth$ui_release());
            return i10 != 0 ? i10 : s.i(layoutNode.hashCode(), layoutNode2.hashCode());
        }
    };
}

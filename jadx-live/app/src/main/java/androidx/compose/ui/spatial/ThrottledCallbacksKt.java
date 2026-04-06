package androidx.compose.ui.spatial;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.NodeKind;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ThrottledCallbacksKt {
    /* JADX INFO: renamed from: rectInfoFor-Dg36KO4, reason: not valid java name */
    public static final RelativeLayoutBounds m6119rectInfoForDg36KO4(DelegatableNode delegatableNode, long j10, long j11, long j12, long j13, long j14, float[] fArr) {
        NodeCoordinator nodeCoordinatorM5696requireCoordinator64DMado = DelegatableNodeKt.m5696requireCoordinator64DMado(delegatableNode, NodeKind.m5856constructorimpl(2));
        LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(delegatableNode);
        if (!layoutNodeRequireLayoutNode.isPlaced()) {
            return null;
        }
        if (layoutNodeRequireLayoutNode.getOuterCoordinator$ui_release() == nodeCoordinatorM5696requireCoordinator64DMado) {
            return new RelativeLayoutBounds(j10, j11, j12, j13, j14, fArr, delegatableNode, null);
        }
        long jM6961constructorimpl = IntOffset.m6961constructorimpl(j10);
        long jM3880constructorimpl = Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(IntOffset.m6967getXimpl(jM6961constructorimpl))) << 32) | (((long) Float.floatToRawIntBits(IntOffset.m6968getYimpl(jM6961constructorimpl))) & 4294967295L));
        long jMo5551getSizeYbymL2g = nodeCoordinatorM5696requireCoordinator64DMado.getCoordinates().mo5551getSizeYbymL2g();
        long jM6984roundk4lQ0M = IntOffsetKt.m6984roundk4lQ0M(layoutNodeRequireLayoutNode.getOuterCoordinator$ui_release().getCoordinates().mo5552localPositionOfR5De75A(nodeCoordinatorM5696requireCoordinator64DMado, jM3880constructorimpl));
        return new RelativeLayoutBounds(jM6984roundk4lQ0M, IntOffset.m6961constructorimpl((((long) (IntOffset.m6967getXimpl(jM6984roundk4lQ0M) + ((int) (jMo5551getSizeYbymL2g >> 32)))) << 32) | (((long) (IntOffset.m6968getYimpl(jM6984roundk4lQ0M) + ((int) (jMo5551getSizeYbymL2g & 4294967295L)))) & 4294967295L)), j12, j13, j14, fArr, delegatableNode, null);
    }
}

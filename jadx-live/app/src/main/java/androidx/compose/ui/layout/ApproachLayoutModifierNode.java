package androidx.compose.ui.layout;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LookaheadDelegate;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.NodeMeasuringIntrinsics;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface ApproachLayoutModifierNode extends LayoutModifierNode {
    /* JADX INFO: renamed from: approachMeasure-3p2s80s */
    MeasureResult mo94approachMeasure3p2s80s(ApproachMeasureScope approachMeasureScope, Measurable measurable, long j10);

    /* JADX INFO: renamed from: isMeasurementApproachInProgress-ozmzZPI */
    boolean mo95isMeasurementApproachInProgressozmzZPI(long j10);

    default boolean isPlacementApproachInProgress(Placeable.PlacementScope placementScope, LayoutCoordinates layoutCoordinates) {
        return false;
    }

    default int maxApproachIntrinsicHeight(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i10) {
        NodeCoordinator coordinator$ui_release = getNode().getCoordinator$ui_release();
        s.d(coordinator$ui_release);
        LookaheadDelegate lookaheadDelegate = coordinator$ui_release.getLookaheadDelegate();
        s.d(lookaheadDelegate);
        return lookaheadDelegate.getHasMeasureResult() ? NodeMeasuringIntrinsics.INSTANCE.maxHeight$ui_release(new NodeMeasuringIntrinsics.ApproachMeasureBlock() { // from class: androidx.compose.ui.layout.ApproachLayoutModifierNode.maxApproachIntrinsicHeight.1
            @Override // androidx.compose.ui.node.NodeMeasuringIntrinsics.ApproachMeasureBlock
            /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
            public final MeasureResult mo5522measure3p2s80s(ApproachMeasureScope approachMeasureScope, Measurable measurable, long j10) {
                return ApproachLayoutModifierNode.this.mo94approachMeasure3p2s80s(approachMeasureScope, measurable, j10);
            }
        }, approachIntrinsicMeasureScope, intrinsicMeasurable, i10) : intrinsicMeasurable.maxIntrinsicHeight(i10);
    }

    default int maxApproachIntrinsicWidth(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i10) {
        NodeCoordinator coordinator$ui_release = getNode().getCoordinator$ui_release();
        s.d(coordinator$ui_release);
        LookaheadDelegate lookaheadDelegate = coordinator$ui_release.getLookaheadDelegate();
        s.d(lookaheadDelegate);
        return lookaheadDelegate.getHasMeasureResult() ? NodeMeasuringIntrinsics.INSTANCE.maxWidth$ui_release(new NodeMeasuringIntrinsics.ApproachMeasureBlock() { // from class: androidx.compose.ui.layout.ApproachLayoutModifierNode.maxApproachIntrinsicWidth.1
            @Override // androidx.compose.ui.node.NodeMeasuringIntrinsics.ApproachMeasureBlock
            /* JADX INFO: renamed from: measure-3p2s80s */
            public final MeasureResult mo5522measure3p2s80s(ApproachMeasureScope approachMeasureScope, Measurable measurable, long j10) {
                return ApproachLayoutModifierNode.this.mo94approachMeasure3p2s80s(approachMeasureScope, measurable, j10);
            }
        }, approachIntrinsicMeasureScope, intrinsicMeasurable, i10) : intrinsicMeasurable.maxIntrinsicWidth(i10);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    default MeasureResult mo82measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j10) {
        Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(j10);
        return MeasureScope.layout$default(measureScope, placeableMo5543measureBRTryo0.getWidth(), placeableMo5543measureBRTryo0.getHeight(), null, new ApproachLayoutModifierNode$measure$1$1(placeableMo5543measureBRTryo0), 4, null);
    }

    default int minApproachIntrinsicHeight(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i10) {
        NodeCoordinator coordinator$ui_release = getNode().getCoordinator$ui_release();
        s.d(coordinator$ui_release);
        LookaheadDelegate lookaheadDelegate = coordinator$ui_release.getLookaheadDelegate();
        s.d(lookaheadDelegate);
        return lookaheadDelegate.getHasMeasureResult() ? NodeMeasuringIntrinsics.INSTANCE.minHeight$ui_release(new NodeMeasuringIntrinsics.ApproachMeasureBlock() { // from class: androidx.compose.ui.layout.ApproachLayoutModifierNode.minApproachIntrinsicHeight.1
            @Override // androidx.compose.ui.node.NodeMeasuringIntrinsics.ApproachMeasureBlock
            /* JADX INFO: renamed from: measure-3p2s80s */
            public final MeasureResult mo5522measure3p2s80s(ApproachMeasureScope approachMeasureScope, Measurable measurable, long j10) {
                return ApproachLayoutModifierNode.this.mo94approachMeasure3p2s80s(approachMeasureScope, measurable, j10);
            }
        }, approachIntrinsicMeasureScope, intrinsicMeasurable, i10) : intrinsicMeasurable.minIntrinsicHeight(i10);
    }

    default int minApproachIntrinsicWidth(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i10) {
        NodeCoordinator coordinator$ui_release = getNode().getCoordinator$ui_release();
        s.d(coordinator$ui_release);
        LookaheadDelegate lookaheadDelegate = coordinator$ui_release.getLookaheadDelegate();
        s.d(lookaheadDelegate);
        return lookaheadDelegate.getHasMeasureResult() ? NodeMeasuringIntrinsics.INSTANCE.minWidth$ui_release(new NodeMeasuringIntrinsics.ApproachMeasureBlock() { // from class: androidx.compose.ui.layout.ApproachLayoutModifierNode.minApproachIntrinsicWidth.1
            @Override // androidx.compose.ui.node.NodeMeasuringIntrinsics.ApproachMeasureBlock
            /* JADX INFO: renamed from: measure-3p2s80s */
            public final MeasureResult mo5522measure3p2s80s(ApproachMeasureScope approachMeasureScope, Measurable measurable, long j10) {
                return ApproachLayoutModifierNode.this.mo94approachMeasure3p2s80s(approachMeasureScope, measurable, j10);
            }
        }, approachIntrinsicMeasureScope, intrinsicMeasurable, i10) : intrinsicMeasurable.minIntrinsicWidth(i10);
    }
}

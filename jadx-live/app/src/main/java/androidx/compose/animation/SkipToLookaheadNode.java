package androidx.compose.animation;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class SkipToLookaheadNode extends Modifier.Node implements LayoutModifierNode {
    private final MutableState isEnabled$delegate;
    private Constraints lookaheadConstraints;
    private final MutableState scaleToBounds$delegate;

    public SkipToLookaheadNode(ScaleToBoundsImpl scaleToBoundsImpl, s9.a aVar) {
        this.scaleToBounds$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(scaleToBoundsImpl, null, 2, null);
        this.isEnabled$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(aVar, null, 2, null);
    }

    /* JADX INFO: renamed from: getLookaheadConstraints-DWUhwKw, reason: not valid java name */
    public final Constraints m116getLookaheadConstraintsDWUhwKw() {
        return this.lookaheadConstraints;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ScaleToBoundsImpl getScaleToBounds() {
        return (ScaleToBoundsImpl) this.scaleToBounds$delegate.getValue();
    }

    public final s9.a isEnabled() {
        return (s9.a) this.isEnabled$delegate.getValue();
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo82measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j10) {
        if (measureScope.isLookingAhead()) {
            this.lookaheadConstraints = Constraints.m6779boximpl(j10);
        }
        Constraints constraints = this.lookaheadConstraints;
        s.d(constraints);
        Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(constraints.m6798unboximpl());
        long jIntSize = IntSizeKt.IntSize(placeableMo5543measureBRTryo0.getWidth(), placeableMo5543measureBRTryo0.getHeight());
        long jM6806constrain4WqzIAM = ConstraintsKt.m6806constrain4WqzIAM(j10, jIntSize);
        return MeasureScope.layout$default(measureScope, IntSize.m7010getWidthimpl(jM6806constrain4WqzIAM), IntSize.m7009getHeightimpl(jM6806constrain4WqzIAM), null, new SkipToLookaheadNode$measure$1(this, placeableMo5543measureBRTryo0, jIntSize, jM6806constrain4WqzIAM, measureScope), 4, null);
    }

    public final void setEnabled(s9.a aVar) {
        this.isEnabled$delegate.setValue(aVar);
    }

    /* JADX INFO: renamed from: setLookaheadConstraints-_Sx5XlM, reason: not valid java name */
    public final void m117setLookaheadConstraints_Sx5XlM(Constraints constraints) {
        this.lookaheadConstraints = constraints;
    }

    public final void setScaleToBounds(ScaleToBoundsImpl scaleToBoundsImpl) {
        this.scaleToBounds$delegate.setValue(scaleToBoundsImpl);
    }
}

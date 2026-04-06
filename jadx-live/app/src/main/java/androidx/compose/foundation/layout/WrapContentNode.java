package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import s9.e;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class WrapContentNode extends Modifier.Node implements LayoutModifierNode {
    private e alignmentCallback;
    private Direction direction;
    private boolean unbounded;

    public WrapContentNode(Direction direction, boolean z10, e eVar) {
        this.direction = direction;
        this.unbounded = z10;
        this.alignmentCallback = eVar;
    }

    public final e getAlignmentCallback() {
        return this.alignmentCallback;
    }

    public final Direction getDirection() {
        return this.direction;
    }

    public final boolean getUnbounded() {
        return this.unbounded;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo82measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j10) {
        Direction direction = this.direction;
        Direction direction2 = Direction.Vertical;
        int iM6794getMinWidthimpl = direction != direction2 ? 0 : Constraints.m6794getMinWidthimpl(j10);
        Direction direction3 = this.direction;
        Direction direction4 = Direction.Horizontal;
        Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(ConstraintsKt.Constraints(iM6794getMinWidthimpl, (this.direction == direction2 || !this.unbounded) ? Constraints.m6792getMaxWidthimpl(j10) : Integer.MAX_VALUE, direction3 == direction4 ? Constraints.m6793getMinHeightimpl(j10) : 0, (this.direction == direction4 || !this.unbounded) ? Constraints.m6791getMaxHeightimpl(j10) : Integer.MAX_VALUE));
        int iC = h.c(placeableMo5543measureBRTryo0.getWidth(), Constraints.m6794getMinWidthimpl(j10), Constraints.m6792getMaxWidthimpl(j10));
        int iC2 = h.c(placeableMo5543measureBRTryo0.getHeight(), Constraints.m6793getMinHeightimpl(j10), Constraints.m6791getMaxHeightimpl(j10));
        return MeasureScope.layout$default(measureScope, iC, iC2, null, new WrapContentNode$measure$1(this, iC, placeableMo5543measureBRTryo0, iC2, measureScope), 4, null);
    }

    public final void setAlignmentCallback(e eVar) {
        this.alignmentCallback = eVar;
    }

    public final void setDirection(Direction direction) {
        this.direction = direction;
    }

    public final void setUnbounded(boolean z10) {
        this.unbounded = z10;
    }
}

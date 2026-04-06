package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class FillNode extends Modifier.Node implements LayoutModifierNode {
    private Direction direction;
    private float fraction;

    public FillNode(Direction direction, float f) {
        this.direction = direction;
        this.fraction = f;
    }

    public final Direction getDirection() {
        return this.direction;
    }

    public final float getFraction() {
        return this.fraction;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo82measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j10) {
        int iM6794getMinWidthimpl;
        int iM6792getMaxWidthimpl;
        int iM6791getMaxHeightimpl;
        int iC;
        if (!Constraints.m6788getHasBoundedWidthimpl(j10) || this.direction == Direction.Vertical) {
            iM6794getMinWidthimpl = Constraints.m6794getMinWidthimpl(j10);
            iM6792getMaxWidthimpl = Constraints.m6792getMaxWidthimpl(j10);
        } else {
            iM6794getMinWidthimpl = h.c(Math.round(Constraints.m6792getMaxWidthimpl(j10) * this.fraction), Constraints.m6794getMinWidthimpl(j10), Constraints.m6792getMaxWidthimpl(j10));
            iM6792getMaxWidthimpl = iM6794getMinWidthimpl;
        }
        if (!Constraints.m6787getHasBoundedHeightimpl(j10) || this.direction == Direction.Horizontal) {
            int iM6793getMinHeightimpl = Constraints.m6793getMinHeightimpl(j10);
            iM6791getMaxHeightimpl = Constraints.m6791getMaxHeightimpl(j10);
            iC = iM6793getMinHeightimpl;
        } else {
            iC = h.c(Math.round(Constraints.m6791getMaxHeightimpl(j10) * this.fraction), Constraints.m6793getMinHeightimpl(j10), Constraints.m6791getMaxHeightimpl(j10));
            iM6791getMaxHeightimpl = iC;
        }
        Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(ConstraintsKt.Constraints(iM6794getMinWidthimpl, iM6792getMaxWidthimpl, iC, iM6791getMaxHeightimpl));
        return MeasureScope.layout$default(measureScope, placeableMo5543measureBRTryo0.getWidth(), placeableMo5543measureBRTryo0.getHeight(), null, new FillNode$measure$1(placeableMo5543measureBRTryo0), 4, null);
    }

    public final void setDirection(Direction direction) {
        this.direction = direction;
    }

    public final void setFraction(float f) {
        this.fraction = f;
    }
}

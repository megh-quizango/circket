package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class UnspecifiedConstraintsNode extends Modifier.Node implements LayoutModifierNode {
    private float minHeight;
    private float minWidth;

    public /* synthetic */ UnspecifiedConstraintsNode(float f, float f8, k kVar) {
        this(f, f8);
    }

    /* JADX INFO: renamed from: getMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m757getMinHeightD9Ej5fM() {
        return this.minHeight;
    }

    /* JADX INFO: renamed from: getMinWidth-D9Ej5fM, reason: not valid java name */
    public final float m758getMinWidthD9Ej5fM() {
        return this.minWidth;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i10) {
        int iMaxIntrinsicHeight = intrinsicMeasurable.maxIntrinsicHeight(i10);
        int iMo368roundToPx0680j_4 = !Dp.m6844equalsimpl0(this.minHeight, Dp.Companion.m6859getUnspecifiedD9Ej5fM()) ? intrinsicMeasureScope.mo368roundToPx0680j_4(this.minHeight) : 0;
        return iMaxIntrinsicHeight < iMo368roundToPx0680j_4 ? iMo368roundToPx0680j_4 : iMaxIntrinsicHeight;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i10) {
        int iMaxIntrinsicWidth = intrinsicMeasurable.maxIntrinsicWidth(i10);
        int iMo368roundToPx0680j_4 = !Dp.m6844equalsimpl0(this.minWidth, Dp.Companion.m6859getUnspecifiedD9Ej5fM()) ? intrinsicMeasureScope.mo368roundToPx0680j_4(this.minWidth) : 0;
        return iMaxIntrinsicWidth < iMo368roundToPx0680j_4 ? iMo368roundToPx0680j_4 : iMaxIntrinsicWidth;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo82measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j10) {
        int iM6794getMinWidthimpl;
        float f = this.minWidth;
        Dp.Companion companion = Dp.Companion;
        int iM6793getMinHeightimpl = 0;
        if (Dp.m6844equalsimpl0(f, companion.m6859getUnspecifiedD9Ej5fM()) || Constraints.m6794getMinWidthimpl(j10) != 0) {
            iM6794getMinWidthimpl = Constraints.m6794getMinWidthimpl(j10);
        } else {
            iM6794getMinWidthimpl = measureScope.mo368roundToPx0680j_4(this.minWidth);
            int iM6792getMaxWidthimpl = Constraints.m6792getMaxWidthimpl(j10);
            if (iM6794getMinWidthimpl > iM6792getMaxWidthimpl) {
                iM6794getMinWidthimpl = iM6792getMaxWidthimpl;
            }
            if (iM6794getMinWidthimpl < 0) {
                iM6794getMinWidthimpl = 0;
            }
        }
        int iM6792getMaxWidthimpl2 = Constraints.m6792getMaxWidthimpl(j10);
        if (Dp.m6844equalsimpl0(this.minHeight, companion.m6859getUnspecifiedD9Ej5fM()) || Constraints.m6793getMinHeightimpl(j10) != 0) {
            iM6793getMinHeightimpl = Constraints.m6793getMinHeightimpl(j10);
        } else {
            int iMo368roundToPx0680j_4 = measureScope.mo368roundToPx0680j_4(this.minHeight);
            int iM6791getMaxHeightimpl = Constraints.m6791getMaxHeightimpl(j10);
            if (iMo368roundToPx0680j_4 > iM6791getMaxHeightimpl) {
                iMo368roundToPx0680j_4 = iM6791getMaxHeightimpl;
            }
            if (iMo368roundToPx0680j_4 >= 0) {
                iM6793getMinHeightimpl = iMo368roundToPx0680j_4;
            }
        }
        Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(ConstraintsKt.Constraints(iM6794getMinWidthimpl, iM6792getMaxWidthimpl2, iM6793getMinHeightimpl, Constraints.m6791getMaxHeightimpl(j10)));
        return MeasureScope.layout$default(measureScope, placeableMo5543measureBRTryo0.getWidth(), placeableMo5543measureBRTryo0.getHeight(), null, new UnspecifiedConstraintsNode$measure$1(placeableMo5543measureBRTryo0), 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i10) {
        int iMinIntrinsicHeight = intrinsicMeasurable.minIntrinsicHeight(i10);
        int iMo368roundToPx0680j_4 = !Dp.m6844equalsimpl0(this.minHeight, Dp.Companion.m6859getUnspecifiedD9Ej5fM()) ? intrinsicMeasureScope.mo368roundToPx0680j_4(this.minHeight) : 0;
        return iMinIntrinsicHeight < iMo368roundToPx0680j_4 ? iMo368roundToPx0680j_4 : iMinIntrinsicHeight;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i10) {
        int iMinIntrinsicWidth = intrinsicMeasurable.minIntrinsicWidth(i10);
        int iMo368roundToPx0680j_4 = !Dp.m6844equalsimpl0(this.minWidth, Dp.Companion.m6859getUnspecifiedD9Ej5fM()) ? intrinsicMeasureScope.mo368roundToPx0680j_4(this.minWidth) : 0;
        return iMinIntrinsicWidth < iMo368roundToPx0680j_4 ? iMo368roundToPx0680j_4 : iMinIntrinsicWidth;
    }

    /* JADX INFO: renamed from: setMinHeight-0680j_4, reason: not valid java name */
    public final void m759setMinHeight0680j_4(float f) {
        this.minHeight = f;
    }

    /* JADX INFO: renamed from: setMinWidth-0680j_4, reason: not valid java name */
    public final void m760setMinWidth0680j_4(float f) {
        this.minWidth = f;
    }

    public /* synthetic */ UnspecifiedConstraintsNode(float f, float f8, int i10, k kVar) {
        this((i10 & 1) != 0 ? Dp.Companion.m6859getUnspecifiedD9Ej5fM() : f, (i10 & 2) != 0 ? Dp.Companion.m6859getUnspecifiedD9Ej5fM() : f8, null);
    }

    private UnspecifiedConstraintsNode(float f, float f8) {
        this.minWidth = f;
        this.minHeight = f8;
    }
}

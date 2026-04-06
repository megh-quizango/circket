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
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class AspectRatioNode extends Modifier.Node implements LayoutModifierNode {
    private float aspectRatio;
    private boolean matchHeightConstraintsFirst;

    public AspectRatioNode(float f, boolean z10) {
        this.aspectRatio = f;
        this.matchHeightConstraintsFirst = z10;
    }

    /* JADX INFO: renamed from: findSize-ToXhtMw, reason: not valid java name */
    private final long m590findSizeToXhtMw(long j10) {
        if (this.matchHeightConstraintsFirst) {
            long jM592tryMaxHeightJN0ABg$default = m592tryMaxHeightJN0ABg$default(this, j10, false, 1, null);
            IntSize.Companion companion = IntSize.Companion;
            if (!IntSize.m7008equalsimpl0(jM592tryMaxHeightJN0ABg$default, companion.m7015getZeroYbymL2g())) {
                return jM592tryMaxHeightJN0ABg$default;
            }
            long jM594tryMaxWidthJN0ABg$default = m594tryMaxWidthJN0ABg$default(this, j10, false, 1, null);
            if (!IntSize.m7008equalsimpl0(jM594tryMaxWidthJN0ABg$default, companion.m7015getZeroYbymL2g())) {
                return jM594tryMaxWidthJN0ABg$default;
            }
            long jM596tryMinHeightJN0ABg$default = m596tryMinHeightJN0ABg$default(this, j10, false, 1, null);
            if (!IntSize.m7008equalsimpl0(jM596tryMinHeightJN0ABg$default, companion.m7015getZeroYbymL2g())) {
                return jM596tryMinHeightJN0ABg$default;
            }
            long jM598tryMinWidthJN0ABg$default = m598tryMinWidthJN0ABg$default(this, j10, false, 1, null);
            if (!IntSize.m7008equalsimpl0(jM598tryMinWidthJN0ABg$default, companion.m7015getZeroYbymL2g())) {
                return jM598tryMinWidthJN0ABg$default;
            }
            long jM591tryMaxHeightJN0ABg = m591tryMaxHeightJN0ABg(j10, false);
            if (!IntSize.m7008equalsimpl0(jM591tryMaxHeightJN0ABg, companion.m7015getZeroYbymL2g())) {
                return jM591tryMaxHeightJN0ABg;
            }
            long jM593tryMaxWidthJN0ABg = m593tryMaxWidthJN0ABg(j10, false);
            if (!IntSize.m7008equalsimpl0(jM593tryMaxWidthJN0ABg, companion.m7015getZeroYbymL2g())) {
                return jM593tryMaxWidthJN0ABg;
            }
            long jM595tryMinHeightJN0ABg = m595tryMinHeightJN0ABg(j10, false);
            if (!IntSize.m7008equalsimpl0(jM595tryMinHeightJN0ABg, companion.m7015getZeroYbymL2g())) {
                return jM595tryMinHeightJN0ABg;
            }
            long jM597tryMinWidthJN0ABg = m597tryMinWidthJN0ABg(j10, false);
            if (!IntSize.m7008equalsimpl0(jM597tryMinWidthJN0ABg, companion.m7015getZeroYbymL2g())) {
                return jM597tryMinWidthJN0ABg;
            }
        } else {
            long jM594tryMaxWidthJN0ABg$default2 = m594tryMaxWidthJN0ABg$default(this, j10, false, 1, null);
            IntSize.Companion companion2 = IntSize.Companion;
            if (!IntSize.m7008equalsimpl0(jM594tryMaxWidthJN0ABg$default2, companion2.m7015getZeroYbymL2g())) {
                return jM594tryMaxWidthJN0ABg$default2;
            }
            long jM592tryMaxHeightJN0ABg$default2 = m592tryMaxHeightJN0ABg$default(this, j10, false, 1, null);
            if (!IntSize.m7008equalsimpl0(jM592tryMaxHeightJN0ABg$default2, companion2.m7015getZeroYbymL2g())) {
                return jM592tryMaxHeightJN0ABg$default2;
            }
            long jM598tryMinWidthJN0ABg$default2 = m598tryMinWidthJN0ABg$default(this, j10, false, 1, null);
            if (!IntSize.m7008equalsimpl0(jM598tryMinWidthJN0ABg$default2, companion2.m7015getZeroYbymL2g())) {
                return jM598tryMinWidthJN0ABg$default2;
            }
            long jM596tryMinHeightJN0ABg$default2 = m596tryMinHeightJN0ABg$default(this, j10, false, 1, null);
            if (!IntSize.m7008equalsimpl0(jM596tryMinHeightJN0ABg$default2, companion2.m7015getZeroYbymL2g())) {
                return jM596tryMinHeightJN0ABg$default2;
            }
            long jM593tryMaxWidthJN0ABg2 = m593tryMaxWidthJN0ABg(j10, false);
            if (!IntSize.m7008equalsimpl0(jM593tryMaxWidthJN0ABg2, companion2.m7015getZeroYbymL2g())) {
                return jM593tryMaxWidthJN0ABg2;
            }
            long jM591tryMaxHeightJN0ABg2 = m591tryMaxHeightJN0ABg(j10, false);
            if (!IntSize.m7008equalsimpl0(jM591tryMaxHeightJN0ABg2, companion2.m7015getZeroYbymL2g())) {
                return jM591tryMaxHeightJN0ABg2;
            }
            long jM597tryMinWidthJN0ABg2 = m597tryMinWidthJN0ABg(j10, false);
            if (!IntSize.m7008equalsimpl0(jM597tryMinWidthJN0ABg2, companion2.m7015getZeroYbymL2g())) {
                return jM597tryMinWidthJN0ABg2;
            }
            long jM595tryMinHeightJN0ABg2 = m595tryMinHeightJN0ABg(j10, false);
            if (!IntSize.m7008equalsimpl0(jM595tryMinHeightJN0ABg2, companion2.m7015getZeroYbymL2g())) {
                return jM595tryMinHeightJN0ABg2;
            }
        }
        return IntSize.Companion.m7015getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMaxHeight-JN-0ABg, reason: not valid java name */
    private final long m591tryMaxHeightJN0ABg(long j10, boolean z10) {
        int iRound;
        int iM6791getMaxHeightimpl = Constraints.m6791getMaxHeightimpl(j10);
        if (iM6791getMaxHeightimpl != Integer.MAX_VALUE && (iRound = Math.round(iM6791getMaxHeightimpl * this.aspectRatio)) > 0) {
            long jIntSize = IntSizeKt.IntSize(iRound, iM6791getMaxHeightimpl);
            if (!z10 || ConstraintsKt.m6810isSatisfiedBy4WqzIAM(j10, jIntSize)) {
                return jIntSize;
            }
        }
        return IntSize.Companion.m7015getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMaxHeight-JN-0ABg$default, reason: not valid java name */
    public static /* synthetic */ long m592tryMaxHeightJN0ABg$default(AspectRatioNode aspectRatioNode, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return aspectRatioNode.m591tryMaxHeightJN0ABg(j10, z10);
    }

    /* JADX INFO: renamed from: tryMaxWidth-JN-0ABg, reason: not valid java name */
    private final long m593tryMaxWidthJN0ABg(long j10, boolean z10) {
        int iRound;
        int iM6792getMaxWidthimpl = Constraints.m6792getMaxWidthimpl(j10);
        if (iM6792getMaxWidthimpl != Integer.MAX_VALUE && (iRound = Math.round(iM6792getMaxWidthimpl / this.aspectRatio)) > 0) {
            long jIntSize = IntSizeKt.IntSize(iM6792getMaxWidthimpl, iRound);
            if (!z10 || ConstraintsKt.m6810isSatisfiedBy4WqzIAM(j10, jIntSize)) {
                return jIntSize;
            }
        }
        return IntSize.Companion.m7015getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMaxWidth-JN-0ABg$default, reason: not valid java name */
    public static /* synthetic */ long m594tryMaxWidthJN0ABg$default(AspectRatioNode aspectRatioNode, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return aspectRatioNode.m593tryMaxWidthJN0ABg(j10, z10);
    }

    /* JADX INFO: renamed from: tryMinHeight-JN-0ABg, reason: not valid java name */
    private final long m595tryMinHeightJN0ABg(long j10, boolean z10) {
        int iM6793getMinHeightimpl = Constraints.m6793getMinHeightimpl(j10);
        int iRound = Math.round(iM6793getMinHeightimpl * this.aspectRatio);
        if (iRound > 0) {
            long jIntSize = IntSizeKt.IntSize(iRound, iM6793getMinHeightimpl);
            if (!z10 || ConstraintsKt.m6810isSatisfiedBy4WqzIAM(j10, jIntSize)) {
                return jIntSize;
            }
        }
        return IntSize.Companion.m7015getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMinHeight-JN-0ABg$default, reason: not valid java name */
    public static /* synthetic */ long m596tryMinHeightJN0ABg$default(AspectRatioNode aspectRatioNode, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return aspectRatioNode.m595tryMinHeightJN0ABg(j10, z10);
    }

    /* JADX INFO: renamed from: tryMinWidth-JN-0ABg, reason: not valid java name */
    private final long m597tryMinWidthJN0ABg(long j10, boolean z10) {
        int iM6794getMinWidthimpl = Constraints.m6794getMinWidthimpl(j10);
        int iRound = Math.round(iM6794getMinWidthimpl / this.aspectRatio);
        if (iRound > 0) {
            long jIntSize = IntSizeKt.IntSize(iM6794getMinWidthimpl, iRound);
            if (!z10 || ConstraintsKt.m6810isSatisfiedBy4WqzIAM(j10, jIntSize)) {
                return jIntSize;
            }
        }
        return IntSize.Companion.m7015getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMinWidth-JN-0ABg$default, reason: not valid java name */
    public static /* synthetic */ long m598tryMinWidthJN0ABg$default(AspectRatioNode aspectRatioNode, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return aspectRatioNode.m597tryMinWidthJN0ABg(j10, z10);
    }

    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    public final boolean getMatchHeightConstraintsFirst() {
        return this.matchHeightConstraintsFirst;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i10) {
        return i10 != Integer.MAX_VALUE ? Math.round(i10 / this.aspectRatio) : intrinsicMeasurable.maxIntrinsicHeight(i10);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i10) {
        return i10 != Integer.MAX_VALUE ? Math.round(i10 * this.aspectRatio) : intrinsicMeasurable.maxIntrinsicWidth(i10);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo82measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j10) {
        long jM590findSizeToXhtMw = m590findSizeToXhtMw(j10);
        if (!IntSize.m7008equalsimpl0(jM590findSizeToXhtMw, IntSize.Companion.m7015getZeroYbymL2g())) {
            j10 = Constraints.Companion.m6802fixedJhjzzOo(IntSize.m7010getWidthimpl(jM590findSizeToXhtMw), IntSize.m7009getHeightimpl(jM590findSizeToXhtMw));
        }
        Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(j10);
        return MeasureScope.layout$default(measureScope, placeableMo5543measureBRTryo0.getWidth(), placeableMo5543measureBRTryo0.getHeight(), null, new AspectRatioNode$measure$1(placeableMo5543measureBRTryo0), 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i10) {
        return i10 != Integer.MAX_VALUE ? Math.round(i10 / this.aspectRatio) : intrinsicMeasurable.minIntrinsicHeight(i10);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i10) {
        return i10 != Integer.MAX_VALUE ? Math.round(i10 * this.aspectRatio) : intrinsicMeasurable.minIntrinsicWidth(i10);
    }

    public final void setAspectRatio(float f) {
        this.aspectRatio = f;
    }

    public final void setMatchHeightConstraintsFirst(boolean z10) {
        this.matchHeightConstraintsFirst = z10;
    }
}

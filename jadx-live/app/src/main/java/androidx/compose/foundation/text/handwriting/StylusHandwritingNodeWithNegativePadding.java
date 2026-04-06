package androidx.compose.foundation.text.handwriting;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.ConstraintsKt;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class StylusHandwritingNodeWithNegativePadding extends StylusHandwritingNode implements LayoutModifierNode {
    public static final int $stable = 0;

    public StylusHandwritingNodeWithNegativePadding(a aVar) {
        super(aVar);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo82measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j10) {
        int iMo368roundToPx0680j_4 = measureScope.mo368roundToPx0680j_4(StylusHandwritingKt.getHandwritingBoundsVerticalOffset());
        int iMo368roundToPx0680j_42 = measureScope.mo368roundToPx0680j_4(StylusHandwritingKt.getHandwritingBoundsHorizontalOffset());
        int i10 = iMo368roundToPx0680j_42 * 2;
        int i11 = iMo368roundToPx0680j_4 * 2;
        Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(ConstraintsKt.m6811offsetNN6EwU(j10, i10, i11));
        return MeasureScope.layout$default(measureScope, placeableMo5543measureBRTryo0.getWidth() - i10, placeableMo5543measureBRTryo0.getHeight() - i11, null, new StylusHandwritingNodeWithNegativePadding$measure$1(placeableMo5543measureBRTryo0, iMo368roundToPx0680j_42, iMo368roundToPx0680j_4), 4, null);
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public boolean sharePointerInputWithSiblings() {
        return true;
    }
}

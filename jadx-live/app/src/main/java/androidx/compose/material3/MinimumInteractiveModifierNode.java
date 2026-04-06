package androidx.compose.material3;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class MinimumInteractiveModifierNode extends Modifier.Node implements CompositionLocalConsumerModifierNode, LayoutModifierNode {
    public static final int $stable = 0;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo82measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j10) {
        float fM6853unboximpl = ((Dp) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, InteractiveComponentSizeKt.getLocalMinimumInteractiveComponentSize())).m6853unboximpl();
        float f = 0;
        float fM6839constructorimpl = Dp.m6839constructorimpl(f);
        if (fM6853unboximpl < fM6839constructorimpl) {
            fM6853unboximpl = fM6839constructorimpl;
        }
        float fM6839constructorimpl2 = Dp.m6839constructorimpl(fM6853unboximpl);
        Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(j10);
        boolean z10 = isAttached() && !Float.isNaN(fM6839constructorimpl2) && Dp.m6838compareTo0680j_4(fM6839constructorimpl2, Dp.m6839constructorimpl(f)) > 0;
        int iMo368roundToPx0680j_4 = Float.isNaN(fM6839constructorimpl2) ? 0 : measureScope.mo368roundToPx0680j_4(fM6839constructorimpl2);
        int iMax = z10 ? Math.max(placeableMo5543measureBRTryo0.getWidth(), iMo368roundToPx0680j_4) : placeableMo5543measureBRTryo0.getWidth();
        int iMax2 = z10 ? Math.max(placeableMo5543measureBRTryo0.getHeight(), iMo368roundToPx0680j_4) : placeableMo5543measureBRTryo0.getHeight();
        return MeasureScope.layout$default(measureScope, iMax, iMax2, null, new MinimumInteractiveModifierNode$measure$1(iMax, placeableMo5543measureBRTryo0, iMax2), 4, null);
    }
}

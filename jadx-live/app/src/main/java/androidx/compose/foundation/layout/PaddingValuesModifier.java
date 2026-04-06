package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class PaddingValuesModifier extends Modifier.Node implements LayoutModifierNode {
    private PaddingValues paddingValues;

    public PaddingValuesModifier(PaddingValues paddingValues) {
        this.paddingValues = paddingValues;
    }

    public final PaddingValues getPaddingValues() {
        return this.paddingValues;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo82measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j10) {
        float f = 0;
        if (Dp.m6838compareTo0680j_4(this.paddingValues.mo644calculateLeftPaddingu2uoSUM(measureScope.getLayoutDirection()), Dp.m6839constructorimpl(f)) < 0 || Dp.m6838compareTo0680j_4(this.paddingValues.mo646calculateTopPaddingD9Ej5fM(), Dp.m6839constructorimpl(f)) < 0 || Dp.m6838compareTo0680j_4(this.paddingValues.mo645calculateRightPaddingu2uoSUM(measureScope.getLayoutDirection()), Dp.m6839constructorimpl(f)) < 0 || Dp.m6838compareTo0680j_4(this.paddingValues.mo643calculateBottomPaddingD9Ej5fM(), Dp.m6839constructorimpl(f)) < 0) {
            throw new IllegalArgumentException("Padding must be non-negative");
        }
        int iMo368roundToPx0680j_4 = measureScope.mo368roundToPx0680j_4(this.paddingValues.mo645calculateRightPaddingu2uoSUM(measureScope.getLayoutDirection())) + measureScope.mo368roundToPx0680j_4(this.paddingValues.mo644calculateLeftPaddingu2uoSUM(measureScope.getLayoutDirection()));
        int iMo368roundToPx0680j_42 = measureScope.mo368roundToPx0680j_4(this.paddingValues.mo643calculateBottomPaddingD9Ej5fM()) + measureScope.mo368roundToPx0680j_4(this.paddingValues.mo646calculateTopPaddingD9Ej5fM());
        Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(ConstraintsKt.m6811offsetNN6EwU(j10, -iMo368roundToPx0680j_4, -iMo368roundToPx0680j_42));
        return MeasureScope.layout$default(measureScope, ConstraintsKt.m6809constrainWidthK40F9xA(j10, placeableMo5543measureBRTryo0.getWidth() + iMo368roundToPx0680j_4), ConstraintsKt.m6808constrainHeightK40F9xA(j10, placeableMo5543measureBRTryo0.getHeight() + iMo368roundToPx0680j_42), null, new PaddingValuesModifier$measure$2(placeableMo5543measureBRTryo0, measureScope, this), 4, null);
    }

    public final void setPaddingValues(PaddingValues paddingValues) {
        this.paddingValues = paddingValues;
    }
}

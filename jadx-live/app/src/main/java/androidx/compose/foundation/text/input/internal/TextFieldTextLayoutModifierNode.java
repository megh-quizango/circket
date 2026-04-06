package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.TextDelegateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class TextFieldTextLayoutModifierNode extends Modifier.Node implements LayoutModifierNode, GlobalPositionAwareModifierNode, CompositionLocalConsumerModifierNode {
    public static final int $stable = 8;
    private Map<AlignmentLine, Integer> baselineCache;
    private boolean singleLine;
    private TextLayoutState textLayoutState;

    public TextFieldTextLayoutModifierNode(TextLayoutState textLayoutState, TransformedTextFieldState transformedTextFieldState, TextStyle textStyle, boolean z10, s9.e eVar) {
        this.textLayoutState = textLayoutState;
        this.singleLine = z10;
        textLayoutState.setOnTextLayout(eVar);
        TextLayoutState textLayoutState2 = this.textLayoutState;
        boolean z11 = this.singleLine;
        textLayoutState2.updateNonMeasureInputs(transformedTextFieldState, textStyle, z11, !z11);
    }

    private static /* synthetic */ void getBaselineCache$annotations() {
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo82measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j10) {
        TextLayoutResult textLayoutResultM1246layoutWithNewMeasureInputshBUhpc = this.textLayoutState.m1246layoutWithNewMeasureInputshBUhpc(measureScope, measureScope.getLayoutDirection(), (FontFamily.Resolver) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, CompositionLocalsKt.getLocalFontFamilyResolver()), j10);
        Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(Constraints.Companion.m6801fitPrioritizingWidthZbe2FdA(IntSize.m7010getWidthimpl(textLayoutResultM1246layoutWithNewMeasureInputshBUhpc.m6277getSizeYbymL2g()), IntSize.m7010getWidthimpl(textLayoutResultM1246layoutWithNewMeasureInputshBUhpc.m6277getSizeYbymL2g()), IntSize.m7009getHeightimpl(textLayoutResultM1246layoutWithNewMeasureInputshBUhpc.m6277getSizeYbymL2g()), IntSize.m7009getHeightimpl(textLayoutResultM1246layoutWithNewMeasureInputshBUhpc.m6277getSizeYbymL2g())));
        this.textLayoutState.m1247setMinHeightForSingleLineField0680j_4(this.singleLine ? measureScope.mo371toDpu2uoSUM(TextDelegateKt.ceilToIntPx(textLayoutResultM1246layoutWithNewMeasureInputshBUhpc.getLineBottom(0))) : Dp.m6839constructorimpl(0));
        Map<AlignmentLine, Integer> linkedHashMap = this.baselineCache;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>(2);
        }
        linkedHashMap.put(AlignmentLineKt.getFirstBaseline(), Integer.valueOf(Math.round(textLayoutResultM1246layoutWithNewMeasureInputshBUhpc.getFirstBaseline())));
        linkedHashMap.put(AlignmentLineKt.getLastBaseline(), Integer.valueOf(Math.round(textLayoutResultM1246layoutWithNewMeasureInputshBUhpc.getLastBaseline())));
        this.baselineCache = linkedHashMap;
        int iM7010getWidthimpl = IntSize.m7010getWidthimpl(textLayoutResultM1246layoutWithNewMeasureInputshBUhpc.m6277getSizeYbymL2g());
        int iM7009getHeightimpl = IntSize.m7009getHeightimpl(textLayoutResultM1246layoutWithNewMeasureInputshBUhpc.m6277getSizeYbymL2g());
        Map<AlignmentLine, Integer> map = this.baselineCache;
        s.d(map);
        return measureScope.layout(iM7010getWidthimpl, iM7009getHeightimpl, map, new TextFieldTextLayoutModifierNode$measure$1(placeableMo5543measureBRTryo0));
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public void onGloballyPositioned(LayoutCoordinates layoutCoordinates) {
        this.textLayoutState.setTextLayoutNodeCoordinates(layoutCoordinates);
    }

    public final void updateNode(TextLayoutState textLayoutState, TransformedTextFieldState transformedTextFieldState, TextStyle textStyle, boolean z10, s9.e eVar) {
        this.textLayoutState = textLayoutState;
        textLayoutState.setOnTextLayout(eVar);
        this.singleLine = z10;
        this.textLayoutState.updateNonMeasureInputs(transformedTextFieldState, textStyle, z10, !z10);
    }
}

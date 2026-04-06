package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class PaddingNode extends Modifier.Node implements LayoutModifierNode {
    private float bottom;
    private float end;
    private boolean rtlAware;
    private float start;
    private float top;

    public /* synthetic */ PaddingNode(float f, float f8, float f10, float f11, boolean z10, k kVar) {
        this(f, f8, f10, f11, z10);
    }

    /* JADX INFO: renamed from: getBottom-D9Ej5fM, reason: not valid java name */
    public final float m698getBottomD9Ej5fM() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: getEnd-D9Ej5fM, reason: not valid java name */
    public final float m699getEndD9Ej5fM() {
        return this.end;
    }

    public final boolean getRtlAware() {
        return this.rtlAware;
    }

    /* JADX INFO: renamed from: getStart-D9Ej5fM, reason: not valid java name */
    public final float m700getStartD9Ej5fM() {
        return this.start;
    }

    /* JADX INFO: renamed from: getTop-D9Ej5fM, reason: not valid java name */
    public final float m701getTopD9Ej5fM() {
        return this.top;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo82measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j10) {
        int iMo368roundToPx0680j_4 = measureScope.mo368roundToPx0680j_4(this.end) + measureScope.mo368roundToPx0680j_4(this.start);
        int iMo368roundToPx0680j_42 = measureScope.mo368roundToPx0680j_4(this.bottom) + measureScope.mo368roundToPx0680j_4(this.top);
        Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(ConstraintsKt.m6811offsetNN6EwU(j10, -iMo368roundToPx0680j_4, -iMo368roundToPx0680j_42));
        return MeasureScope.layout$default(measureScope, ConstraintsKt.m6809constrainWidthK40F9xA(j10, placeableMo5543measureBRTryo0.getWidth() + iMo368roundToPx0680j_4), ConstraintsKt.m6808constrainHeightK40F9xA(j10, placeableMo5543measureBRTryo0.getHeight() + iMo368roundToPx0680j_42), null, new PaddingNode$measure$1(this, placeableMo5543measureBRTryo0, measureScope), 4, null);
    }

    /* JADX INFO: renamed from: setBottom-0680j_4, reason: not valid java name */
    public final void m702setBottom0680j_4(float f) {
        this.bottom = f;
    }

    /* JADX INFO: renamed from: setEnd-0680j_4, reason: not valid java name */
    public final void m703setEnd0680j_4(float f) {
        this.end = f;
    }

    public final void setRtlAware(boolean z10) {
        this.rtlAware = z10;
    }

    /* JADX INFO: renamed from: setStart-0680j_4, reason: not valid java name */
    public final void m704setStart0680j_4(float f) {
        this.start = f;
    }

    /* JADX INFO: renamed from: setTop-0680j_4, reason: not valid java name */
    public final void m705setTop0680j_4(float f) {
        this.top = f;
    }

    private PaddingNode(float f, float f8, float f10, float f11, boolean z10) {
        this.start = f;
        this.top = f8;
        this.end = f10;
        this.bottom = f11;
        this.rtlAware = z10;
    }

    public /* synthetic */ PaddingNode(float f, float f8, float f10, float f11, boolean z10, int i10, k kVar) {
        this((i10 & 1) != 0 ? Dp.m6839constructorimpl(0) : f, (i10 & 2) != 0 ? Dp.m6839constructorimpl(0) : f8, (i10 & 4) != 0 ? Dp.m6839constructorimpl(0) : f10, (i10 & 8) != 0 ? Dp.m6839constructorimpl(0) : f11, z10, null);
    }
}

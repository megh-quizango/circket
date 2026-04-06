package androidx.compose.ui.draw;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.InlineClassHelperKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.ScaleFactorKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class PainterNode extends Modifier.Node implements LayoutModifierNode, DrawModifierNode {
    private Alignment alignment;
    private float alpha;
    private ColorFilter colorFilter;
    private ContentScale contentScale;
    private Painter painter;
    private boolean sizeToIntrinsics;

    public /* synthetic */ PainterNode(Painter painter, boolean z10, Alignment alignment, ContentScale contentScale, float f, ColorFilter colorFilter, int i10, k kVar) {
        this(painter, z10, (i10 & 4) != 0 ? Alignment.Companion.getCenter() : alignment, (i10 & 8) != 0 ? ContentScale.Companion.getInside() : contentScale, (i10 & 16) != 0 ? 1.0f : f, (i10 & 32) != 0 ? null : colorFilter);
    }

    /* JADX INFO: renamed from: calculateScaledSize-E7KxVPU, reason: not valid java name */
    private final long m3719calculateScaledSizeE7KxVPU(long j10) {
        if (!getUseIntrinsicSize()) {
            return j10;
        }
        long jM3948constructorimpl = Size.m3948constructorimpl((((long) Float.floatToRawIntBits(!m3721hasSpecifiedAndFiniteWidthuvyYCjk(this.painter.mo4820getIntrinsicSizeNHjbRc()) ? Float.intBitsToFloat((int) (j10 >> 32)) : Float.intBitsToFloat((int) (this.painter.mo4820getIntrinsicSizeNHjbRc() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(!m3720hasSpecifiedAndFiniteHeightuvyYCjk(this.painter.mo4820getIntrinsicSizeNHjbRc()) ? Float.intBitsToFloat((int) (j10 & 4294967295L)) : Float.intBitsToFloat((int) (this.painter.mo4820getIntrinsicSizeNHjbRc() & 4294967295L)))) & 4294967295L));
        return (Float.intBitsToFloat((int) (j10 >> 32)) == 0.0f || Float.intBitsToFloat((int) (j10 & 4294967295L)) == 0.0f) ? Size.Companion.m3966getZeroNHjbRc() : ScaleFactorKt.m5651timesUQTWf7w(jM3948constructorimpl, this.contentScale.mo5536computeScaleFactorH7hwNQA(jM3948constructorimpl, j10));
    }

    private final boolean getUseIntrinsicSize() {
        return this.sizeToIntrinsics && this.painter.mo4820getIntrinsicSizeNHjbRc() != InlineClassHelperKt.UnspecifiedPackedFloats;
    }

    /* JADX INFO: renamed from: hasSpecifiedAndFiniteHeight-uvyYCjk, reason: not valid java name */
    private final boolean m3720hasSpecifiedAndFiniteHeightuvyYCjk(long j10) {
        return !Size.m3953equalsimpl0(j10, Size.Companion.m3965getUnspecifiedNHjbRc()) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L))) & Integer.MAX_VALUE) < 2139095040;
    }

    /* JADX INFO: renamed from: hasSpecifiedAndFiniteWidth-uvyYCjk, reason: not valid java name */
    private final boolean m3721hasSpecifiedAndFiniteWidthuvyYCjk(long j10) {
        return !Size.m3953equalsimpl0(j10, Size.Companion.m3965getUnspecifiedNHjbRc()) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 >> 32))) & Integer.MAX_VALUE) < 2139095040;
    }

    /* JADX INFO: renamed from: modifyConstraints-ZezNO4M, reason: not valid java name */
    private final long m3722modifyConstraintsZezNO4M(long j10) {
        boolean z10 = false;
        boolean z11 = Constraints.m6788getHasBoundedWidthimpl(j10) && Constraints.m6787getHasBoundedHeightimpl(j10);
        if (Constraints.m6790getHasFixedWidthimpl(j10) && Constraints.m6789getHasFixedHeightimpl(j10)) {
            z10 = true;
        }
        if ((!getUseIntrinsicSize() && z11) || z10) {
            return Constraints.m6782copyZbe2FdA$default(j10, Constraints.m6792getMaxWidthimpl(j10), 0, Constraints.m6791getMaxHeightimpl(j10), 0, 10, null);
        }
        long jMo4820getIntrinsicSizeNHjbRc = this.painter.mo4820getIntrinsicSizeNHjbRc();
        int iRound = m3721hasSpecifiedAndFiniteWidthuvyYCjk(jMo4820getIntrinsicSizeNHjbRc) ? Math.round(Float.intBitsToFloat((int) (jMo4820getIntrinsicSizeNHjbRc >> 32))) : Constraints.m6794getMinWidthimpl(j10);
        int iRound2 = m3720hasSpecifiedAndFiniteHeightuvyYCjk(jMo4820getIntrinsicSizeNHjbRc) ? Math.round(Float.intBitsToFloat((int) (jMo4820getIntrinsicSizeNHjbRc & 4294967295L))) : Constraints.m6793getMinHeightimpl(j10);
        long jM3719calculateScaledSizeE7KxVPU = m3719calculateScaledSizeE7KxVPU(Size.m3948constructorimpl((((long) Float.floatToRawIntBits(ConstraintsKt.m6808constrainHeightK40F9xA(j10, iRound2))) & 4294967295L) | (((long) Float.floatToRawIntBits(ConstraintsKt.m6809constrainWidthK40F9xA(j10, iRound))) << 32)));
        return Constraints.m6782copyZbe2FdA$default(j10, ConstraintsKt.m6809constrainWidthK40F9xA(j10, Math.round(Float.intBitsToFloat((int) (jM3719calculateScaledSizeE7KxVPU >> 32)))), 0, ConstraintsKt.m6808constrainHeightK40F9xA(j10, Math.round(Float.intBitsToFloat((int) (jM3719calculateScaledSizeE7KxVPU & 4294967295L)))), 0, 10, null);
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(ContentDrawScope contentDrawScope) {
        long jMo4820getIntrinsicSizeNHjbRc = this.painter.mo4820getIntrinsicSizeNHjbRc();
        float fIntBitsToFloat = m3721hasSpecifiedAndFiniteWidthuvyYCjk(jMo4820getIntrinsicSizeNHjbRc) ? Float.intBitsToFloat((int) (jMo4820getIntrinsicSizeNHjbRc >> 32)) : Float.intBitsToFloat((int) (contentDrawScope.mo4700getSizeNHjbRc() >> 32));
        long jM3948constructorimpl = Size.m3948constructorimpl((((long) Float.floatToRawIntBits(m3720hasSpecifiedAndFiniteHeightuvyYCjk(jMo4820getIntrinsicSizeNHjbRc) ? Float.intBitsToFloat((int) (jMo4820getIntrinsicSizeNHjbRc & 4294967295L)) : Float.intBitsToFloat((int) (contentDrawScope.mo4700getSizeNHjbRc() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32));
        long jM3966getZeroNHjbRc = (Float.intBitsToFloat((int) (contentDrawScope.mo4700getSizeNHjbRc() >> 32)) == 0.0f || Float.intBitsToFloat((int) (contentDrawScope.mo4700getSizeNHjbRc() & 4294967295L)) == 0.0f) ? Size.Companion.m3966getZeroNHjbRc() : ScaleFactorKt.m5651timesUQTWf7w(jM3948constructorimpl, this.contentScale.mo5536computeScaleFactorH7hwNQA(jM3948constructorimpl, contentDrawScope.mo4700getSizeNHjbRc()));
        long jMo3605alignKFBX0sM = this.alignment.mo3605alignKFBX0sM(IntSize.m7005constructorimpl((((long) Math.round(Float.intBitsToFloat((int) (jM3966getZeroNHjbRc & 4294967295L)))) & 4294967295L) | (((long) Math.round(Float.intBitsToFloat((int) (jM3966getZeroNHjbRc >> 32)))) << 32)), IntSize.m7005constructorimpl((((long) Math.round(Float.intBitsToFloat((int) (contentDrawScope.mo4700getSizeNHjbRc() >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (contentDrawScope.mo4700getSizeNHjbRc() & 4294967295L)))) & 4294967295L)), contentDrawScope.getLayoutDirection());
        float fM6967getXimpl = IntOffset.m6967getXimpl(jMo3605alignKFBX0sM);
        float fM6968getYimpl = IntOffset.m6968getYimpl(jMo3605alignKFBX0sM);
        contentDrawScope.getDrawContext().getTransform().translate(fM6967getXimpl, fM6968getYimpl);
        try {
            this.painter.m4826drawx_KDEd0(contentDrawScope, jM3966getZeroNHjbRc, this.alpha, this.colorFilter);
            contentDrawScope.getDrawContext().getTransform().translate(-fM6967getXimpl, -fM6968getYimpl);
            contentDrawScope.drawContent();
        } catch (Throwable th) {
            contentDrawScope.getDrawContext().getTransform().translate(-fM6967getXimpl, -fM6968getYimpl);
            throw th;
        }
    }

    public final Alignment getAlignment() {
        return this.alignment;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final ColorFilter getColorFilter() {
        return this.colorFilter;
    }

    public final ContentScale getContentScale() {
        return this.contentScale;
    }

    public final Painter getPainter() {
        return this.painter;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    public final boolean getSizeToIntrinsics() {
        return this.sizeToIntrinsics;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i10) {
        if (!getUseIntrinsicSize()) {
            return intrinsicMeasurable.maxIntrinsicHeight(i10);
        }
        long jM3722modifyConstraintsZezNO4M = m3722modifyConstraintsZezNO4M(ConstraintsKt.Constraints$default(0, i10, 0, 0, 13, null));
        return Math.max(Constraints.m6793getMinHeightimpl(jM3722modifyConstraintsZezNO4M), intrinsicMeasurable.maxIntrinsicHeight(i10));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i10) {
        if (!getUseIntrinsicSize()) {
            return intrinsicMeasurable.maxIntrinsicWidth(i10);
        }
        long jM3722modifyConstraintsZezNO4M = m3722modifyConstraintsZezNO4M(ConstraintsKt.Constraints$default(0, 0, 0, i10, 7, null));
        return Math.max(Constraints.m6794getMinWidthimpl(jM3722modifyConstraintsZezNO4M), intrinsicMeasurable.maxIntrinsicWidth(i10));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo82measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j10) {
        Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(m3722modifyConstraintsZezNO4M(j10));
        return MeasureScope.layout$default(measureScope, placeableMo5543measureBRTryo0.getWidth(), placeableMo5543measureBRTryo0.getHeight(), null, new PainterNode$measure$1(placeableMo5543measureBRTryo0), 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i10) {
        if (!getUseIntrinsicSize()) {
            return intrinsicMeasurable.minIntrinsicHeight(i10);
        }
        long jM3722modifyConstraintsZezNO4M = m3722modifyConstraintsZezNO4M(ConstraintsKt.Constraints$default(0, i10, 0, 0, 13, null));
        return Math.max(Constraints.m6793getMinHeightimpl(jM3722modifyConstraintsZezNO4M), intrinsicMeasurable.minIntrinsicHeight(i10));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i10) {
        if (!getUseIntrinsicSize()) {
            return intrinsicMeasurable.minIntrinsicWidth(i10);
        }
        long jM3722modifyConstraintsZezNO4M = m3722modifyConstraintsZezNO4M(ConstraintsKt.Constraints$default(0, 0, 0, i10, 7, null));
        return Math.max(Constraints.m6794getMinWidthimpl(jM3722modifyConstraintsZezNO4M), intrinsicMeasurable.minIntrinsicWidth(i10));
    }

    public final void setAlignment(Alignment alignment) {
        this.alignment = alignment;
    }

    public final void setAlpha(float f) {
        this.alpha = f;
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        this.colorFilter = colorFilter;
    }

    public final void setContentScale(ContentScale contentScale) {
        this.contentScale = contentScale;
    }

    public final void setPainter(Painter painter) {
        this.painter = painter;
    }

    public final void setSizeToIntrinsics(boolean z10) {
        this.sizeToIntrinsics = z10;
    }

    public String toString() {
        return "PainterModifier(painter=" + this.painter + ", sizeToIntrinsics=" + this.sizeToIntrinsics + ", alignment=" + this.alignment + ", alpha=" + this.alpha + ", colorFilter=" + this.colorFilter + ')';
    }

    public PainterNode(Painter painter, boolean z10, Alignment alignment, ContentScale contentScale, float f, ColorFilter colorFilter) {
        this.painter = painter;
        this.sizeToIntrinsics = z10;
        this.alignment = alignment;
        this.contentScale = contentScale;
        this.alpha = f;
        this.colorFilter = colorFilter;
    }
}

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
final class SizeNode extends Modifier.Node implements LayoutModifierNode {
    private boolean enforceIncoming;
    private float maxHeight;
    private float maxWidth;
    private float minHeight;
    private float minWidth;

    public /* synthetic */ SizeNode(float f, float f8, float f10, float f11, boolean z10, k kVar) {
        this(f, f8, f10, f11, z10);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /* JADX INFO: renamed from: getTargetConstraints-OenEA2s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final long m746getTargetConstraintsOenEA2s(androidx.compose.ui.unit.Density r8) {
        /*
            r7 = this;
            float r0 = r7.maxWidth
            androidx.compose.ui.unit.Dp$Companion r1 = androidx.compose.ui.unit.Dp.Companion
            float r2 = r1.m6859getUnspecifiedD9Ej5fM()
            boolean r0 = androidx.compose.ui.unit.Dp.m6844equalsimpl0(r0, r2)
            r2 = 2147483647(0x7fffffff, float:NaN)
            r3 = 0
            if (r0 != 0) goto L1c
            float r0 = r7.maxWidth
            int r0 = r8.mo368roundToPx0680j_4(r0)
            if (r0 >= 0) goto L1d
            r0 = r3
            goto L1d
        L1c:
            r0 = r2
        L1d:
            float r4 = r7.maxHeight
            float r5 = r1.m6859getUnspecifiedD9Ej5fM()
            boolean r4 = androidx.compose.ui.unit.Dp.m6844equalsimpl0(r4, r5)
            if (r4 != 0) goto L33
            float r4 = r7.maxHeight
            int r4 = r8.mo368roundToPx0680j_4(r4)
            if (r4 >= 0) goto L34
            r4 = r3
            goto L34
        L33:
            r4 = r2
        L34:
            float r5 = r7.minWidth
            float r6 = r1.m6859getUnspecifiedD9Ej5fM()
            boolean r5 = androidx.compose.ui.unit.Dp.m6844equalsimpl0(r5, r6)
            if (r5 != 0) goto L4f
            float r5 = r7.minWidth
            int r5 = r8.mo368roundToPx0680j_4(r5)
            if (r5 <= r0) goto L49
            r5 = r0
        L49:
            if (r5 >= 0) goto L4c
            r5 = r3
        L4c:
            if (r5 == r2) goto L4f
            goto L50
        L4f:
            r5 = r3
        L50:
            float r6 = r7.minHeight
            float r1 = r1.m6859getUnspecifiedD9Ej5fM()
            boolean r1 = androidx.compose.ui.unit.Dp.m6844equalsimpl0(r6, r1)
            if (r1 != 0) goto L6b
            float r1 = r7.minHeight
            int r8 = r8.mo368roundToPx0680j_4(r1)
            if (r8 <= r4) goto L65
            r8 = r4
        L65:
            if (r8 >= 0) goto L68
            r8 = r3
        L68:
            if (r8 == r2) goto L6b
            r3 = r8
        L6b:
            long r0 = androidx.compose.ui.unit.ConstraintsKt.Constraints(r5, r0, r3, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.SizeNode.m746getTargetConstraintsOenEA2s(androidx.compose.ui.unit.Density):long");
    }

    public final boolean getEnforceIncoming() {
        return this.enforceIncoming;
    }

    /* JADX INFO: renamed from: getMaxHeight-D9Ej5fM, reason: not valid java name */
    public final float m747getMaxHeightD9Ej5fM() {
        return this.maxHeight;
    }

    /* JADX INFO: renamed from: getMaxWidth-D9Ej5fM, reason: not valid java name */
    public final float m748getMaxWidthD9Ej5fM() {
        return this.maxWidth;
    }

    /* JADX INFO: renamed from: getMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m749getMinHeightD9Ej5fM() {
        return this.minHeight;
    }

    /* JADX INFO: renamed from: getMinWidth-D9Ej5fM, reason: not valid java name */
    public final float m750getMinWidthD9Ej5fM() {
        return this.minWidth;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i10) {
        long jM746getTargetConstraintsOenEA2s = m746getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        return Constraints.m6789getHasFixedHeightimpl(jM746getTargetConstraintsOenEA2s) ? Constraints.m6791getMaxHeightimpl(jM746getTargetConstraintsOenEA2s) : ConstraintsKt.m6808constrainHeightK40F9xA(jM746getTargetConstraintsOenEA2s, intrinsicMeasurable.maxIntrinsicHeight(i10));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i10) {
        long jM746getTargetConstraintsOenEA2s = m746getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        return Constraints.m6790getHasFixedWidthimpl(jM746getTargetConstraintsOenEA2s) ? Constraints.m6792getMaxWidthimpl(jM746getTargetConstraintsOenEA2s) : ConstraintsKt.m6809constrainWidthK40F9xA(jM746getTargetConstraintsOenEA2s, intrinsicMeasurable.maxIntrinsicWidth(i10));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo82measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j10) {
        int iM6794getMinWidthimpl;
        int iM6792getMaxWidthimpl;
        int iM6793getMinHeightimpl;
        int iM6791getMaxHeightimpl;
        long jConstraints;
        long jM746getTargetConstraintsOenEA2s = m746getTargetConstraintsOenEA2s(measureScope);
        if (this.enforceIncoming) {
            jConstraints = ConstraintsKt.m6807constrainN9IONVI(j10, jM746getTargetConstraintsOenEA2s);
        } else {
            float f = this.minWidth;
            Dp.Companion companion = Dp.Companion;
            if (Dp.m6844equalsimpl0(f, companion.m6859getUnspecifiedD9Ej5fM())) {
                iM6794getMinWidthimpl = Constraints.m6794getMinWidthimpl(j10);
                int iM6792getMaxWidthimpl2 = Constraints.m6792getMaxWidthimpl(jM746getTargetConstraintsOenEA2s);
                if (iM6794getMinWidthimpl > iM6792getMaxWidthimpl2) {
                    iM6794getMinWidthimpl = iM6792getMaxWidthimpl2;
                }
            } else {
                iM6794getMinWidthimpl = Constraints.m6794getMinWidthimpl(jM746getTargetConstraintsOenEA2s);
            }
            if (Dp.m6844equalsimpl0(this.maxWidth, companion.m6859getUnspecifiedD9Ej5fM())) {
                iM6792getMaxWidthimpl = Constraints.m6792getMaxWidthimpl(j10);
                int iM6794getMinWidthimpl2 = Constraints.m6794getMinWidthimpl(jM746getTargetConstraintsOenEA2s);
                if (iM6792getMaxWidthimpl < iM6794getMinWidthimpl2) {
                    iM6792getMaxWidthimpl = iM6794getMinWidthimpl2;
                }
            } else {
                iM6792getMaxWidthimpl = Constraints.m6792getMaxWidthimpl(jM746getTargetConstraintsOenEA2s);
            }
            if (Dp.m6844equalsimpl0(this.minHeight, companion.m6859getUnspecifiedD9Ej5fM())) {
                iM6793getMinHeightimpl = Constraints.m6793getMinHeightimpl(j10);
                int iM6791getMaxHeightimpl2 = Constraints.m6791getMaxHeightimpl(jM746getTargetConstraintsOenEA2s);
                if (iM6793getMinHeightimpl > iM6791getMaxHeightimpl2) {
                    iM6793getMinHeightimpl = iM6791getMaxHeightimpl2;
                }
            } else {
                iM6793getMinHeightimpl = Constraints.m6793getMinHeightimpl(jM746getTargetConstraintsOenEA2s);
            }
            if (Dp.m6844equalsimpl0(this.maxHeight, companion.m6859getUnspecifiedD9Ej5fM())) {
                iM6791getMaxHeightimpl = Constraints.m6791getMaxHeightimpl(j10);
                int iM6793getMinHeightimpl2 = Constraints.m6793getMinHeightimpl(jM746getTargetConstraintsOenEA2s);
                if (iM6791getMaxHeightimpl < iM6793getMinHeightimpl2) {
                    iM6791getMaxHeightimpl = iM6793getMinHeightimpl2;
                }
            } else {
                iM6791getMaxHeightimpl = Constraints.m6791getMaxHeightimpl(jM746getTargetConstraintsOenEA2s);
            }
            jConstraints = ConstraintsKt.Constraints(iM6794getMinWidthimpl, iM6792getMaxWidthimpl, iM6793getMinHeightimpl, iM6791getMaxHeightimpl);
        }
        Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(jConstraints);
        return MeasureScope.layout$default(measureScope, placeableMo5543measureBRTryo0.getWidth(), placeableMo5543measureBRTryo0.getHeight(), null, new SizeNode$measure$1(placeableMo5543measureBRTryo0), 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i10) {
        long jM746getTargetConstraintsOenEA2s = m746getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        return Constraints.m6789getHasFixedHeightimpl(jM746getTargetConstraintsOenEA2s) ? Constraints.m6791getMaxHeightimpl(jM746getTargetConstraintsOenEA2s) : ConstraintsKt.m6808constrainHeightK40F9xA(jM746getTargetConstraintsOenEA2s, intrinsicMeasurable.minIntrinsicHeight(i10));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i10) {
        long jM746getTargetConstraintsOenEA2s = m746getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        return Constraints.m6790getHasFixedWidthimpl(jM746getTargetConstraintsOenEA2s) ? Constraints.m6792getMaxWidthimpl(jM746getTargetConstraintsOenEA2s) : ConstraintsKt.m6809constrainWidthK40F9xA(jM746getTargetConstraintsOenEA2s, intrinsicMeasurable.minIntrinsicWidth(i10));
    }

    public final void setEnforceIncoming(boolean z10) {
        this.enforceIncoming = z10;
    }

    /* JADX INFO: renamed from: setMaxHeight-0680j_4, reason: not valid java name */
    public final void m751setMaxHeight0680j_4(float f) {
        this.maxHeight = f;
    }

    /* JADX INFO: renamed from: setMaxWidth-0680j_4, reason: not valid java name */
    public final void m752setMaxWidth0680j_4(float f) {
        this.maxWidth = f;
    }

    /* JADX INFO: renamed from: setMinHeight-0680j_4, reason: not valid java name */
    public final void m753setMinHeight0680j_4(float f) {
        this.minHeight = f;
    }

    /* JADX INFO: renamed from: setMinWidth-0680j_4, reason: not valid java name */
    public final void m754setMinWidth0680j_4(float f) {
        this.minWidth = f;
    }

    public /* synthetic */ SizeNode(float f, float f8, float f10, float f11, boolean z10, int i10, k kVar) {
        this((i10 & 1) != 0 ? Dp.Companion.m6859getUnspecifiedD9Ej5fM() : f, (i10 & 2) != 0 ? Dp.Companion.m6859getUnspecifiedD9Ej5fM() : f8, (i10 & 4) != 0 ? Dp.Companion.m6859getUnspecifiedD9Ej5fM() : f10, (i10 & 8) != 0 ? Dp.Companion.m6859getUnspecifiedD9Ej5fM() : f11, z10, null);
    }

    private SizeNode(float f, float f8, float f10, float f11, boolean z10) {
        this.minWidth = f;
        this.minHeight = f8;
        this.maxWidth = f10;
        this.maxHeight = f11;
        this.enforceIncoming = z10;
    }
}

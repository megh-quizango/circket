package androidx.compose.foundation.layout;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import s9.c;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AlignmentLineKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: alignmentLineOffsetMeasure-tjqqzMA, reason: not valid java name */
    public static final MeasureResult m542alignmentLineOffsetMeasuretjqqzMA(MeasureScope measureScope, AlignmentLine alignmentLine, float f, float f8, Measurable measurable, long j10) {
        Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(getHorizontal(alignmentLine) ? Constraints.m6782copyZbe2FdA$default(j10, 0, 0, 0, 0, 11, null) : Constraints.m6782copyZbe2FdA$default(j10, 0, 0, 0, 0, 14, null));
        int i10 = placeableMo5543measureBRTryo0.get(alignmentLine);
        if (i10 == Integer.MIN_VALUE) {
            i10 = 0;
        }
        int height = getHorizontal(alignmentLine) ? placeableMo5543measureBRTryo0.getHeight() : placeableMo5543measureBRTryo0.getWidth();
        int iM6791getMaxHeightimpl = getHorizontal(alignmentLine) ? Constraints.m6791getMaxHeightimpl(j10) : Constraints.m6792getMaxWidthimpl(j10);
        Dp.Companion companion = Dp.Companion;
        int i11 = iM6791getMaxHeightimpl - height;
        int iC = h.c((!Dp.m6844equalsimpl0(f, companion.m6859getUnspecifiedD9Ej5fM()) ? measureScope.mo368roundToPx0680j_4(f) : 0) - i10, 0, i11);
        int iC2 = h.c(((!Dp.m6844equalsimpl0(f8, companion.m6859getUnspecifiedD9Ej5fM()) ? measureScope.mo368roundToPx0680j_4(f8) : 0) - height) + i10, 0, i11 - iC);
        int width = getHorizontal(alignmentLine) ? placeableMo5543measureBRTryo0.getWidth() : Math.max(placeableMo5543measureBRTryo0.getWidth() + iC + iC2, Constraints.m6794getMinWidthimpl(j10));
        int iMax = getHorizontal(alignmentLine) ? Math.max(placeableMo5543measureBRTryo0.getHeight() + iC + iC2, Constraints.m6793getMinHeightimpl(j10)) : placeableMo5543measureBRTryo0.getHeight();
        int i12 = width;
        return MeasureScope.layout$default(measureScope, i12, iMax, null, new AlignmentLineKt$alignmentLineOffsetMeasure$1(alignmentLine, f, iC, i12, iC2, placeableMo5543measureBRTryo0, iMax), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getHorizontal(AlignmentLine alignmentLine) {
        return alignmentLine instanceof HorizontalAlignmentLine;
    }

    @Stable
    /* JADX INFO: renamed from: paddingFrom-4j6BHR0, reason: not valid java name */
    public static final Modifier m543paddingFrom4j6BHR0(Modifier modifier, AlignmentLine alignmentLine, float f, float f8) {
        return modifier.then(new AlignmentLineOffsetDpElement(alignmentLine, f, f8, InspectableValueKt.isDebugInspectorInfoEnabled() ? new AlignmentLineKt$paddingFrom4j6BHR0$$inlined$debugInspectorInfo$1(alignmentLine, f, f8) : InspectableValueKt.getNoInspectorInfo(), null));
    }

    /* JADX INFO: renamed from: paddingFrom-4j6BHR0$default, reason: not valid java name */
    public static /* synthetic */ Modifier m544paddingFrom4j6BHR0$default(Modifier modifier, AlignmentLine alignmentLine, float f, float f8, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        if ((i10 & 4) != 0) {
            f8 = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        return m543paddingFrom4j6BHR0(modifier, alignmentLine, f, f8);
    }

    @Stable
    /* JADX INFO: renamed from: paddingFrom-Y_r0B1c, reason: not valid java name */
    public static final Modifier m545paddingFromY_r0B1c(Modifier modifier, AlignmentLine alignmentLine, long j10, long j11) {
        AlignmentLine alignmentLine2;
        long j12;
        long j13;
        c noInspectorInfo;
        if (InspectableValueKt.isDebugInspectorInfoEnabled()) {
            j12 = j10;
            j13 = j11;
            noInspectorInfo = new AlignmentLineKt$paddingFromY_r0B1c$$inlined$debugInspectorInfo$1(alignmentLine, j12, j13);
            alignmentLine2 = alignmentLine;
        } else {
            alignmentLine2 = alignmentLine;
            j12 = j10;
            j13 = j11;
            noInspectorInfo = InspectableValueKt.getNoInspectorInfo();
        }
        return modifier.then(new AlignmentLineOffsetTextUnitElement(alignmentLine2, j12, j13, noInspectorInfo, null));
    }

    /* JADX INFO: renamed from: paddingFrom-Y_r0B1c$default, reason: not valid java name */
    public static /* synthetic */ Modifier m546paddingFromY_r0B1c$default(Modifier modifier, AlignmentLine alignmentLine, long j10, long j11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = TextUnit.Companion.m7044getUnspecifiedXSAIIZE();
        }
        long j12 = j10;
        if ((i10 & 4) != 0) {
            j11 = TextUnit.Companion.m7044getUnspecifiedXSAIIZE();
        }
        return m545paddingFromY_r0B1c(modifier, alignmentLine, j12, j11);
    }

    @Stable
    /* JADX INFO: renamed from: paddingFromBaseline-VpY3zN4, reason: not valid java name */
    public static final Modifier m547paddingFromBaselineVpY3zN4(Modifier modifier, float f, float f8) {
        Dp.Companion companion = Dp.Companion;
        return modifier.then(!Dp.m6844equalsimpl0(f, companion.m6859getUnspecifiedD9Ej5fM()) ? m544paddingFrom4j6BHR0$default(Modifier.Companion, androidx.compose.ui.layout.AlignmentLineKt.getFirstBaseline(), f, 0.0f, 4, null) : Modifier.Companion).then(!Dp.m6844equalsimpl0(f8, companion.m6859getUnspecifiedD9Ej5fM()) ? m544paddingFrom4j6BHR0$default(Modifier.Companion, androidx.compose.ui.layout.AlignmentLineKt.getLastBaseline(), 0.0f, f8, 2, null) : Modifier.Companion);
    }

    /* JADX INFO: renamed from: paddingFromBaseline-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ Modifier m548paddingFromBaselineVpY3zN4$default(Modifier modifier, float f, float f8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        if ((i10 & 2) != 0) {
            f8 = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        return m547paddingFromBaselineVpY3zN4(modifier, f, f8);
    }

    @Stable
    /* JADX INFO: renamed from: paddingFromBaseline-wCyjxdI, reason: not valid java name */
    public static final Modifier m549paddingFromBaselinewCyjxdI(Modifier modifier, long j10, long j11) {
        return modifier.then(!TextUnitKt.m7051isUnspecifiedR2X_6o(j10) ? m546paddingFromY_r0B1c$default(Modifier.Companion, androidx.compose.ui.layout.AlignmentLineKt.getFirstBaseline(), j10, 0L, 4, null) : Modifier.Companion).then(!TextUnitKt.m7051isUnspecifiedR2X_6o(j11) ? m546paddingFromY_r0B1c$default(Modifier.Companion, androidx.compose.ui.layout.AlignmentLineKt.getLastBaseline(), 0L, j11, 2, null) : Modifier.Companion);
    }

    /* JADX INFO: renamed from: paddingFromBaseline-wCyjxdI$default, reason: not valid java name */
    public static /* synthetic */ Modifier m550paddingFromBaselinewCyjxdI$default(Modifier modifier, long j10, long j11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = TextUnit.Companion.m7044getUnspecifiedXSAIIZE();
        }
        if ((i10 & 2) != 0) {
            j11 = TextUnit.Companion.m7044getUnspecifiedXSAIIZE();
        }
        return m549paddingFromBaselinewCyjxdI(modifier, j10, j11);
    }
}

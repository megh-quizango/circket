package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class OrientationIndependentConstraints {
    private final long value;

    private /* synthetic */ OrientationIndependentConstraints(long j10) {
        this.value = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ OrientationIndependentConstraints m659boximpl(long j10) {
        return new OrientationIndependentConstraints(j10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static long m661constructorimpl(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: copy-yUG9Ft0, reason: not valid java name */
    public static final long m663copyyUG9Ft0(long j10, int i10, int i11, int i12, int i13) {
        return m660constructorimpl(i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: copy-yUG9Ft0$default, reason: not valid java name */
    public static /* synthetic */ long m664copyyUG9Ft0$default(long j10, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = Constraints.m6794getMinWidthimpl(j10);
        }
        int i15 = i10;
        if ((i14 & 2) != 0) {
            i11 = Constraints.m6792getMaxWidthimpl(j10);
        }
        int i16 = i11;
        if ((i14 & 4) != 0) {
            i12 = Constraints.m6793getMinHeightimpl(j10);
        }
        int i17 = i12;
        if ((i14 & 8) != 0) {
            i13 = Constraints.m6791getMaxHeightimpl(j10);
        }
        return m663copyyUG9Ft0(j10, i15, i16, i17, i13);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m665equalsimpl(long j10, Object obj) {
        return (obj instanceof OrientationIndependentConstraints) && Constraints.m6785equalsimpl0(j10, ((OrientationIndependentConstraints) obj).m677unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m666equalsimpl0(long j10, long j11) {
        return Constraints.m6785equalsimpl0(j10, j11);
    }

    /* JADX INFO: renamed from: getCrossAxisMax-impl, reason: not valid java name */
    public static final int m667getCrossAxisMaximpl(long j10) {
        return Constraints.m6791getMaxHeightimpl(j10);
    }

    /* JADX INFO: renamed from: getCrossAxisMin-impl, reason: not valid java name */
    public static final int m668getCrossAxisMinimpl(long j10) {
        return Constraints.m6793getMinHeightimpl(j10);
    }

    /* JADX INFO: renamed from: getMainAxisMax-impl, reason: not valid java name */
    public static final int m669getMainAxisMaximpl(long j10) {
        return Constraints.m6792getMaxWidthimpl(j10);
    }

    /* JADX INFO: renamed from: getMainAxisMin-impl, reason: not valid java name */
    public static final int m670getMainAxisMinimpl(long j10) {
        return Constraints.m6794getMinWidthimpl(j10);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m671hashCodeimpl(long j10) {
        return Constraints.m6795hashCodeimpl(j10);
    }

    /* JADX INFO: renamed from: maxHeight-impl, reason: not valid java name */
    public static final int m672maxHeightimpl(long j10, LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? Constraints.m6791getMaxHeightimpl(j10) : Constraints.m6792getMaxWidthimpl(j10);
    }

    /* JADX INFO: renamed from: maxWidth-impl, reason: not valid java name */
    public static final int m673maxWidthimpl(long j10, LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? Constraints.m6792getMaxWidthimpl(j10) : Constraints.m6791getMaxHeightimpl(j10);
    }

    /* JADX INFO: renamed from: stretchCrossAxis-q4ezo7Y, reason: not valid java name */
    public static final long m674stretchCrossAxisq4ezo7Y(long j10) {
        return m660constructorimpl(Constraints.m6794getMinWidthimpl(j10), Constraints.m6792getMaxWidthimpl(j10), Constraints.m6791getMaxHeightimpl(j10) != Integer.MAX_VALUE ? Constraints.m6791getMaxHeightimpl(j10) : Constraints.m6793getMinHeightimpl(j10), Constraints.m6791getMaxHeightimpl(j10));
    }

    /* JADX INFO: renamed from: toBoxConstraints-OenEA2s, reason: not valid java name */
    public static final long m675toBoxConstraintsOenEA2s(long j10, LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? ConstraintsKt.Constraints(Constraints.m6794getMinWidthimpl(j10), Constraints.m6792getMaxWidthimpl(j10), Constraints.m6793getMinHeightimpl(j10), Constraints.m6791getMaxHeightimpl(j10)) : ConstraintsKt.Constraints(Constraints.m6793getMinHeightimpl(j10), Constraints.m6791getMaxHeightimpl(j10), Constraints.m6794getMinWidthimpl(j10), Constraints.m6792getMaxWidthimpl(j10));
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m676toStringimpl(long j10) {
        return "OrientationIndependentConstraints(value=" + ((Object) Constraints.m6797toStringimpl(j10)) + ')';
    }

    public boolean equals(Object obj) {
        return m665equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m671hashCodeimpl(this.value);
    }

    public String toString() {
        return m676toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m677unboximpl() {
        return this.value;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m660constructorimpl(int i10, int i11, int i12, int i13) {
        return m661constructorimpl(ConstraintsKt.Constraints(i10, i11, i12, i13));
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m662constructorimpl(long j10, LayoutOrientation layoutOrientation) {
        LayoutOrientation layoutOrientation2 = LayoutOrientation.Horizontal;
        return m660constructorimpl(layoutOrientation == layoutOrientation2 ? Constraints.m6794getMinWidthimpl(j10) : Constraints.m6793getMinHeightimpl(j10), layoutOrientation == layoutOrientation2 ? Constraints.m6792getMaxWidthimpl(j10) : Constraints.m6791getMaxHeightimpl(j10), layoutOrientation == layoutOrientation2 ? Constraints.m6793getMinHeightimpl(j10) : Constraints.m6794getMinWidthimpl(j10), layoutOrientation == layoutOrientation2 ? Constraints.m6791getMaxHeightimpl(j10) : Constraints.m6792getMaxWidthimpl(j10));
    }
}

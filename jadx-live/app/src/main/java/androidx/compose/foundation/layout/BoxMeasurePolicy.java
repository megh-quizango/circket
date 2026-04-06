package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.util.List;
import kotlin.jvm.internal.j0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class BoxMeasurePolicy implements MeasurePolicy {
    private final Alignment alignment;
    private final boolean propagateMinConstraints;

    public BoxMeasurePolicy(Alignment alignment, boolean z10) {
        this.alignment = alignment;
        this.propagateMinConstraints = z10;
    }

    private final Alignment component1() {
        return this.alignment;
    }

    private final boolean component2() {
        return this.propagateMinConstraints;
    }

    public static /* synthetic */ BoxMeasurePolicy copy$default(BoxMeasurePolicy boxMeasurePolicy, Alignment alignment, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            alignment = boxMeasurePolicy.alignment;
        }
        if ((i10 & 2) != 0) {
            z10 = boxMeasurePolicy.propagateMinConstraints;
        }
        return boxMeasurePolicy.copy(alignment, z10);
    }

    public final BoxMeasurePolicy copy(Alignment alignment, boolean z10) {
        return new BoxMeasurePolicy(alignment, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BoxMeasurePolicy)) {
            return false;
        }
        BoxMeasurePolicy boxMeasurePolicy = (BoxMeasurePolicy) obj;
        return s.b(this.alignment, boxMeasurePolicy.alignment) && this.propagateMinConstraints == boxMeasurePolicy.propagateMinConstraints;
    }

    public int hashCode() {
        return Boolean.hashCode(this.propagateMinConstraints) + (this.alignment.hashCode() * 31);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo30measure3p2s80s(MeasureScope measureScope, List<? extends Measurable> list, long j10) {
        long j11;
        int iM6794getMinWidthimpl;
        int iM6793getMinHeightimpl;
        Placeable placeableMo5543measureBRTryo0;
        if (list.isEmpty()) {
            return MeasureScope.layout$default(measureScope, Constraints.m6794getMinWidthimpl(j10), Constraints.m6793getMinHeightimpl(j10), null, BoxMeasurePolicy$measure$1.INSTANCE, 4, null);
        }
        if (this.propagateMinConstraints) {
            j11 = j10;
        } else {
            j11 = j10;
            j10 = Constraints.m6782copyZbe2FdA$default(j11, 0, 0, 0, 0, 10, null);
        }
        if (list.size() == 1) {
            Measurable measurable = list.get(0);
            if (BoxKt.getMatchesParentSize(measurable)) {
                iM6794getMinWidthimpl = Constraints.m6794getMinWidthimpl(j11);
                iM6793getMinHeightimpl = Constraints.m6793getMinHeightimpl(j11);
                placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(Constraints.Companion.m6802fixedJhjzzOo(Constraints.m6794getMinWidthimpl(j11), Constraints.m6793getMinHeightimpl(j11)));
            } else {
                placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(j10);
                iM6794getMinWidthimpl = Math.max(Constraints.m6794getMinWidthimpl(j11), placeableMo5543measureBRTryo0.getWidth());
                iM6793getMinHeightimpl = Math.max(Constraints.m6793getMinHeightimpl(j11), placeableMo5543measureBRTryo0.getHeight());
            }
            int i10 = iM6794getMinWidthimpl;
            int i11 = iM6793getMinHeightimpl;
            return MeasureScope.layout$default(measureScope, i10, i11, null, new BoxMeasurePolicy$measure$2(placeableMo5543measureBRTryo0, measurable, measureScope, i10, i11, this), 4, null);
        }
        Placeable[] placeableArr = new Placeable[list.size()];
        j0 j0Var = new j0();
        j0Var.f2477j = Constraints.m6794getMinWidthimpl(j11);
        j0 j0Var2 = new j0();
        j0Var2.f2477j = Constraints.m6793getMinHeightimpl(j11);
        int size = list.size();
        boolean z10 = false;
        for (int i12 = 0; i12 < size; i12++) {
            Measurable measurable2 = list.get(i12);
            if (BoxKt.getMatchesParentSize(measurable2)) {
                z10 = true;
            } else {
                Placeable placeableMo5543measureBRTryo02 = measurable2.mo5543measureBRTryo0(j10);
                placeableArr[i12] = placeableMo5543measureBRTryo02;
                j0Var.f2477j = Math.max(j0Var.f2477j, placeableMo5543measureBRTryo02.getWidth());
                j0Var2.f2477j = Math.max(j0Var2.f2477j, placeableMo5543measureBRTryo02.getHeight());
            }
        }
        if (z10) {
            int i13 = j0Var.f2477j;
            int i14 = i13 != Integer.MAX_VALUE ? i13 : 0;
            int i15 = j0Var2.f2477j;
            long jConstraints = ConstraintsKt.Constraints(i14, i13, i15 != Integer.MAX_VALUE ? i15 : 0, i15);
            int size2 = list.size();
            for (int i16 = 0; i16 < size2; i16++) {
                Measurable measurable3 = list.get(i16);
                if (BoxKt.getMatchesParentSize(measurable3)) {
                    placeableArr[i16] = measurable3.mo5543measureBRTryo0(jConstraints);
                }
            }
        }
        return MeasureScope.layout$default(measureScope, j0Var.f2477j, j0Var2.f2477j, null, new BoxMeasurePolicy$measure$5(placeableArr, list, measureScope, j0Var, j0Var2, this), 4, null);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BoxMeasurePolicy(alignment=");
        sb.append(this.alignment);
        sb.append(", propagateMinConstraints=");
        return a5.a.n(sb, this.propagateMinConstraints, ')');
    }
}

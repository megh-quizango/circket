package androidx.compose.material3;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.j0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class CenteredContentMeasurePolicy implements MeasurePolicy {
    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo30measure3p2s80s(MeasureScope measureScope, List<? extends Measurable> list, long j10) {
        ArrayList arrayList;
        int iM6792getMaxWidthimpl = Constraints.m6792getMaxWidthimpl(j10);
        int iM6793getMinHeightimpl = Constraints.m6793getMinHeightimpl(j10);
        int size = list.size();
        if (size < 1) {
            return MeasureScope.layout$default(measureScope, iM6792getMaxWidthimpl, iM6793getMinHeightimpl, null, CenteredContentMeasurePolicy$measure$1.INSTANCE, 4, null);
        }
        j0 j0Var = new j0();
        int i10 = 0;
        if (Constraints.m6788getHasBoundedWidthimpl(j10)) {
            int i11 = iM6792getMaxWidthimpl / size;
            int iCalculateCenteredContentHorizontalPadding = ExpressiveNavigationBarKt.calculateCenteredContentHorizontalPadding(size, iM6792getMaxWidthimpl);
            j0Var.f2477j = iCalculateCenteredContentHorizontalPadding;
            int i12 = (iM6792getMaxWidthimpl - (iCalculateCenteredContentHorizontalPadding * 2)) / size;
            int size2 = list.size();
            for (int i13 = 0; i13 < size2; i13++) {
                int iMaxIntrinsicHeight = list.get(i13).maxIntrinsicHeight(i12);
                if (iM6793getMinHeightimpl < iMaxIntrinsicHeight) {
                    int iM6791getMaxHeightimpl = Constraints.m6791getMaxHeightimpl(j10);
                    if (iMaxIntrinsicHeight > iM6791getMaxHeightimpl) {
                        iMaxIntrinsicHeight = iM6791getMaxHeightimpl;
                    }
                    iM6793getMinHeightimpl = iMaxIntrinsicHeight;
                }
            }
            arrayList = new ArrayList(list.size());
            int size3 = list.size();
            while (i10 < size3) {
                Measurable measurable = list.get(i10);
                int iMaxIntrinsicWidth = measurable.maxIntrinsicWidth(Constraints.m6793getMinHeightimpl(j10));
                if (i12 < iMaxIntrinsicWidth) {
                    if (iMaxIntrinsicWidth > i11) {
                        iMaxIntrinsicWidth = i11;
                    }
                    j0Var.f2477j -= (iMaxIntrinsicWidth - i12) / 2;
                } else {
                    iMaxIntrinsicWidth = i12;
                }
                arrayList.add(measurable.mo5543measureBRTryo0(ConstraintsKt.m6807constrainN9IONVI(j10, Constraints.Companion.m6802fixedJhjzzOo(iMaxIntrinsicWidth, iM6793getMinHeightimpl))));
                i10++;
            }
        } else {
            arrayList = new ArrayList(list.size());
            int size4 = list.size();
            while (i10 < size4) {
                arrayList.add(list.get(i10).mo5543measureBRTryo0(ConstraintsKt.m6807constrainN9IONVI(j10, Constraints.Companion.m6803fixedHeightOenEA2s(iM6793getMinHeightimpl))));
                i10++;
            }
        }
        return MeasureScope.layout$default(measureScope, iM6792getMaxWidthimpl, iM6793getMinHeightimpl, null, new CenteredContentMeasurePolicy$measure$5(j0Var, arrayList), 4, null);
    }
}

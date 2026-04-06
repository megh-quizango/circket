package androidx.compose.ui.layout;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class RootMeasurePolicy extends LayoutNode.NoIntrinsicsMeasurePolicy {
    public static final int $stable = 0;
    public static final RootMeasurePolicy INSTANCE = new RootMeasurePolicy();

    private RootMeasurePolicy() {
        super("Undefined intrinsics block and it is required");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo30measure3p2s80s(MeasureScope measureScope, List<? extends Measurable> list, long j10) {
        int size = list.size();
        if (size == 0) {
            return MeasureScope.layout$default(measureScope, Constraints.m6794getMinWidthimpl(j10), Constraints.m6793getMinHeightimpl(j10), null, RootMeasurePolicy$measure$1.INSTANCE, 4, null);
        }
        if (size == 1) {
            Placeable placeableMo5543measureBRTryo0 = list.get(0).mo5543measureBRTryo0(j10);
            return MeasureScope.layout$default(measureScope, ConstraintsKt.m6809constrainWidthK40F9xA(j10, placeableMo5543measureBRTryo0.getWidth()), ConstraintsKt.m6808constrainHeightK40F9xA(j10, placeableMo5543measureBRTryo0.getHeight()), null, new RootMeasurePolicy$measure$2(placeableMo5543measureBRTryo0), 4, null);
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i10 = 0; i10 < size2; i10++) {
            Placeable placeableMo5543measureBRTryo02 = list.get(i10).mo5543measureBRTryo0(j10);
            iMax = Math.max(placeableMo5543measureBRTryo02.getWidth(), iMax);
            iMax2 = Math.max(placeableMo5543measureBRTryo02.getHeight(), iMax2);
            arrayList.add(placeableMo5543measureBRTryo02);
        }
        return MeasureScope.layout$default(measureScope, ConstraintsKt.m6809constrainWidthK40F9xA(j10, iMax), ConstraintsKt.m6808constrainHeightK40F9xA(j10, iMax2), null, new RootMeasurePolicy$measure$3(arrayList), 4, null);
    }
}

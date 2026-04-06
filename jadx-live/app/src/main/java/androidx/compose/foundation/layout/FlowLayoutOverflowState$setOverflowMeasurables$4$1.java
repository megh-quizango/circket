package androidx.compose.foundation.layout;

import androidx.collection.IntIntPair;
import androidx.compose.ui.layout.Placeable;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class FlowLayoutOverflowState$setOverflowMeasurables$4$1 extends t implements c {
    final /* synthetic */ FlowLineMeasurePolicy $measurePolicy;
    final /* synthetic */ FlowLayoutOverflowState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowLayoutOverflowState$setOverflowMeasurables$4$1(FlowLayoutOverflowState flowLayoutOverflowState, FlowLineMeasurePolicy flowLineMeasurePolicy) {
        super(1);
        this.this$0 = flowLayoutOverflowState;
        this.$measurePolicy = flowLineMeasurePolicy;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Placeable) obj);
        return r0.f1833a;
    }

    public final void invoke(Placeable placeable) {
        int iMainAxisSize;
        int iCrossAxisSize;
        if (placeable != null) {
            FlowLineMeasurePolicy flowLineMeasurePolicy = this.$measurePolicy;
            iMainAxisSize = flowLineMeasurePolicy.mainAxisSize(placeable);
            iCrossAxisSize = flowLineMeasurePolicy.crossAxisSize(placeable);
        } else {
            iMainAxisSize = 0;
            iCrossAxisSize = 0;
        }
        this.this$0.collapseSize = IntIntPair.m13boximpl(IntIntPair.m16constructorimpl(iMainAxisSize, iCrossAxisSize));
        this.this$0.collapsePlaceable = placeable;
    }
}
